# Mockito basics — 8 December 2026

This example tests `StudentService` with a mocked `StudentRepo`.

- `@ExtendWith(MockitoExtension.class)` enables Mockito in JUnit.
- `@Mock` creates the repository mock.
- `@InjectMocks` supplies the mock to the service.
- `when(...).thenReturn(...)` stubs the repository result.
- `assertEquals` checks the returned student; `verify` checks the repository call.

Run the existing tests with `./mvnw test`. The original folder name and structure are preserved.
