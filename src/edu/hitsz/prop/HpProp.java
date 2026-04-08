package edu.hitsz.prop;

import edu.hitsz.aircraft.HeroAircraft;

public class HpProp extends AbstractProp{
    public HpProp(int locationX, int locationY, int speedX, int speedY) {
        super(locationX, locationY, speedX, speedY);
    }
    @Override
    public void effect(HeroAircraft hero){
        hero.setHp(hero.getHp() + 20);
    }
}
//hero.hp = Math.min(hero.getHp() + 20, hero.maxHp,hp和maxhp都是protected