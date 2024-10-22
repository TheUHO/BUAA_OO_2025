import java.util.ArrayList;
import java.util.HashMap;

public class UseBottles implements CommandUtil {
    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        int advId = Integer.parseInt(inputInfo.get(1));
        int botId = Integer.parseInt(inputInfo.get(2));
        Adventurer adventurer = advs.get(advId);
        adventurer.useBottle(botId); // 尝试使用指定id的药瓶
    }
}
