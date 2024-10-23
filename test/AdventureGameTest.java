import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class AdventureGameTest {

    @Test
    public void command() {
        ArrayList<String> input = new ArrayList<String>();
        input.add("12");
        input.add("30001");
        Adventurer adventurer = new Adventurer(30001, "hero");
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, adventurer);
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 4000);
        Equipment equipment2 = new Equipment(20002, "testEquipment2", 200, "Sword", 4000);
        Equipment equipment3 = new Equipment(20003, "testEquipment3", 300, "Sword", 4000);
        HpBottle bottle1 = new HpBottle(30001, "testBottle", 199, 0);
        AtkBottle bottle2 = new AtkBottle(30002, "testBottle2", 200, 500);
        DefBottle bottle3 = new DefBottle(30003, "testBottle3", 201, 500);
        adventurer.addItem(equipment1);
        adventurer.addItem(equipment2);
        adventurer.addItem(equipment3);
        adventurer.addItem(bottle1);
        adventurer.addItem(bottle2);
        adventurer.addItem(bottle3);
        adventurer.takeItem(20001);
        adventurer.takeItem(20002);
        adventurer.takeItem(20003);
        adventurer.takeItem(30001);
        adventurer.takeItem(30002);
        adventurer.takeItem(30003);
        Adventurer emplpoyee = new Adventurer(30002, "employee1");
        Adventurer emplpoyee2 = new Adventurer(30003, "employee2");
        adventurers.put(30002, emplpoyee);
        adventurers.put(30003, emplpoyee2);
        adventurer.employ(emplpoyee);
        adventurer.employ(emplpoyee2);
        adventurer.takeItem(30002);
        AdventureGame adeventureGame = new AdventureGame();
        adeventureGame.command(input, adventurers);
    }
}