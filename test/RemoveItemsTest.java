import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class RemoveItemsTest {

    @Test
    public void command() {
        ArrayList<String> input = new ArrayList<String>();
        input.add("7");
        input.add("30001");
        input.add("40002");
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.addItem(new AtkBottle(40002, "testBottle2", 200, 100));
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, adventurer);
        assertEquals(1, adventurer.getItems().size());
        RemoveItems removeItems = new RemoveItems();
        removeItems.command(input, adventurers);
        assertEquals(0, adventurer.getItems().size());
    }
}