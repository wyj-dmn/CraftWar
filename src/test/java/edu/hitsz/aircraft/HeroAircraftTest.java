package edu.hitsz.aircraft;

import edu.hitsz.Strategy.HeroCircleShoot;
import edu.hitsz.Strategy.HeroStraightShoot;
import edu.hitsz.bullet.BaseBullet;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HeroAircraftTest {
    private HeroAircraft hero;
    @BeforeEach
    void setUp() {
        hero = HeroAircraft.getInstance();
        // 关键：在每个 @Test 执行前，手动把策略设回默认
        hero.setStrategy(new HeroStraightShoot());
        hero.decreaseHp(-100); // 顺便把血回满
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void getInstance() {
        HeroAircraft h1 = HeroAircraft.getInstance();
        HeroAircraft h2 = HeroAircraft.getInstance();
        assertSame(h1, h2, "单例模式失败：两次获取的实例不一致！");
    }

    @Test
    void forward() {
        //英雄机由鼠标控制，不通过forward函数移动，则对他测试的时候飞机坐标绝对没变
        //获取坐标，调用forward，xy是不没变？
        int x = hero.getLocationX();
        int y = hero.getLocationY();

        hero.forward();
        assertEquals(x, hero.getLocationX(), "英雄机不应通过 forward 移动 X");
        assertEquals(y, hero.getLocationY(), "英雄机不应通过 forward 移动 Y");
    }

    @Test
    void shoot() {
        List<BaseBullet> bullets = hero.shoot();
        assertNotNull(bullets);
        assertEquals(1, bullets.size(), "初始射击子弹数量应为 1");
        assertEquals(40, bullets.get(0).getPower(), "子弹威力与预期不符");

    }


    @Test
    void shootCoordinateAndSpeed() {
        List<BaseBullet> bullets = hero.shoot();
        BaseBullet bullet = bullets.get(0);

        // 1. 坐标测试
        int expectedY = hero.getLocationY() + (-1 * 2);
        assertEquals(expectedY, bullet.getLocationY(), "子弹初始Y坐标计算错误");

        // 2. 速度测试
        //源代码里定义的那个速度
        int expectedSpeedY = -10;
        assertEquals(expectedSpeedY, bullet.getSpeedY(), "子弹初始速度计算错误");
    }

    @Test
    void crash() {
        int initialHp = hero.getHp();
        //模拟碰撞，减少血量
        hero.decreaseHp(30);
        //剩余血量硬为initial-30
        assertEquals(initialHp - 30, hero.getHp());
    }


    @Test
    void vanish() {
        // 1. 初始状态：验证飞机刚创建时是有效的
        assertFalse(hero.notValid(), "新创建的英雄机应该是有效的 (isValid=true)");
        //手动消失
        hero.vanish();
        // 3. 断言结果：验证标记位确实变为了无效
        assertTrue(hero.notValid(), "调用 vanish 后，英雄机应变为无效状态");
    }


    /*为什么不直接测试 SuperFireProp.effect(hero)？:
    英雄机只要能成功切换策略并射出正确的子弹，它的任务就完成了。
    至于道具怎么调用它，那是 PropTest 该操心的事。依然不打破抽象屏障*/
    @Test
    void setStrategy() {
        //获取直射初始状态
        List<BaseBullet> initialBullets = hero.shoot();
        int initialCount = initialBullets.size();

        //执行
        hero.setStrategy(new HeroCircleShoot());

        //射击再次
        List<BaseBullet> newBullets = hero.shoot();
        int newCount = newBullets.size();
        //数量变化？
        assertEquals(20, newCount);
    }
}