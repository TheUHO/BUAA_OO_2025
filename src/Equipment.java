public class Equipment extends Item {
    private String type; //装备类型
    private int durability; //装备耐久度
    
    public Equipment(int id, String name, int durability, String type, int combatEffect) {
        super(id, name, combatEffect);
        this.type = type;
        this.durability = durability;
    } //增加一个装备，存入id，名称，耐久度，战力，是否被携带
    
    @Override
    public int getId() {
        return super.getId();
    }
    
    @Override
    public String getName() {
        return super.getName();
    }

    public String getType() {
        return type;
    }
    
    public int getDurability() {
        return durability;
    }

    @Override
    public void printName() {
        System.out.print(super.getName()); //输出装备名称
    }

    public void printDurability() {
        System.out.print(durability); //输出装备耐久度
    }

    public void addDurability(int value) {
        this.durability += value;
    }

    @Override
    public int getCombatEffectiveness() {
        return super.getCombatEffectiveness();
    }

    @Override
    public boolean getIsTaken() {
        return super.getIsTaken();
    }

    @Override
    public void setNotTaken() {
        super.setNotTaken();//设置装备未被携带
    }

    public void fight(Adventurer attacker, Adventurer defender) {
        switch (type) {
            case "Axe":
                defender.setHitPoints(defender.getHitPoints() / 10);
                break;
            case "Sword":
                int hitPointDecrease1 = (int)(((long)getCombatEffectiveness()) + 
                    ((long)attacker.getAtk() - (long)defender.getDef()));
                defender.setHitPoints(defender.getHitPoints() - hitPointDecrease1);
                break;
            case "Blade":
                int hitPointDecrease2 = (int)(((long)getCombatEffectiveness()) + 
                    ((long)attacker.getAtk()));
                defender.setHitPoints(defender.getHitPoints() - hitPointDecrease2);
                break;
            default:
                System.out.println("Unknown type: " + type);
                break;
        }
        //如果耐久度为0，在adventurer类中remove
    } 
}
