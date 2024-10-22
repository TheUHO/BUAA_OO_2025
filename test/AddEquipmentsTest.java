import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class AddEquipmentsTest {

    @Test
    public void command() {
        ArrayList<String> input = new ArrayList<String>();
        input.add("3");
        input.add("30001");
        input.add("40001");
        input.add("equipment1");
        input.add("200");
        input.add("Sword");
        input.add("300");
        Adventurer adventurer = new Adventurer(30001, "hero");
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, adventurer);
        AddEquipments addEquipments = new AddEquipments();
        addEquipments.command(input, adventurers);
    }
}