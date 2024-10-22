import org.junit.Test;
import static org.junit.Assert.*;

public class AtkBottleTest {

    @Test
    public void printType() {
        AtkBottle bottle2 = new AtkBottle(30002, "testBottle2", 200, 500);
        bottle2.printType();
    }
}