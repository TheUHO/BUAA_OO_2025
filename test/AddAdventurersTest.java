import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class AddAdventurersTest {

    @Test
    public void command() {
        ArrayList<String> input = new ArrayList<String>();
        input.add("1");
        input.add("30001");
        input.add("advName");
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        AddAdventurers addAdventurers = new AddAdventurers();
        addAdventurers.command(input, adventurers);
        assertEquals(1, adventurers.size());
    }
}