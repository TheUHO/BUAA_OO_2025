import java.util.ArrayList;
import java.util.HashMap;

public class Fight implements CommandUtil {

    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        ArrayList<Adventurer> defenders = new ArrayList<Adventurer>();
        int advId = Integer.parseInt(inputInfo.get(1));
        String name = inputInfo.get(2);
        String type = inputInfo.get(3);
        int k = Integer.parseInt(inputInfo.get(4));
        int defense = 0;
        switch (type) {
            case "normal":
                for (int i = 0; i < k; i++) {
                    int defenderId = Integer.parseInt(inputInfo.get(5 + i));
                    Adventurer defender = advs.get(defenderId);
                    defense = (defender.getDef() > defense) ? defender.getDef() : defense;
                    defenders.add(defender);
                }
                break;
            case "chain":
                // 创建一个ArrayList来存储冒险家
                ArrayList<Adventurer> stackAdventurers = new ArrayList<Adventurer>();
                // 遍历输入信息，获取防御者ID
                for (int i = 0; i < k; i++) {
                    int defenderId = Integer.parseInt(inputInfo.get(5 + i));
                    // 根据ID获取防御者
                    Adventurer defender = advs.get(defenderId);
                    // 更新防御值
                    defense = (defender.getDef() > defense) ? defender.getDef() : defense;
                    // 将防御者添加到防御者列表中
                    defenders.add(defender);
                    // 将防御者添加到堆栈冒险家列表中
                    stackAdventurers.add(defender);
                }
                // 初始化堆栈
                int stack = 0;
                // 遍历堆栈冒险家列表
                for (int i = 1; i < 5; i++) {
                    // 获取堆栈冒险家列表的大小
                    int size = stackAdventurers.size();
                    // 如果堆栈大小等于堆栈冒险家列表的大小，则跳出循环
                    if (stack == size) {
                        break;
                    }
                    // 遍历堆栈冒险家列表
                    for (int j = stack; j < size; j++) {
                        // 获取防御者
                        Adventurer defender = stackAdventurers.get(j);
                        //#####bug1: stackAdventurers 写成 defenders
                        // 获取雇佣的冒险家列表
                        ArrayList<Adventurer> employees = defender.getHiredAdventurers();
                        // 遍历雇佣的冒险家列表
                        for (Adventurer employee : employees) {
                            // 更新防御值
                            defense = (employee.getDef() > defense) ? employee.getDef() : defense;
                            // 将雇佣的冒险家添加到堆栈冒险家列表中
                            stackAdventurers.add(employee);
                            // 如果防御者列表中不包含雇佣的冒险家，则将其添加到防御者列表中
                            if (!defenders.contains(employee)) {
                                defenders.add(employee);
                            }
                        }
                        // 更新堆栈
                        stack++;
                    }

                }
                break;
            default:
                break;
        }
        Adventurer adventurer = advs.get(advId);
        adventurer.fight(name, defenders, defense, type); // 与指定id的冒险者战斗
    }

}
