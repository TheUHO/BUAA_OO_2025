import java.util.ArrayList;
import java.util.HashMap;

public class AddFragments implements CommandUtil {
    
    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        int advId = Integer.parseInt(inputInfo.get(1));
        int fragmentId = Integer.parseInt(inputInfo.get(2));
        String name = inputInfo.get(3);
        Adventurer adventurer = advs.get(advId);
        Fragment fragment = new Fragment(fragmentId, name); // 创建一个临时碎片
        adventurer.addFragment(fragment); // 添加指定id的碎片
    }
}
