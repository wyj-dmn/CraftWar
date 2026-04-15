package edu.hitsz.aircraft;

import edu.hitsz.Strategy.ScatterShoot;

import edu.hitsz.application.Main;

public class AceEnemy extends AbstractAircraft {

    public AceEnemy(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.bulletSpeedY=6;
        this.power=30;
        this.strategy=new ScatterShoot();//this = 当前对象（当前实例)
    }

    
    @Override
    public void forward() {
        
        super.forward();

        // 判定 y 轴向下飞行出界
        if (locationY >= Main.WINDOW_HEIGHT ) {
            vanish();
        }
        //左右来回移动
        if (getLocationX() <=0 || getLocationX() >= Main.WINDOW_WIDTH) {
        speedX = -speedX;
                        }
    }

}
