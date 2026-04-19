package edu.hitsz.Strategy;
import edu.hitsz.bullet.*;
import java.util.*;

public class DStraightShoot implements ShootStrategy {
    @Override
    public List<BaseBullet> shoot(int x, int y, int speedY, int power) {
        List<BaseBullet> bullets = new ArrayList<>();
        bullets.add(new EnemyBullet(x+2, y, 0, speedY, power));
        bullets.add(new EnemyBullet(x-2, y, 0, speedY, power));
        
        return bullets;
    }
}