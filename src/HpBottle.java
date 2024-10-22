public class HpBottle extends Bottle {
    public HpBottle(int id, String name, int capacity, int combatEffectiveness) {
        super(id, name, capacity, combatEffectiveness);
    }

    @Override
    public int useBottle() {
        super.setEmpty();//使用瓶子后，瓶子为空
        return super.getCapacity();
    }

    public void printType() {
        System.out.print("HpBottle");
    }
}
