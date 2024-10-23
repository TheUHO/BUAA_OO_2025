import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class AdventurerTest {

    @Test
    public void getId() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        assertEquals(30001, adventurer.getId());
    }

    @Test
    public void getName() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        assertEquals("hero", adventurer.getName());
    }

    @Test
    public void getHitPoints() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        assertEquals(500, adventurer.getHitPoints());
    }

    @Test
    public void setHitPoints() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.setHitPoints(1000);
        assertEquals(1000, adventurer.getHitPoints());
    }

    @Test
    public void getAtk() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        assertEquals(1, adventurer.getAtk());
    }

    @Test
    public void getDef() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        assertEquals(0, adventurer.getDef());
    }
    
    @Test
    public void setDef() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.setDef(100);
        assertEquals(100, adventurer.getDef());
    }

    @Test
    public void getHiredAdventurers() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        Adventurer adventurer2 = new Adventurer(30002, "hero2");
        Adventurer adventurer3 = new Adventurer(30003, "hero3");
        ArrayList<Adventurer> hiredAdventurers = new ArrayList<Adventurer>();
        adventurer.employ(adventurer2);
        adventurer.employ(adventurer3);
        hiredAdventurers.add(adventurer2);
        hiredAdventurers.add(adventurer3);
        assertEquals(hiredAdventurers, adventurer.getHiredAdventurers());
    }

    @Test
    public void getFragmentsArrayList() {
        Fragment fragment = new Fragment(40001, "fragment");
        ArrayList<Fragment> fragments = new ArrayList<Fragment>();
        fragments.add(fragment);
        ArrayList<ArrayList<Fragment>> fragmentsArrayList = new ArrayList<ArrayList<Fragment>>();
        fragmentsArrayList.add(fragments);
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.addFragment(fragment);
        assertEquals(fragmentsArrayList, adventurer.getFragmentsArrayList());
    }

    @Test
    public void getItems() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        Item item = new Item(40001, "testItem1", 400);
        adventurer.addItem(item);
        //assertEquals(item, adventurer.getItems().get(40001));
    }

    @Test
    public void getComprehensiveCE() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        Equipment equipment = new Equipment(40002, "testEquipment2",300, "Sword", 400);
        adventurer.addItem(equipment);
        adventurer.takeItem(40002);
        Adventurer adventurer2 = new Adventurer(30002, "hero2");
        Adventurer adventurer3 = new Adventurer(30003, "hero3");
        adventurer.employ(adventurer2);
        adventurer.employ(adventurer3);
        assertEquals(403, adventurer.getComprehensiveCE());

    }

    @Test
    public void addItem() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        Equipment equipment = new Equipment(40002, "testEquipment2",300, "Sword", 400);
        adventurer.addItem(equipment);
        assertEquals(equipment, adventurer.getItems().get(40002));
        assertEquals(equipment, adventurer.getItems().get(40002));
        Bottle bottle = new Bottle(40003, "testBottle3", 100, 400);
        adventurer.addItem(bottle);
        assertEquals(bottle, adventurer.getItems().get(40003));
        Bottle bottle2 = new Bottle(40004, "testBottle4", 200, 500);
        adventurer.addItem(bottle2);
        assertEquals(bottle2, adventurer.getItems().get(40004));
    }

    @Test
    public void addFragment() {
        Fragment fragment = new Fragment(40001, "fragment");
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.addFragment(fragment);
        Fragment fragment2 = new Fragment(40002, "fragment");
        adventurer.addFragment(fragment2);
        assertEquals(fragment, adventurer.getFragmentsArrayList().get(0).get(0));

    }

    @Test
    public void addDurability() {
        Equipment equipment = new Equipment(40001, "testEquipment1", 200, "Sword", 400);
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.addItem(equipment);
        adventurer.addDurability(40001);
        Equipment equipment2 = new Equipment(40002, "testEquipment2", 300, "Sword", 400);
        adventurer.addItem(equipment2);
        if (adventurer.getItems().get(40001) instanceof Equipment) {
            Equipment tempEquipment = (Equipment) adventurer.getItems().get(40001);
            assertEquals(201, tempEquipment.getDurability());
        }
    }

    @Test
    public void removeItem() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        Equipment equipment2 = new Equipment(20002, "testEquipment2", 200, "Sword", 400);
        Equipment equipment3 = new Equipment(20003, "testEquipment3", 300, "Sword", 400);
        HpBottle bottle1 = new HpBottle(30001, "testBottle", 199, 0);
        AtkBottle bottle2 = new AtkBottle(30002, "testBottle2", 200, 500);
        DefBottle bottle3 = new DefBottle(30003, "testBottle3", 201, 500);
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.addItem(equipment1);
        adventurer.addItem(equipment2);
        adventurer.addItem(equipment3);
        adventurer.addItem(bottle1);
        adventurer.addItem(bottle2);
        adventurer.addItem(bottle3);
        assertTrue(adventurer.getItems().get(20001) instanceof Equipment);
        assertTrue(adventurer.getItems().get(30001) instanceof HpBottle);
        assertTrue(adventurer.getItems().get(30002) instanceof AtkBottle);
        assertTrue(adventurer.getItems().get(30003) instanceof DefBottle);
        assertEquals(bottle3, (DefBottle)adventurer.getItems().get(30003));
        adventurer.removeItem(30003);
        assertEquals(5, adventurer.getItems().size());
        adventurer.removeItem(20001);
        assertEquals(4, adventurer.getItems().size());
        adventurer.removeItem(20002);
        assertEquals(3, adventurer.getItems().size());
        adventurer.removeItem(30001);
        assertEquals(2, adventurer.getItems().size());
        adventurer.removeItem(30002);
        assertEquals(1, adventurer.getItems().size());
    }

    @Test
    public void takeItem() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        Equipment equipment2 = new Equipment(20002, "testEquipment", 100, "Sword", 400);
        
        equipment2.setIsTaken();
        adventurer.addItem(equipment1);
        adventurer.addItem(equipment2);
        Equipment equipment3 = new Equipment(20003, "testEquipment2", 100, "Sword", 400);
        adventurer.addItem(equipment3);
        adventurer.takeItem(20001);
        adventurer.takeItem(20003);
        assertTrue(adventurer.getItems().get(20001).getIsTaken());
        assertFalse(adventurer.getItems().get(20002).getIsTaken());
        HpBottle bottle1 = new HpBottle(30001, "testBottle", 199,0);
        HpBottle bottle2 = new HpBottle(30002, "testBottle", 199,0);
        AtkBottle bottle3 = new AtkBottle(30003, "testBottle2", 200, 500);
        adventurer.addItem(bottle1);
        adventurer.addItem(bottle2);
        adventurer.addItem(bottle3);
        adventurer.takeItem(30001);
        adventurer.takeItem(30002);
        adventurer.takeItem(30003);
    }

    @Test
    public void useBottle() {
        HpBottle bottle1 = new HpBottle(30001, "testBottle", 199,0);
        AtkBottle bottle2 = new AtkBottle(30002, "testBottle2", 200, 500);
        DefBottle bottle3 = new DefBottle(30003, "testBottle3", 201, 500);
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.addItem(bottle1);
        adventurer.addItem(bottle2);
        adventurer.addItem(bottle3);
        assertTrue(adventurer.getItems().get(30001) instanceof HpBottle);
        adventurer.useBottle(30001);
        adventurer.takeItem(30001);
        adventurer.takeItem(30002);
        adventurer.takeItem(30003);
        adventurer.useBottle(30001);
        adventurer.useBottle(30002);
        adventurer.useBottle(30003);
        assertEquals(699, adventurer.getHitPoints());
        assertEquals(503, adventurer.getAtk());
        assertEquals(502, adventurer.getDef());
        adventurer.useBottle(30001);
        adventurer.useBottle(30002);
        adventurer.useBottle(30003);
    }

    @Test
    public void useFragment() {
        Fragment fragment = new Fragment(40001, "fragment");
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.addFragment(fragment);
        Fragment fragment2 = new Fragment(40002, "fragment");
        adventurer.addFragment(fragment2);
        Fragment fragment3 = new Fragment(40003, "fragment");
        adventurer.addFragment(fragment3);
        adventurer.useFragment("fragment", 3);
        Fragment fragment4 = new Fragment(40004, "fragment");
        adventurer.addFragment(fragment4);
        Fragment fragment5 = new Fragment(40005, "fragment");
        adventurer.addFragment(fragment5);
        AtkBottle bottle2 = new AtkBottle(30002, "testBottle2", 200, 500);
        adventurer.addItem(bottle2);
        adventurer.useBottle(30002);
        adventurer.useFragment("fragment", 30002);
        Fragment fragment6 = new Fragment(40006, "fragment");
        adventurer.addFragment(fragment6);
        Fragment fragment7 = new Fragment(40007, "fragment");
        adventurer.addFragment(fragment7);
        Fragment fragment8 = new Fragment(40008, "fragment");
        adventurer.addFragment(fragment8);
        Fragment fragment9 = new Fragment(40009, "fragment");
        adventurer.addFragment(fragment9);
        Fragment fragment10 = new Fragment(40010, "fragment");
        adventurer.addFragment(fragment10);
        Equipment equipment = new Equipment(30003, "testEquipment", 100, "Sword", 400);
        adventurer.addItem(equipment);
        adventurer.useFragment("fragment", 30003);
        Fragment fragment11 = new Fragment(40011, "fragment");
        adventurer.addFragment(fragment11);
        Fragment fragment12 = new Fragment(40012, "fragment");
        adventurer.addFragment(fragment12);
        Fragment fragment13 = new Fragment(40013, "fragment");
        adventurer.addFragment(fragment13);
        Fragment fragment14 = new Fragment(40014, "fragment");
        adventurer.addFragment(fragment14);
        Fragment fragment15 = new Fragment(40015, "fragment");
        adventurer.addFragment(fragment15);
        adventurer.useFragment("fragment", 30004);
    }

    @Test
    public void fight() {
        Adventurer attacker = new Adventurer(30001, "hero");
        Equipment equipment = new Equipment(40001, "testEquipment1", 100, "Sword", 100);
        attacker.addItem(equipment);
        attacker.takeItem(40001);
        Equipment equipment2 = new Equipment(40002, "testEquipment2", 100, "Axe", 100);
        attacker.addItem(equipment2);
        attacker.takeItem(40002);
        Equipment equipment3 = new Equipment(40003, "testEquipment3", 1, "Blade", 100);
        attacker.addItem(equipment3);
        attacker.takeItem(40003);
        Equipment equipment4 = new Equipment(40004, "testEquipment4", 1, "Blade", 100);
        attacker.addItem(equipment4);
        Adventurer defender = new Adventurer(30002, "defender");
        DefBottle bottle3 = new DefBottle(1, "testBottle3", 201, 10000);
        defender.addItem(bottle3);
        defender.takeItem(1);
        defender.useBottle(1);
        ArrayList<Adventurer> adventurers = new ArrayList<Adventurer>();
        adventurers.add(defender);
        attacker.fight("testEquipment1", adventurers, adventurers.get(0).getDef(), "normal");
        assertEquals(500, adventurers.get(0).getHitPoints());
        adventurers.remove(defender);
        Adventurer defender2 = new Adventurer(30003, "defender");
        adventurers.add(defender2);
        attacker.fight("testEquipment1", adventurers, adventurers.get(0).getDef(), "normal");
        assertEquals(399, adventurers.get(0).getHitPoints());
        adventurers.remove(defender2);
        Adventurer defender3 = new Adventurer(30004, "defender");
        adventurers.add(defender3);
        attacker.fight("testEquipment2", adventurers, adventurers.get(0).getDef(), "normal");
        assertEquals(50, adventurers.get(0).getHitPoints());
        adventurers.remove(defender3);
        Adventurer defender4 = new Adventurer(30005, "defender");
        adventurers.add(defender4);
        attacker.fight("testEquipment3", adventurers, adventurers.get(0).getDef(), "normal");
        assertEquals(399, adventurers.get(0).getHitPoints());
        adventurers.remove(defender4);
        Adventurer defender5 = new Adventurer(30006, "defender");
        adventurers.add(defender5);
        attacker.fight("testEquipment4", adventurers, adventurers.get(0).getDef(), "critical");
    }

    @Test
    public void getSupport() {
        Adventurer adventurer2 = new Adventurer(30002, "hero2");
        Adventurer adventurer3 = new Adventurer(30003, "hero3");
        Equipment equipment = new Equipment(40001, "testEquipment1", 100, "Sword", 100);
        adventurer3.addItem(equipment);
        adventurer3.takeItem(40001);
        Equipment equipment2 = new Equipment(40002, "testEquipment2", 100, "Axe", 100);
        adventurer2.addItem(equipment2);
        adventurer2.takeItem(40002);
        Equipment equipment3 = new Equipment(40003, "testEquipment3", 1, "Blade", 100);
        Adventurer adventurer = new Adventurer(30001, "hero");
        adventurer.addItem(equipment3);
        adventurer.takeItem(40003);
        adventurer.employ(adventurer2);
        adventurer.employ(adventurer3);
        adventurer.getSupport();
        adventurer.getSupport();
        adventurer.getSupport();
        adventurer.getSupport();
        assertEquals(0, adventurer.getHiredAdventurers().size());
    }
}