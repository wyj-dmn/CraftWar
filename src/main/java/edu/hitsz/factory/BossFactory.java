package edu.hitsz.factory;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.BossEnemy;
import edu.hitsz.application.Main;

public class BossFactory implements EnemyFactory {
    @Override
    public AbstractAircraft CreateEnemy() {
        int x = (int) (Math.random() * (Main.WINDOW_WIDTH - 50));
        int y = (int) (Main.WINDOW_HEIGHT * 0.05);
        int speedX = 3;
        int speedY = 0;
        int hp = 120;
        return new BossEnemy(x, y, speedX, speedY, hp);
    }
}