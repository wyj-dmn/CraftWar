package edu.hitsz.factory;
import edu.hitsz.prop.AbstractProp;
import edu.hitsz.prop.BombProp;
import edu.hitsz.prop.FireProp;
import edu.hitsz.prop.FreezeProp;
import edu.hitsz.prop.HpProp;
import edu.hitsz.prop.SuperFireProp;


public class PropFactory {
    public static AbstractProp createProp(String type, int x, int y){
        switch(type){
            case "BombProp":
                return new BombProp(x, y, 0, 2);
            case "FireProp":
                return new FireProp(x, y, 0, 2);
            case "FreezeProp":
                return new FreezeProp(x, y, 0, 2);  
            case "HpProp":
                return new HpProp(x, y, 0, 2);
            case "SuperFireProp":
                return new SuperFireProp(x, y, 0, 2);
            default:
                return null;
        }
    }
}
