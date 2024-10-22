import java.util.ArrayList;
import java.util.HashMap;

public class AddAdventurers implements CommandUtil {
    
    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        int advId = Integer.parseInt(inputInfo.get(1));
        String name = inputInfo.get(2);
        Adventurer adventurer = new Adventurer(advId, name); // 创建一个临时冒险者
        advs.put(advId, adventurer); // 将临时冒险者添加到冒险者列表中
    }
}
