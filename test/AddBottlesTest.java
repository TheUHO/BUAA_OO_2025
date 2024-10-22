import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class AddBottlesTest {

    @Test
    public void command() {
        ArrayList<String> input = new ArrayList<String>();
        input.add("2");
        input.add("30001");
        input.add("123456");
        input.add("bottle1");
        input.add("200");
        input.add("HpBottle");
        input.add("0");
        Adventurer adventurer = new Adventurer(30001, "hero");
        HashMap<Integer, Adventurer> adventurers = new HashMap<Integer, Adventurer>();
        adventurers.put(30001, adventurer);
        AddBottles addBottles = new AddBottles();
        addBottles.command(input, adventurers);
        ArrayList<String> input2 = new ArrayList<String>();
        input2.add("2");
        input2.add("30001");
        input2.add("40001");
        input2.add("bottle2");
        input2.add("300");
        input2.add("AtkBottle");
        input2.add("400");
        addBottles.command(input2, adventurers);
        ArrayList<String> input3 = new ArrayList<String>();
        input3.add("2");
        input3.add("30001");
        input3.add("40002");
        input3.add("bottle3");
        input3.add("301");
        input3.add("DefBottle");
        input3.add("400");
        addBottles.command(input3, adventurers);
        ArrayList<String> input4 = new ArrayList<String>();
        input4.add("2");
        input4.add("30001");
        input4.add("40003");
        input4.add("bottle4");
        input4.add("301");
        input4.add("ErrorBottle");
        input4.add("400");
        addBottles.command(input4, adventurers);
    }
}