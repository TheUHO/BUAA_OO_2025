import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class AddDurabilitiesTest {

    @Test
    public void command() {
        
        Adventurer adventurer = new Adventurer(30001, "hero");
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, adventurer);
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Axe", 400);
        Equipment equipment2 = new Equipment(20002, "testEquipment", 100, "Sword", 400);
        Equipment equipment3 = new Equipment(20003, "testEquipment", 100, "Blade", 400);
        adventurer.addItem(equipment1);
        adventurer.addItem(equipment2);
        adventurer.addItem(equipment3);  
        ArrayList<String> input = new ArrayList<String>();
        input.add("4");
        input.add("30001");
        input.add("20001");
        AddDurabilities addDurabilities = new AddDurabilities();
        addDurabilities.command(input, adventurers);
        ArrayList<String> input2 = new ArrayList<String>();
        input2.add("4");
        input2.add("30001");
        input2.add("20002");
        addDurabilities.command(input2, adventurers);
        ArrayList<String> input3 = new ArrayList<String>();
        input3.add("4");
        input3.add("30001");
        input3.add("20003");
        addDurabilities.command(input3, adventurers);
    }
}