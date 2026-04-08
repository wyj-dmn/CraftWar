package edu.hitsz.prop;


import edu.hitsz.Strategy.HeroScatterShoot;
import edu.hitsz.aircraft.HeroAircraft;

public class FireProp extends AbstractProp {
    public FireProp(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }
    @Override
    public void effect(HeroAircraft hero){
        System.out.println("FireSupply active!");
        //切换策略
        hero.setStrategy(new HeroScatterShoot());
    }
}
