public class Item {
    private final int id;
    private final String name;
    private final int combatEffectiveness;// 装备的战力
    private boolean isTaken;// 装备是否被携带

    public Item(int id, String name, int combatEffect) {
        this.id = id;
        this.name = name;
        this.combatEffectiveness = combatEffect;
        this.isTaken = false;
    } // 增加一个物品，存入id，名称，战力，是否被携带

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void printName() {
        System.out.print(name); // 输出装备名称
    }

    public int getCombatEffectiveness() {
        return combatEffectiveness;
    }

    public boolean getIsTaken() {
        return isTaken;
    }

    public void setIsTaken() {
        this.isTaken = true;
    }

    public void setNotTaken() {
        this.isTaken = false;
    }
}
