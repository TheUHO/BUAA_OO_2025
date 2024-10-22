import java.util.ArrayList;
import java.util.HashMap;

public class TakeItems implements CommandUtil {
    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        int advId = Integer.parseInt(inputInfo.get(1));
        int id = Integer.parseInt(inputInfo.get(2));
        Adventurer adventurer = advs.get(advId);
        adventurer.takeItem(id);//尝试携带指定id的物品
    }
}
