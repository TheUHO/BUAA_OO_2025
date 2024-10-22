import org.junit.Test;

import static org.junit.Assert.*;

public class ItemTest {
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
    public void getName() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        assertEquals("testEquipment", equipment1.getName());
    }

    @Test
    public void getCombatEffectiveness() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        assertEquals(400, equipment1.getCombatEffectiveness());
    }

    @Test
    public void getIsTaken() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        assertEquals(false, equipment1.getIsTaken());
        equipment1.setIsTaken();
        assertEquals(true, equipment1.getIsTaken());
    }

    @Test
    public void setIsTaken() {
        Equipment equipment1 = new Equipment(20001, "testEquipment", 100, "Sword", 400);
        assertEquals(false, equipment1.getIsTaken());
        equipment1.setIsTaken();
        assertEquals(true, equipment1.getIsTaken());
    }
}