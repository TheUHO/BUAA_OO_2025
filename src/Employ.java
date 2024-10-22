import java.util.ArrayList;
import java.util.HashMap;

public class Employ implements CommandUtil {
    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        int advId = Integer.parseInt(inputInfo.get(1));
        int employeeId = Integer.parseInt(inputInfo.get(2));
        Adventurer adv = advs.get(advId);
        Adventurer employee = advs.get(employeeId);
        adv.employ(employee);
    }
}
