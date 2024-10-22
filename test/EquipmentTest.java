import org.junit.Test;
import static org.junit.Assert.*;

public class EquipmentTest {

    @Test
    public void getId() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        assertEquals(20001, equipment1.getId());
    }

    @Test
    public void printName() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        assertEquals("testEquipment", equipment1.getName());
    }

    @Test
    public void printDurability() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        assertEquals(100, equipment1.getDurability());
    }

    @Test
    public void addDurability() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        equipment1.addDurability(10);
        assertEquals(110, equipment1.getDurability());
    }

    @Test
    public void getName() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        assertEquals("testEquipment", equipment1.getName());
    }

    @Test
    public void getDurability() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        assertEquals(100, equipment1.getDurability());
    }

    @Test
    public void getCombatEffectiveness() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        assertEquals(400, equipment1.getCombatEffectiveness());
    }

    @Test
    public void getIsTaken() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100,"Sword", 400);
        assertEquals(false, equipment1.getIsTaken());
        equipment1.setIsTaken();
        assertEquals(true, equipment1.getIsTaken());
    }

    @Test
    public void setNotTaken() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        equipment1.setNotTaken();
        assertEquals(false, equipment1.getIsTaken());
    }

    @Test
    public void fight() {
        Adventurer attacker = new Adventurer(30001, "hero");
        Equipment equipment = new Equipment(40001, "testEquipment1", 100, "Unknown", 100);
        attacker.addItem(equipment);
        attacker.takeItem(40001);
        Adventurer defender = new Adventurer(30002, "defender");
        defender.setHitPoints(1000);
        equipment.fight(attacker, defender);
    }
}