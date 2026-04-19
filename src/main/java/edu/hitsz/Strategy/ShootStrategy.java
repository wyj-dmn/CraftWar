package edu.hitsz.Strategy;

import edu.hitsz.bullet.BaseBullet;
import java.util.List;

public interface ShootStrategy {
    List<BaseBullet> shoot(int muzzleX, int muzzleY, int speedY, int power);
}