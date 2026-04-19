package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;

import java.util.LinkedList;
import java.util.List;
import edu.hitsz.Strategy.ShootStrategy;
/**
 * 所有种类飞机的抽象父类
 * @author hitsz
 */
public abstract class AbstractAircraft extends AbstractFlyingObject {

    //最大生命值
    protected int maxHp;
    protected int hp;
    //wangyijia
    protected ShootStrategy strategy;
    protected int bulletSpeedY;
    protected int power;//
    public AbstractAircraft(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY);
        this.hp = hp;
        this.maxHp = hp;
    }
    
    
    public void decreaseHp(int decrease){
        hp -= decrease;
        if(hp <= 0){
            hp=0;
            vanish();
        }
    }

    public int getHp() {
        return hp;
    }
//设置血量，我写的
    public void setHp(int hp) {
        this.hp = Math.max(0, Math.min(hp, this.maxHp));
    }
    /**
     * 飞机射击方法
     * @return
     *  可射击对象需实现，返回子弹列表
     *  非可射击对象空实现，返回空列表
     */
    //wangyijia
    public int getLocationX(){
        return locationX;
    }
    public int getLocationY(){
        return locationY;
    }
    
    //策略设置,在游戏过程中动态切换
    public void setStrategy(ShootStrategy strategy){
        this.strategy=strategy;
    }

    //射击方法
    public List<BaseBullet> shoot(){
        if (strategy == null) return new LinkedList<>();
        return strategy.shoot(this.locationX, this.locationY,bulletSpeedY,power);
    }

}


