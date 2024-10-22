public class DefBottle extends Bottle {
    public DefBottle(int id, String name, int capacity, int combatEffectiveness) {
        super(id, name, capacity, combatEffectiveness);
    }

    public void printType() {
        System.out.print("DefBottle");
    }
}
