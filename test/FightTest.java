import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class FightTest {

    @Test
    public void command() {
        Adventurer attacker = new Adventurer(30001, "hero");
        Equipment equipment = new Equipment(40001, "testEquipment1", 100, "Sword", 100);
        attacker.addItem(equipment);
        attacker.takeItem(40001);
        Equipment equipment2 = new Equipment(40002, "testEquipment2", 100, "Axe", 100);
        attacker.addItem(equipment2);
        attacker.takeItem(40002);
        Equipment equipment3 = new Equipment(40003, "testEquipment3", 100, "Blade", 100);
        attacker.addItem(equipment3);
        attacker.takeItem(40003);
        Adventurer defender = new Adventurer(30002, "defender");
        DefBottle bottle3 = new DefBottle(1, "testBottle3", 201, 10000);
        defender.addItem(bottle3);
        defender.takeItem(1);
        defender.useBottle(1);
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, attacker);
        adventurers.put(30002, defender);
        ArrayList<String> input = new ArrayList<String>();
        input.add("10");
        input.add("30001");
        input.add("testEquipment1");
        input.add("normal");
        input.add("1");
        input.add("30002");
        Fight fight = new Fight();
        fight.command(input, adventurers);
        assertEquals(500, adventurers.get(30002).getHitPoints());
        adventurers.remove(30002);
        Adventurer defender2 = new Adventurer(30003, "defender");
        adventurers.put(30003, defender2);
        ArrayList<String> input2 = new ArrayList<String>();
        input2.add("10");
        input2.add("30001");
        input2.add("testEquipment1");
        input2.add("normal");
        input2.add("1");
        input2.add("30003");
        fight.command(input2, adventurers);
        assertEquals(399, adventurers.get(30003).getHitPoints());
        adventurers.remove(30003);
        Adventurer defender3 = new Adventurer(30004, "defender");
        adventurers.put(30004, defender3);
        ArrayList<String> input3 = new ArrayList<String>();
        input3.add("10");
        input3.add("30001");
        input3.add("testEquipment2");
        input3.add("normal");
        input3.add("1");
        input3.add("30004");
        fight.command(input3, adventurers);
        assertEquals(50, adventurers.get(30004).getHitPoints());
        adventurers.remove(30004);
        Adventurer defender4 = new Adventurer(30005, "defender");
        adventurers.put(30005, defender4);
        ArrayList<String> input4 = new ArrayList<String>();
        input4.add("10");
        input4.add("30001");
        input4.add("testEquipment3");
        input4.add("normal");
        input4.add("1");
        input4.add("30005");
        fight.command(input4, adventurers);
        assertEquals(399, adventurers.get(30005).getHitPoints());
        adventurers.remove(30005);
    }

    @Test
    public void command2() {
        Adventurer attacker = new Adventurer(30001, "hero");
        Equipment equipment = new Equipment(40001, "testEquipment1", 100, "Sword", 100);
        attacker.addItem(equipment);
        attacker.takeItem(40001);
        Equipment equipment2 = new Equipment(40002, "testEquipment2", 100, "Axe", 100);
        attacker.addItem(equipment2);
        attacker.takeItem(40002);
        Equipment equipment3 = new Equipment(40003, "testEquipment3", 100, "Blade", 100);
        attacker.addItem(equipment3);
        attacker.takeItem(40003);
        Adventurer defender = new Adventurer(30002, "defender");
        DefBottle bottle3 = new DefBottle(1, "testBottle3", 201, 10000);
        defender.addItem(bottle3);
        defender.takeItem(1);
        defender.useBottle(1);
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, attacker);
        adventurers.put(30002, defender);
        Adventurer defender2 = new Adventurer(30003, "defender");
        adventurers.put(30003, defender2);
        Adventurer defender3 = new Adventurer(30004, "defender");
        adventurers.put(30004, defender3);
        Adventurer defender4 = new Adventurer(30004, "defender");
        adventurers.put(30005, defender4);
        defender.employ(defender4);
        ArrayList<String> input = new ArrayList<String>();
        input.add("10");
        input.add("30001");
        input.add("testEquipment1");
        input.add("chain");
        input.add("2");
        input.add("30002");
        input.add("30003");
        input.add("30004");
        Fight fight = new Fight();
        fight.command(input, adventurers);
    }
}