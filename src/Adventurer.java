import java.util.HashMap;
import java.util.Iterator;
import java.util.ArrayList;

public class Adventurer {
    private final int id;// 冒险者的ID
    private final String name;// 冒险者的名字
    private int hitPoints;// 冒险者的体力
    private int atk;// 冒险者的攻击力
    private int def;// 冒险者的防御力
    private HashMap<Integer, Item> items;// 冒险者的物品，包括瓶子和装备
    private ArrayList<ArrayList<Fragment>> fragmentsArrayList;// 冒险者的碎片列表
    private ArrayList<Adventurer> hiredAdventurers;// 雇佣的冒险者
    private ArrayList<Integer> supportTimes;// 雇佣的冒险者支援次数

    public Adventurer(int id, String name) {
        this.id = id;
        this.name = name;
        this.hitPoints = 500;
        this.atk = 1;
        this.def = 0;
        this.items = new HashMap<>();
        this.fragmentsArrayList = new ArrayList<>();
        this.hiredAdventurers = new ArrayList<>();
        this.supportTimes = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public int getAtk() {
        return atk;
    }

    public void setAtk(int atk) {
        this.atk = atk;

    }

    public int getDef() {
        return def;
    }

    public void setDef(int def) {
        this.def = def;
    }

    public HashMap<Integer, Item> getItems() {
        return items;
    }

    public ArrayList<ArrayList<Fragment>> getFragmentsArrayList() {
        return fragmentsArrayList;
    }

    public ArrayList<Adventurer> getHiredAdventurers() {
        return hiredAdventurers;
    }

    public int getComprehensiveCE() {
        int comprehensiveCE = def + atk;
        for (Item item : items.values()) {
            if (item.getIsTaken() == false) {
                continue;
            }
            comprehensiveCE += item.getCombatEffectiveness();
        }
        for (Adventurer adventurer : hiredAdventurers) {
            comprehensiveCE += adventurer.getDef() + adventurer.getAtk();
        }
        return comprehensiveCE;

    }

    public void addItem(Item item) {
        // 向冒险者的物品列表中添加物品
        if (item instanceof Equipment) {
            Equipment equipment = (Equipment) item;
            items.put(equipment.getId(), equipment);
        } else if (item instanceof Bottle) {
            Bottle bottle = (Bottle) item;
            items.put(bottle.getId(), bottle);
        }
    }

    public void addFragment(Fragment fragment) {
        for (ArrayList<Fragment> fragments : fragmentsArrayList) {
            if (fragments.get(0).getName().equals(fragment.getName())) {
                fragments.add(fragment);
                return;
            }
        }
        ArrayList<Fragment> newFragments = new ArrayList<>();
        newFragments.add(fragment);
        fragmentsArrayList.add(newFragments);
    }

    public void addDurability(int id) {
        // 根据装备的ID增加装备的耐久度
        Item item = items.get(id);
        if (item instanceof Equipment) {
            Equipment equipment = (Equipment) item;
            equipment.addDurability(1);
            equipment.printName();
            System.out.print(" ");
            equipment.printDurability();
            System.out.println();
        }
    }

    public void removeItem(int id) {
        // 根据物品的ID删除物品
        Item item = items.get(id);
        if (item instanceof Equipment) {
            Equipment equipment = (Equipment) item;
            System.out.print(equipment.getType());
            System.out.print(" ");
            equipment.printName();
            System.out.print(" ");
            equipment.printDurability();
        } else if (item instanceof Bottle) {
            Bottle bottle = (Bottle) item;
            if (bottle instanceof HpBottle) {
                HpBottle hpBottle = (HpBottle) bottle;
                hpBottle.printType();
                System.out.print(" ");
                hpBottle.printName();
                System.out.print(" ");
                hpBottle.printCapacity();
            } else if (bottle instanceof AtkBottle) {
                AtkBottle atkBottle = (AtkBottle) bottle;
                atkBottle.printType();
                System.out.print(" ");
                atkBottle.printName();
                System.out.print(" ");
                atkBottle.printCapacity();
            } else if (bottle instanceof DefBottle) {
                DefBottle defBottle = (DefBottle) bottle;
                defBottle.printType();
                System.out.print(" ");
                defBottle.printName();
                System.out.print(" ");
                defBottle.printCapacity();
            }
        }
        // System.out.print(item.getName() + " " + item.getId());// 输出
        items.remove(item.getId()); // 删除物品
        System.out.println();
    }

    public void takeItem(int id) {
        // 根据物品的ID找到物品
        Item item = items.get(id);
        if (item != null) {
            if (item instanceof Equipment) {
                for (Item equipment : items.values()) {
                    if (equipment instanceof Equipment) {
                        if (equipment.getName().equals(item.getName()) && equipment != item) {
                            if (equipment.getIsTaken() == true) {
                                equipment.setNotTaken(); // 设置已携带的装备为未携带
                                item.setIsTaken(); // 设置物品为已携带
                                return; // 直接返回
                            }
                        }
                    }
                }
            } else if (item instanceof Bottle) {
                int maxBottle = (atk + def) / 5 + 1; // 最多携带的瓶子数量
                int count = 0; // 已携带的瓶子数量
                for (Item bottle : items.values()) {
                    if (bottle instanceof Bottle) {
                        if (bottle.getName().equals(item.getName()) && bottle != item) {
                            if (bottle.getIsTaken() == true) {
                                count++;
                            }
                        }
                    }
                }
                if (count >= maxBottle) {
                    return;
                }
            }
        }
        item.setIsTaken(); // 设置物品为已携带
    }

    public void useBottle(int id) {
        // 根据瓶子的ID使用瓶子
        Item item = items.get(id);
        if (item instanceof Bottle) {
            Bottle bottle = (Bottle) item;
            if (bottle.getIsTaken() == false) { // 判断瓶子是否被携带
                System.out.print(getName()); // 未携带则使用失败
                System.out.print(" fail to use ");
                System.out.println(bottle.getName());
            } else if (bottle.isEmpty() == true) {
                System.out.print(getName()); // 使用成功输出冒险者名字
                System.out.print(" ");
                System.out.print(getHitPoints());// 输出体力值、攻击力、防御力
                System.out.print(" ");
                System.out.print(getAtk());
                System.out.print(" ");
                System.out.println(getDef());
                items.remove(id); // 瓶子为空则丢弃瓶子
            } else {
                if (bottle instanceof HpBottle) {
                    hitPoints += bottle.useBottle(); // 使用瓶子并增加体力
                } else if (bottle instanceof AtkBottle) {
                    atk += bottle.useBottle(); // 使用瓶子并增加攻击力
                } else if (bottle instanceof DefBottle) {
                    def += bottle.useBottle(); // 使用瓶子并增加防御力
                }
                System.out.print(getName()); // 使用成功输出冒险者名字
                System.out.print(" ");
                System.out.print(getHitPoints());// 输出体力值、攻击力、防御力
                System.out.print(" ");
                System.out.print(getAtk());
                System.out.print(" ");
                System.out.println(getDef());

            }
        }
    }

    public void useFragment(String name, int welfareId) {
        // 根据碎片的名字和福利ID使用碎片
        boolean enough = false;
        for (ArrayList<Fragment> fragments : fragmentsArrayList) {
            if (fragments.get(0).getName().equals(name)) {
                if (fragments.size() < 5) {
                    System.out.println(fragments.size() + ": Not enough fragments collected yet");
                    return;
                } else {
                    enough = true;
                    Iterator<Fragment> iterator = fragments.iterator();
                    int count = 0;
                    while (iterator.hasNext()) { // 删除碎片
                        Fragment fragment = iterator.next();
                        if (count < 5) {
                            iterator.remove();
                            count++;
                        } else {
                            break;
                        }
                    }
                    if (fragments.isEmpty()) { // 如果碎片数量为0则删除碎片列表
                        fragmentsArrayList.remove(fragments);
                    }
                }

                break;
            }
        }
        if (enough) {
            // 满足兑换条件，呈现福利
            if (items.containsKey(welfareId)) {
                Item welItem = items.get(welfareId);
                if (welItem instanceof Bottle) { // a 拥有匹配的药水瓶
                    Bottle welBottle = (Bottle) welItem;
                    if (welBottle.isEmpty() == true) {
                        welBottle.fillBottle();
                    }
                    System.out.println(welBottle.getName() + " " + welBottle.getCapacity());
                } else if (welItem instanceof Equipment) { // b 拥有匹配的装备
                    Equipment welEquipment = (Equipment) welItem;
                    welEquipment.addDurability(1);
                    System.out.println(welEquipment.getName() + " " + welEquipment.getDurability());
                }
            } else { // c 未拥有匹配的药水瓶或装备
                HpBottle welHpBottle = new HpBottle(welfareId, name, 100, 0);
                items.put(welfareId, welHpBottle);
                System.out.println("Congratulations! HpBottle "
                        + welHpBottle.getName() + " acquired");
            }
        }
    }

    public void fight(String name, ArrayList<Adventurer> defenders, int defense, String type) {
        // 冒险者战斗
        Equipment equipment = null;
        for (Item item : items.values()) {
            if (item instanceof Equipment) {
                equipment = (Equipment) item;
                if (equipment.getName().equals(name) && equipment.getIsTaken() == true) {
                    break;
                }
            }
        }
        if (!equipment.getName().equals(name) || !equipment.getIsTaken()) {
            System.out.println("Adventurer " + this.getId() + " defeated");
            return;
        }
        if ((long) (this.getAtk()) + (long) (equipment.getCombatEffectiveness()) 
            <= (long) (defense)) {
            System.out.println("Adventurer " + this.getId() + " defeated");
            return;
        }
        switch (type) {
            case "normal": // 普通攻击
                ArrayList<Integer> defenderIds = new ArrayList<>(); // 被攻击者id
                for (int i = 0; i < defenders.size(); i++) {
                    Adventurer defender = defenders.get(i);
                    int hitPoint = defender.getHitPoints(); // 被攻击者血量
                    equipment.fight(this, defender);
                    // 如果血量减半，接受援助
                    if (defender.getHitPoints() <= hitPoint / 2) { // ##### bug2: hitPoint 未除2
                        defenderIds.add(i); // 添加被攻击者id
                    }
                    System.out.println(defender.getName() + " " + defender.getHitPoints());
                }
                equipment.addDurability(-1); // 装备耐久度减1
                if (equipment.getDurability() == 0) {
                    this.items.remove(equipment.getId());
                }
                for (Integer id : defenderIds) {
                    Adventurer defender = defenders.get(id);
                    defender.getSupport();
                }
                break;
            case "chain": // 递归攻击
                // 计算被攻击者失去的总体力值
                int totalDecHitPoints = 0;
                for (Adventurer defender : defenders) {
                    int hitPoint = defender.getHitPoints(); // 被攻击者血量
                    equipment.fight(this, defender);
                    totalDecHitPoints += hitPoint - defender.getHitPoints();
                }
                equipment.addDurability(-1); // 装备耐久度减1
                if (equipment.getDurability() == 0) {
                    this.items.remove(equipment.getId());
                }
                System.out.println(totalDecHitPoints); // 打印被攻击者
                break;
            default:
                break;
        }
    }

    public void employ(Adventurer employee) {
        // 雇佣冒险者
        hiredAdventurers.add(employee);
        supportTimes.add(0); // 初始化支援次数为0
    }

    public void getSupport() {
        // 获得支援
        ArrayList<Integer> employeeIds = new ArrayList<>(); // 记录要删除的被雇佣者ID
        for (int i = 0; i < hiredAdventurers.size(); i++) {
            Adventurer employee = hiredAdventurers.get(i);
            employee.support(this);
            Integer times = supportTimes.get(i);
            // 支援次数加1 并判断是否超过3次
            supportTimes.set(i, times + 1);
            if (supportTimes.get(i) > 3) {
                employeeIds.add(hiredAdventurers.get(i).getId());
            }
        }
        for (int i = 0; i < employeeIds.size(); i++) {
            int employeeId = employeeIds.get(i);
            Adventurer employee = null;
            for (Adventurer adventurer : hiredAdventurers) {
                if (adventurer.getId() == employeeId) {
                    employee = adventurer;
                    break;
                }
            }
            hiredAdventurers.remove(employee); // 删除被雇佣者
        }
        Iterator<Integer> iterator = supportTimes.iterator();
        while (iterator.hasNext()) { // 删除支援次数超过3次的被雇佣者的支援次数
            Integer times = iterator.next();
            if (times > 3) {
                iterator.remove();
            }
        }        
    }

    public void support(Adventurer employer) {
        // 支援雇主
        ArrayList<Integer> equipmentIds = new ArrayList<>(); // 记录要删除的装备ID
        for (Item item : items.values()) {
            if (item instanceof Equipment) {
                Equipment equipment = (Equipment) item;
                if (equipment.getIsTaken() == true) {
                    Equipment newEquipment = new Equipment(equipment.getId(),
                        equipment.getName(), equipment.getDurability(),
                            equipment.getType(), equipment.getCombatEffectiveness());
                    employer.addItem(newEquipment);
                    equipmentIds.add(equipment.getId());
                }
            }
        }
        for (Integer id : equipmentIds) {
            items.remove(id); // 移除装备
        }
    }
}
