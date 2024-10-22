import java.util.ArrayList;
import java.util.HashMap;

public class AddDurabilities implements CommandUtil {
    
    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        int advId = Integer.parseInt(inputInfo.get(1));
        int equId = Integer.parseInt(inputInfo.get(2));
        Adventurer adventurer = advs.get(advId); // 从冒险者列表中找到指定id的冒险者
        adventurer.addDurability(equId); // 将装备存进冒险者背包中
    }

}
