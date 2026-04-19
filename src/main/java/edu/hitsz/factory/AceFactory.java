package edu.hitsz.factory;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.AceEnemy;
import edu.hitsz.application.Main;

public class AceFactory implements EnemyFactory {
    @Override
    public AbstractAircraft CreateEnemy() {
        int x = (int) (Math.random() * (Main.WINDOW_WIDTH - 50));
        int y = (int) (Main.WINDOW_HEIGHT * 0.05);
        int speedX = 3;
        int speedY = 5;
        int hp = 120;
        return new AceEnemy(x, y, speedX, speedY, hp);
    }
}