package edu.hitsz.factory;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.EliteEnemy;
import edu.hitsz.application.Main;

public class EliteFactory implements EnemyFactory {
    @Override
    public AbstractAircraft CreateEnemy() {
        int x = (int) (Math.random() * (Main.WINDOW_WIDTH - 50));
        int y = (int) (Main.WINDOW_HEIGHT * 0.05);
        int speedX = 0;
        int speedY = 2;
        int hp = 90;
        return new EliteEnemy(x, y, speedX, speedY, hp);
    }
}