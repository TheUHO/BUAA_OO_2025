import org.junit.Test;

import static org.junit.Assert.*;

public class HpBottleTest {

    @Test
    public void printType() {
        HpBottle bottle1 = new HpBottle(30001, "testBottle", 199, 500);
        bottle1.printType();
    }
}