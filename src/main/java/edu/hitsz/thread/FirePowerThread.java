package edu.hitsz.thread;

import edu.hitsz.Strategy.HeroStraightShoot;
import edu.hitsz.Strategy.ShootStrategy;
import edu.hitsz.aircraft.HeroAircraft;

public class FirePowerThread extends Thread {
    private HeroAircraft heroAircraft;
    private ShootStrategy targetStrategy; // 增加一个成员变量存放目标策略
    private int duration = 5000;

    // 构造函数：传入英雄机实例和想要切换成的策略
    public FirePowerThread(HeroAircraft heroAircraft, ShootStrategy strategy) {
        this.heroAircraft = heroAircraft;
        this.targetStrategy = strategy;
    }

    @Override
    public void run() {
        // 1. 切换为传入的增强策略（散射或环射）
        heroAircraft.setStrategy(targetStrategy);

        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // 2. 自动恢复为初始的直射策略
        heroAircraft.setStrategy(new HeroStraightShoot());
    }
}