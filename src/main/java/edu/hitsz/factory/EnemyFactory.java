package edu.hitsz.factory;
import edu.hitsz.aircraft.AbstractAircraft;

public interface EnemyFactory {
    //返回抽象产品（父类引用）
    AbstractAircraft  CreateEnemy();
}
