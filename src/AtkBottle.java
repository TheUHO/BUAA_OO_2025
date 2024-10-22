public class AtkBottle extends Bottle {
    public AtkBottle(int id, String name, int capacity, int combatEffectiveness) {
        super(id, name, capacity, combatEffectiveness);
    }

    public void printType() {
        System.out.print("AtkBottle");
    }
}
