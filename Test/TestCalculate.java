import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestCalculate {

    @Test
    public void testMinus(){
        int result = Calculate.minus(10,5);
        assertEquals(5, result);
    }

    @Test
    public void testMulti(){
        int result = Calculate.multi(3,4);
        assertEquals(12, result);
    }
}