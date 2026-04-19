package edu.hitsz.factory;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.ElitePlusEnemy;
import edu.hitsz.application.Main;

public class ElitePlusFactory implements EnemyFactory {
    @Override
    public AbstractAircraft CreateEnemy() {
        int x = (int) (Math.random() * (Main.WINDOW_WIDTH - 50));
        int y = (int) (Main.WINDOW_HEIGHT * 0.05);
        int speedX = 2;
        int speedY = 3;
        int hp = 105;
        return new ElitePlusEnemy(x, y, speedX, speedY, hp);
    }
}