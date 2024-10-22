import java.util.ArrayList;
import java.util.HashMap;

public class RemoveItems implements CommandUtil {

    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        int advId = Integer.parseInt(inputInfo.get(1));
        int itemId = Integer.parseInt(inputInfo.get(2));
        Adventurer adventurer = advs.get(advId);
        adventurer.removeItem(itemId); // 删除指定id的物品
    }
}
