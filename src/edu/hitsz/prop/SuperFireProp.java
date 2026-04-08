package edu.hitsz.prop;


import edu.hitsz.Strategy.HeroCircleShoot;
import edu.hitsz.aircraft.HeroAircraft;

public class SuperFireProp extends AbstractProp {
    public SuperFireProp(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }
    @Override
    public void effect(HeroAircraft hero){
        System.out.println("FirePlusSupply active!");
        hero.setStrategy(new HeroCircleShoot());
    }   
}
