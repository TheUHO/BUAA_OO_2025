import java.util.ArrayList;

class FrzTreasure implements Treasure {
    @Override
    public void showInfo() {
        System.out.println("Frostbite Staff");
    }

    @Override
    public void useBy(Adventurer adv) {
        ArrayList<Adventurer> employees = adv.getHiredAdventurers();
        adv.setAtk(adv.getAtk() + 50);
        for (Adventurer employee : employees) {
            employee.setAtk(employee.getAtk() + 50);
        }
    }
}
