package edu.hitsz.Strategy;
import edu.hitsz.bullet.*;
import java.util.*;

public class HeroStraightShoot implements ShootStrategy {
    @Override
    public List<BaseBullet> shoot(int x, int y, int speedY, int power) {
        List<BaseBullet> bullets = new ArrayList<>();
        bullets.add(new HeroBullet(x, y, 0, speedY, power));
        return bullets;
    }
}