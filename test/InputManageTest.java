import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class InputManageTest {

    @Test
    public void oprationManage() {
        ArrayList<String> input = new ArrayList<String>();
        input.add("7");
        input.add("30001");
        input.add("40002");
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.addItem(new AtkBottle(40002, "testBottle2", 200, 100));
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, adventurer);
        adventurer.takeItem(40002);
        InputManage inputManage = new InputManage();
        inputManage.oprationManage(input, adventurers);
        assertEquals(103, adventurer.getAtk());
    }
}