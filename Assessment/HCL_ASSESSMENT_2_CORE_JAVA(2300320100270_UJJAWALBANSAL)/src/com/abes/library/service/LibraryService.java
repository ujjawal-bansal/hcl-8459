package com.abes.library.service;

import com.abes.library.model.*;
import com.abes.library.repository.LibraryRepository;
import com.abes.library.exception.*;
import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Consumer;

public class LibraryService {
    private final LibraryRepository repository;
    private final Consumer<String> notification;

    public LibraryService(LibraryRepository repository) {
        this(repository, System.out::println);
    }

    public LibraryService(LibraryRepository repository, Consumer<String> notification) {
        this.repository = repository;
        this.notification = notification;
    }

    public void addItem(LibraryItem item) {
        repository.addItem(item);
    }

    public void addMember(Member member) {
        repository.addMember(member);
    }

    public Collection<LibraryItem> getItems() {
        return repository.getItems();
    }

    public Collection<Member> getMembers() {
        return repository.getMembers();
    }

    public List<LibraryItem> search(String searchText) {
        return repository.search(searchText);
    }

    public LibraryRepository getRepository() {
        return repository;
    }

    public void borrow(String memberId, String itemId) throws LibraryException {
        Member member = repository.getMember(memberId);
        LibraryItem item = repository.getItem(itemId);

        if (member.getBorrowedItems().size() >= 3) {
            throw new BorrowLimitExceededException("A member can borrow at most 3 items");
        }

        if (!item.isAvailable()) {
            repository.addToWaitlist(itemId, member);
            throw new ItemNotAvailableException("Item is unavailable. Member added to waitlist.");
        }

        item.borrowItem();
        member.addBorrowedItem(item);
    }

    public double returnItem(String memberId, String itemId, LocalDate borrowedOn, LocalDate returnedOn) throws LibraryException {
        Member member = repository.getMember(memberId);
        LibraryItem item = repository.getItem(itemId);

        if (!member.getBorrowedItems().contains(item)) {
            throw new ItemNotAvailableException("This member has not borrowed this item");
        }

        long lateDays = ChronoUnit.DAYS.between(borrowedOn.plusDays(14), returnedOn);

        if (lateDays < 0) {
            lateDays = 0;
        }

        double fee = lateDays * item.getLateFeePerDay();

        member.removeBorrowedItem(item);
        item.returnItem();

        Member next = repository.notifyNext(itemId);

        if (next != null) {
            notification.accept("Waitlist notification: " + next.getName()
                    + " (" + next.getMemberId() + ") can borrow " + item.getTitle());
        }

        return fee;
    }

    public void exportReport(String fileName) throws LibraryException {
        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName))) {
            writer.write("LIBRARY REPORT");
            writer.newLine();
            writer.write("Items");
            writer.newLine();
            for (LibraryItem item : repository.getItems()) {
                writer.write(item.toString());
                writer.newLine();
            }
            writer.write("Members");
            writer.newLine();
            for (Member member : repository.getMembers()) {
                writer.write(member.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            throw new LibraryException("Unable to export report", e);
        }
    }

    public List<LibraryItem> sortedByYear() {
        List<LibraryItem> result = new ArrayList<>(repository.getItems());
        result.sort(Comparator.comparingInt(LibraryItem::getYear).thenComparing(LibraryItem::getTitle));

        return result;
    }
}
