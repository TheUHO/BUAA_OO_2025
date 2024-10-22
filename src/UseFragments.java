import java.util.ArrayList;
import java.util.HashMap;

public class UseFragments implements CommandUtil {
    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        int advId = Integer.parseInt(inputInfo.get(1));
        String name = inputInfo.get(2);
        int welfareId = Integer.parseInt(inputInfo.get(3));
        Adventurer adventurer = advs.get(advId);
        adventurer.useFragment(name, welfareId); // 尝试使用指定id的碎片
    }
}
