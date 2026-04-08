package edu.hitsz.Strategy;

import edu.hitsz.bullet.BaseBullet;
import java.util.List;

public interface ShootStrategy {
    List<BaseBullet> shoot(int x, int y, int speedY, int power);
}