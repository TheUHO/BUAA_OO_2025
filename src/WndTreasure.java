import java.util.ArrayList;

class WndTreasure implements Treasure {
    @Override
    public void showInfo() {
        System.out.println("Windrunner Boots");
    }

    @Override
    public void useBy(Adventurer adv) {
        ArrayList<Adventurer> employees = adv.getHiredAdventurers();
        adv.setDef(adv.getDef() + 30);
        for (Adventurer employee : employees) {
            employee.setDef(employee.getDef() + 30);
        }
    }
}

