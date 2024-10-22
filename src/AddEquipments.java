import java.util.ArrayList;
import java.util.HashMap;

public class AddEquipments implements CommandUtil {
    
    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        int advId = Integer.parseInt(inputInfo.get(1));
        int equId = Integer.parseInt(inputInfo.get(2));
        String name = inputInfo.get(3);
        int durability = Integer.parseInt(inputInfo.get(4));
        String type = inputInfo.get(5);
        int combatEffect = Integer.parseInt(inputInfo.get(6));
        Equipment equipment = new Equipment(equId, name, durability, type, combatEffect); // 创建装备
        Adventurer adventurer = advs.get(advId); // 从冒险者列表中找到指定id的冒险者
        adventurer.addItem(equipment); // 将装备存进冒险者背包中
    }

}
