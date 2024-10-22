import org.junit.Test;

import static org.junit.Assert.*;

public class BottleTest {

    @Test
    public void getId() {
        Bottle bottle = new Bottle(10001, "testBottle", 100, 400);
        assertEquals(10001, bottle.getId());
        
    }

    @Test
    public void printName() {
        Bottle bottle = new Bottle(10001, "testBottle", 100, 400);
        assertEquals("testBottle", bottle.getName());
    }

    @Test
    public void printCapacity() {
        Bottle bottle = new Bottle(10001, "testBottle", 100, 400);
        assertEquals(100, bottle.getCapacity());
    }

    @Test
    public void getName() {
        Bottle bottle = new Bottle(10001, "testBottle", 100, 400);
        assertEquals("testBottle", bottle.getName());
    }

    @Test
    public void getCapacity() {
        Bottle bottle = new Bottle(10001, "testBottle", 100, 400);
        assertEquals(100, bottle.getCapacity());
    }

    @Test
    public void isEmpty() {
        Bottle bottle = new Bottle(10001, "testBottle", 100, 400);
        assertEquals(false, bottle.isEmpty());
        assertEquals(401, bottle.useBottle());
        assertEquals(true, bottle.isEmpty());
    }

    @Test
    public void setEmpty() {
        Bottle bottle = new Bottle(10001, "testBottle", 100, 400);
        assertEquals(false, bottle.isEmpty());
        bottle.setEmpty();
        assertEquals(true, bottle.isEmpty());
    }

    @Test
    public void fillBottle() {
        Bottle bottle = new Bottle(10001, "testBottle", 100, 400);
        assertEquals(false, bottle.isEmpty());
        bottle.fillBottle();
        assertEquals(false, bottle.isEmpty());
    }

    @Test
    public void getIsTaken() {
        Adventurer adventurer = new Adventurer(30001, "hero");
        Bottle bottle = new Bottle(10001, "testBottle", 100, 400);
        assertEquals(false, bottle.getIsTaken());
        adventurer.addItem(bottle);
        adventurer.takeItem(10001);
        assertEquals(true, bottle.getIsTaken());
    }

    @Test
    public void getCombatEffectiveness() {
        Bottle bottle = new Bottle(10001, "testBottle", 100, 400);
        assertEquals(400, bottle.getCombatEffectiveness());
    }

    @Test
    public void useBottle() {
        Bottle bottle = new Bottle(10001, "testBottle", 100, 400);
        assertEquals(401, bottle.useBottle());
    }
}