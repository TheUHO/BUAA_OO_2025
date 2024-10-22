import org.junit.Test;
import java.util.HashMap;
import java.util.ArrayList;
import static org.junit.Assert.*;

public class FragmentTest {

    @Test
    public void getId() {
        Fragment fragment = new Fragment(50001, "testFragment1");
        assertEquals(50001, fragment.getId());
    }

    @Test
    public void getName() {
        Fragment fragment = new Fragment(50001, "testFragment1");
        assertEquals("testFragment1", fragment.getName());
    }
}