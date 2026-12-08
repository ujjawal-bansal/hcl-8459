
import com.hcltraining.testingbasics.Calc;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalcTest
{
    @Test
    public void sumTest()
    {
        Calc obj=new Calc();
        int result= obj.sum(12,12);
        assertEquals(24,result);
    }



}