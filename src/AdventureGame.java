import java.util.ArrayList;
import java.util.HashMap;

public class AdventureGame implements CommandUtil {
    @Override
    public void command(ArrayList<String> inputInfo, HashMap<Integer, Adventurer> advs) {
        int advId = Integer.parseInt(inputInfo.get(1));
        Adventurer adv = advs.get(advId);
        Guard shd = new Shd();
        if (shd.fight(adv)) {
            Treasure treasure = TreasureFactory.createTreasure(shd);
            treasure.showInfo(); // 显示获得的宝物信息
            treasure.useBy(adv);
        }
        Guard flm = new Flm();
        if (flm.fight(adv)) {
            Treasure treasure = TreasureFactory.createTreasure(flm);
            treasure.showInfo(); // 显示获得的宝物信息
            treasure.useBy(adv);
        }
        Guard stn = new Stn();
        if (stn.fight(adv)) {
            Treasure treasure = TreasureFactory.createTreasure(stn);
            treasure.showInfo(); // 显示获得的宝物信息
            treasure.useBy(adv);
        }
        Guard wnd = new Wnd();
        if (wnd.fight(adv)) {
            Treasure treasure = TreasureFactory.createTreasure(wnd);
            treasure.showInfo(); // 显示获得的宝物信息
            treasure.useBy(adv);
        }
        Guard frz = new Frz();
        if (frz.fight(adv)) {
            Treasure treasure = TreasureFactory.createTreasure(frz);
            treasure.showInfo(); // 显示获得的宝物信息
            treasure.useBy(adv);
        }
    }
}
