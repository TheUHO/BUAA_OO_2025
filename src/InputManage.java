import java.util.ArrayList;
import java.util.HashMap;

public class InputManage {
    private ArrayList<String> inputInfo;

    public void oprationManage(ArrayList<String> input, HashMap<Integer, Adventurer> adventurers) {
        this.inputInfo = input;
        ArrayList<CommandUtil> operations = new ArrayList<>();
        operations.add(new AddAdventurers());
        operations.add(new AddBottles());
        operations.add(new AddEquipments());
        operations.add(new AddDurabilities());
        operations.add(new RemoveItems());
        operations.add(new TakeItems());
        operations.add(new UseBottles());
        operations.add(new AddFragments());
        operations.add(new UseFragments());
        operations.add(new Fight());
        operations.add(new Employ());
        operations.add(new AdventureGame());
        int op = Integer.parseInt(inputInfo.get(0));
        operations.get(op - 1).command(inputInfo, adventurers);
    }
}
//     public static void addAdventurers(ArrayList<String> inputInfo, 
//         HashMap<Integer, Adventurer> advs) {
//         int advId = Integer.parseInt(inputInfo.get(1));
//         String name = inputInfo.get(2);
//         Adventurer adventurer = new Adventurer(advId, name); // 创建一个临时冒险者
//         advs.put(advId, adventurer); // 将临时冒险者添加到冒险者列表中
//     }

//     public static void addBottles(ArrayList<String> inputInfo, 
//         HashMap<Integer, Adventurer> advs) {
//         int advId = Integer.parseInt(inputInfo.get(1));
//         int botId = Integer.parseInt(inputInfo.get(2));
//         String name = inputInfo.get(3);
//         int capacity = Integer.parseInt(inputInfo.get(4));
//         String type = inputInfo.get(5);
//         int combatEffect = Integer.parseInt(inputInfo.get(6));
//         Adventurer adventurer = advs.get(advId); // 从冒险者列表中找到指定id的冒险者
//         switch (type) {
//             case "HpBottle": // 创建一个临时体力药水瓶
//                 HpBottle hpBottle = new HpBottle(botId, name, capacity, combatEffect);
//                 adventurer.addItem(hpBottle);
//                 break;
                
//             case "AtkBottle": // 创建一个临时攻击药水瓶
//                 AtkBottle atkBottle = new AtkBottle(botId, name, capacity, combatEffect); 
//                 adventurer.addItem(atkBottle);
//                 break;
                
//             case "DefBottle": // 创建一个临时防御药水瓶
//                 DefBottle defBottle = new DefBottle(botId, name, capacity, combatEffect);
//                 adventurer.addItem(defBottle);
//                 break;
                
//             default: //未识别的类型
//                 throw new IllegalArgumentException("Unknown type: " + type);
//         }   
//     }

//     public static void addEquipments(ArrayList<String> inputInfo, 
//         HashMap<Integer, Adventurer> advs) {
//         int advId = Integer.parseInt(inputInfo.get(1));
//         int equId = Integer.parseInt(inputInfo.get(2));
//         String name = inputInfo.get(3);
//         int durability = Integer.parseInt(inputInfo.get(4));
//         String type = inputInfo.get(4);
//         int combatEffect = Integer.parseInt(inputInfo.get(5));
//         Equipment equipment = new Equipment(equId, name, durability, type, combatEffect); // 创建装备
//         Adventurer adventurer = advs.get(advId); // 从冒险者列表中找到指定id的冒险者
//         adventurer.addItem(equipment); // 将装备存进冒险者背包中
//     }

//     public static void addDurabilities(ArrayList<String> inputInfo, 
//         HashMap<Integer, Adventurer> advs) {
//         int advId = Integer.parseInt(inputInfo.get(1));
//         int equId = Integer.parseInt(inputInfo.get(2));
//         Adventurer adventurer = advs.get(advId); // 从冒险者列表中找到指定id的冒险者
//         adventurer.addDurability(equId); // 将装备存进冒险者背包中
//     }

//     public static void removeItems(ArrayList<String> inputInfo, 
//         HashMap<Integer, Adventurer> advs) {
//         int advId = Integer.parseInt(inputInfo.get(1));
//         int itemId = Integer.parseInt(inputInfo.get(2));
//         Adventurer adventurer = advs.get(advId);
//         adventurer.removeItem(itemId); // 删除指定id的物品
//     }

//     public static void takeItems(ArrayList<String> inputInfo,
//         HashMap<Integer, Adventurer> advs) {
//         int advId = Integer.parseInt(inputInfo.get(1));
//         int id = Integer.parseInt(inputInfo.get(2));
//         Adventurer adventurer = advs.get(advId);
//         adventurer.takeItem(id);//尝试携带指定id的物品
//     }

//     public static void useBottles(ArrayList<String> inputInfo, 
//         HashMap<Integer, Adventurer> advs) {
//         int advId = Integer.parseInt(inputInfo.get(1));
//         int botId = Integer.parseInt(inputInfo.get(2));
//         Adventurer adventurer = advs.get(advId);
//         adventurer.useBottle(botId); // 尝试使用指定id的药瓶
//     }
// }
