import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class UseFragmentsTest {

    @Test
    public void command() {
        ArrayList<String> input = new ArrayList<String>();
        input.add("6");
        input.add("30001");
        input.add("fragment");
        input.add("40001");
        Adventurer adventurer = new Adventurer(30001, "hero");

        adventurer.addFragment(new Fragment(40001, "testFragment1"));
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, adventurer);
        UseFragments useFragments = new UseFragments();
        useFragments.command(input, adventurers);
    }
}