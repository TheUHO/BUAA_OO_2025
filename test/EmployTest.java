import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class EmployTest {

    @Test
    public void command() {
        ArrayList<String> input = new ArrayList<String>();
        input.add("11");
        input.add("30001");
        input.add("30002");
        Adventurer adventurer = new Adventurer(30001, "hero");
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, adventurer);
        Adventurer emplpoyee = new Adventurer(30002, "employee1");
        adventurers.put(30002, emplpoyee);
        Employ employ = new Employ();
        employ.command(input, adventurers);
    }
}