import java.util.ArrayList;

class ShdTreasure implements Treasure {
    @Override
    public void showInfo() {
        System.out.println("Cloak of Shadows");
    }

    @Override
    public void useBy(Adventurer adv) {
        ArrayList<Adventurer> employees = adv.getHiredAdventurers();
        adv.setDef(adv.getDef() + 40);
        for (Adventurer employee : employees) {
            employee.setDef(employee.getDef() + 40);
        }
    }
}