import java.util.ArrayList;

class FlmTreasure implements Treasure {
    @Override
    public void showInfo() {
        System.out.println("Flamebrand Sword");
    }

    @Override
    public void useBy(Adventurer adv) {
        ArrayList<Adventurer> employees = adv.getHiredAdventurers();
        adv.setAtk(adv.getAtk() + 40);
        for (Adventurer employee : employees) {
            employee.setAtk(employee.getAtk() + 40);
        }
    }
}