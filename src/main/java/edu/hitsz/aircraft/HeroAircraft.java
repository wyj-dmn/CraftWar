package edu.hitsz.aircraft;

import edu.hitsz.Strategy.HeroStraightShoot;

import edu.hitsz.Strategy.ShootStrategy;
import edu.hitsz.application.ImageManager;
import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.HeroBullet;

import java.util.LinkedList;
import java.util.List;

/**
 * 英雄飞机，游戏玩家操控
 * 
 * @author hitsz
 */
public class HeroAircraft extends AbstractAircraft {

    // 每次射击发射子弹数量
    private int shootNum = 1;

    // 子弹威力
    private int power = 30;

    // 子弹射击方向 (向上发射：-1，向下发射：1)
    private int direction = -1;

    private static HeroAircraft instance = null;

    private HeroAircraft(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
        this.bulletSpeedY = -10;
        this.power = 40;
        this.strategy = new HeroStraightShoot();
    }

    public static synchronized HeroAircraft getInstance() {
        if (instance == null) {
            instance = new HeroAircraft(Main.WINDOW_WIDTH / 2, Main.WINDOW_HEIGHT - ImageManager.HERO_IMAGE.getHeight(),
                    0, 0, 100);
        }
        return instance;
    }

    @Override
    public void forward() {
        // 英雄机由鼠标控制，不通过forward函数移动
    }

    @Override
    /**
     * 通过射击产生子弹
     * 
     * @return 射击出的子弹List
     */
    public List<BaseBullet> shoot() {
        // 1. 在飞机类里统一计算“枪口”位置
        int muzzleX = this.getLocationX();
        int muzzleY = this.getLocationY() + direction * 2; // 统一的物理偏移

        // 2. 把算好的、确定的“发射点”交给策略
        return this.strategy.shoot(muzzleX, muzzleY, this.bulletSpeedY, this.power);
    }



}
