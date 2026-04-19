package edu.hitsz.factory;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.MobEnemy;
import edu.hitsz.application.Main;

public class MobFactory implements EnemyFactory {
    @Override
    public AbstractAircraft CreateEnemy() {
        int x = (int) (Math.random() * (Main.WINDOW_WIDTH - 50));
        int y = (int) (Main.WINDOW_HEIGHT * 0.05);
        int speedX = 0;
        int speedY = 5;
        int hp = 90;
        return new MobEnemy(x, y, speedX, speedY, hp);
    }
}