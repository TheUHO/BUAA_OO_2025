import java.util.ArrayList;
import java.util.HashMap;

public class AddBottles implements CommandUtil {

    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        int advId = Integer.parseInt(inputInfo.get(1));
        int botId = Integer.parseInt(inputInfo.get(2));
        String name = inputInfo.get(3);
        int capacity = Integer.parseInt(inputInfo.get(4));
        String type = inputInfo.get(5);
        int combatEffect = Integer.parseInt(inputInfo.get(6));
        Adventurer adventurer = advs.get(advId); // 从冒险者列表中找到指定id的冒险者
        switch (type) {
            case "HpBottle": // 创建一个临时体力药水瓶
                HpBottle hpBottle = new HpBottle(botId, name, capacity, combatEffect);
                adventurer.addItem(hpBottle);
                break;

            case "AtkBottle": // 创建一个临时攻击药水瓶
                AtkBottle atkBottle = new AtkBottle(botId, name, capacity, combatEffect);
                adventurer.addItem(atkBottle);
                break;

            case "DefBottle": // 创建一个临时防御药水瓶
                DefBottle defBottle = new DefBottle(botId, name, capacity, combatEffect);
                adventurer.addItem(defBottle);
                break;
            default:
                System.out.println("Error: Invalid bottle type");
        }
    }
}
