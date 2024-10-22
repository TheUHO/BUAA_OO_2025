import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class TakeItemsTest {

    @Test
    public void command() {
        ArrayList<String> input = new ArrayList<String>();
        input.add("6");
        input.add("30001");
        input.add("40001");
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.addItem(new Equipment(40001, "testEquipment1", 100, "Sword", 100));
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, adventurer);
        TakeItems takeItems = new TakeItems();
        takeItems.command(input, adventurers);
        assertEquals(1, adventurer.getItems().size());
    }
}