package edu.hitsz.aircraft;

import edu.hitsz.Strategy.DStraightShoot;
import edu.hitsz.application.Main;

public class ElitePlusEnemy extends AbstractAircraft {

    public ElitePlusEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.bulletSpeedY=5;
        this.power=20;
        this.strategy=new DStraightShoot();
    }

    @Override
    public void forward() {
        
        super.forward();

        // 判定 y 轴向下飞行出界
        if (locationY >= Main.WINDOW_HEIGHT ) {
            vanish();
        }
        //左右来回移动
        if (getLocationX() <= 0 || getLocationX() >= Main.WINDOW_WIDTH) {
        speedX = -speedX;
                        }
    }

    
    }

