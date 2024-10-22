import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class AddFragmentsTest {

    @Test
    public void command() {
        ArrayList<String> input = new ArrayList<String>();
        input.add("8");
        input.add("30001");
        input.add("40001");
        input.add("fragment");
        Adventurer adventurer = new Adventurer(30001, "hero");
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, adventurer);
        AddFragments addFragments = new AddFragments();
        addFragments.command(input, adventurers);
    }
}