package edu.hitsz.aircraft;

import edu.hitsz.Strategy.CircleShoot;
import edu.hitsz.application.Main;

public class BossEnemy extends AbstractAircraft {

    public BossEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.bulletSpeedY=7;
        this.power=40;
        this.strategy=new CircleShoot();
    }

    @Override
    public void forward() {
        
        super.forward();if (locationX <= 0 || locationX >= Main.WINDOW_WIDTH) {
            speedX = -speedX;
        }
    }

    
}
