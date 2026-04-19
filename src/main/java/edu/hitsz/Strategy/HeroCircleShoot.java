package edu.hitsz.Strategy;

import edu.hitsz.bullet.*;
import java.util.*;

public class HeroCircleShoot implements ShootStrategy {
    @Override
    public List<BaseBullet> shoot(int muzzleX, int muzzleY, int speedY, int power) {
        List<BaseBullet> bullets = new ArrayList<>();
        int bulletCount = 20;
        double startAngle = 0;
        double endAngle = Math.PI;
        double angleStep = (endAngle - startAngle) / (bulletCount - 1);
        int speed = 4;

        for (int i = 0; i < bulletCount; i++) {
            double angle = startAngle + i * angleStep;
            // 计算每个子弹的 X/Y 速度
            int sx = (int) (speed * Math.cos(angle) * 3); // 水平方向速度
            int sy = (int) (speed * Math.sin(angle) * 3) + speedY / 2; // 垂直方向速度 + 向下偏移
            bullets.add(new HeroBullet(muzzleX, muzzleY, sx, sy, power));
        }

        return bullets;
    }
}