package edu.hitsz.Strategy;

import java.util.LinkedList;
import java.util.List;

import edu.hitsz.bullet.BaseBullet;



public class NonShoot implements ShootStrategy {
    @Override
    public List<BaseBullet> shoot(int x, int y, int speedY, int power){
        return new LinkedList<>();
    }
}
