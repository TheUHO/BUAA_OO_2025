import org.junit.Test;
import static org.junit.Assert.*;

public class DefBottleTest {

    @Test
    public void printType() {
        DefBottle bottle3 = new DefBottle(30003, "testBottle3", 201, 500);
        bottle3.printType();
    }
}