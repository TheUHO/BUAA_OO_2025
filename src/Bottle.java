public class Bottle extends Item {
    private int capacity;// 瓶子的容量
    private boolean isEmpty;// 瓶子是否为空

    public Bottle(int id, String name, int capacity, int combatEffectiveness) {
        super(id, name, combatEffectiveness);
        this.capacity = capacity;
        this.isEmpty = false;// 初始为非空
    }

    @Override
    public int getId() {
        return super.getId();
    }

    @Override
    public String getName() {
        return super.getName();
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public void printName() {
        System.out.print(super.getName());
    }

    public void printCapacity() {
        System.out.print(capacity);
    }

    public boolean isEmpty() {
        return isEmpty;
    }

    public void setEmpty() {
        this.isEmpty = true;
    }

    public void fillBottle() {
        this.isEmpty = false;
    }

    @Override
    public boolean getIsTaken() {
        return super.getIsTaken();
    }

    @Override
    public int getCombatEffectiveness() {
        return super.getCombatEffectiveness();
    }

    public int useBottle() {
        this.isEmpty = true;// 使用瓶子后，瓶子为空
        return super.getCombatEffectiveness() + capacity / 100;// 使用瓶子返回CE+capacity/100
    }
}
