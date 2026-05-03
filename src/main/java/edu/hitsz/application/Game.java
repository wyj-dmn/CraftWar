package edu.hitsz.application;

import edu.hitsz.Strategy.HeroCircleShoot;
import edu.hitsz.Strategy.HeroScatterShoot;
import edu.hitsz.aircraft.*;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.factory.MobFactory;
import edu.hitsz.prop.AbstractProp;
import edu.hitsz.prop.BombProp;
import edu.hitsz.prop.FireProp;
import edu.hitsz.prop.SuperFireProp;
import edu.hitsz.thread.MusicThread;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.factory.EnemyFactory;

import edu.hitsz.factory.EliteFactory;
import edu.hitsz.factory.ElitePlusFactory;
import edu.hitsz.factory.AceFactory;
import edu.hitsz.factory.BossFactory;
import edu.hitsz.factory.PropFactory;

import edu.hitsz.DAO.ScoreValue;
import edu.hitsz.DAO.ScoreValueDao;
import edu.hitsz.DAO.ScoreValueDaoImp;


import edu.hitsz.thread.MusicThread;
import edu.hitsz.thread.FirePowerThread;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.*;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.*;
import edu.hitsz.view.GameFrame;
/**
 * 游戏主面板，游戏启动
 * 
 * @author hitsz
 */
public class Game extends JPanel {
    private MusicThread bossBgmThread;
    private String difficulty;
    private long startTime;
    private int backGroundTop = 0;

    // 调度器, 用于定时任务调度
    private final Timer timer;
    // 时间间隔(ms)，控制刷新频率
    private final int timeInterval = 40;

    private final HeroAircraft heroAircraft;
    private final List<AbstractAircraft> enemyAircrafts;
    private final List<BaseBullet> heroBullets;
    private final List<BaseBullet> enemyBullets;
    private final List<AbstractProp> props;

    // 屏幕中出现的敌机最大数量
    private final int enemyMaxNumber = 5;

    // 敌机生成周期
    protected double enemySpawnCycle = 20;
    private int enemySpawnCounter = 0;

    // 英雄机和敌机射击周期
    protected double shootCycle = 20;
    private int shootCounter = 0;

    // 当前玩家分数
    private int score = 0;
    private int BoarderScore = 200;
    // 游戏结束标志
    private boolean gameOverFlag = false;
    // 工厂
    EnemyFactory Enemyfactory;
    //DAO
    private ScoreValueDao dao;
    private String filePath;
    private String playerName;
    //切换界面
    private GameFrame fatherFrame;

    private MusicThread bgmThread;

    public Game(String difficulty,String playerName,GameFrame fatherFrame) {
        this.difficulty = difficulty;
        this.playerName = playerName;
        this.fatherFrame = fatherFrame;
        this.startTime = System.currentTimeMillis();

        heroAircraft = HeroAircraft.getInstance();

        enemyAircrafts = new LinkedList<>();
        heroBullets = new LinkedList<>();
        enemyBullets = new LinkedList<>();
        props = new LinkedList<>();
        if(difficulty.equals("easy")){
            filePath ="easy.txt";
        }
        else if(difficulty.equals("medium")){
            filePath="medium.txt";
        }
        else{
            filePath="hard.txt";
        }
        dao = new ScoreValueDaoImp(filePath);
        // 启动英雄机鼠标监听
        new HeroController(this, heroAircraft);

        this.timer = new Timer("game-action-timer", true);
        this.playerName = playerName;
        this.fatherFrame = fatherFrame;


        this.bgmThread = new MusicThread("src/videos/bgm.wav", true);
        this.bgmThread.start();
    }

    /**
     * 游戏启动入口，执行游戏逻辑
     */
    public void action() {

        // 定时任务：绘制、对象产生、碰撞判定、及结束判定
        TimerTask task = new TimerTask() {
            @Override
            public void run() {

                enemySpawnCounter++;// 计时

                if (enemySpawnCounter >= enemySpawnCycle) {
                    enemySpawnCounter = 0;// 重新计时，保证每固定帧数刷新
                    // 优先判断BOss
                    if (score >= BoarderScore) {
                        Enemyfactory = new BossFactory();
                        AbstractAircraft boss = Enemyfactory.CreateEnemy();
                        enemyAircrafts.add(boss);
                        BoarderScore += 200;
                        if (bossBgmThread == null) {
                            bossBgmThread = new MusicThread("src/videos/bgm_boss.wav", true);
                            bossBgmThread.start();
                        }

                    }
                    // 产生普通敌机
                    double random = Math.random();

                    if (enemyAircrafts.size() < enemyMaxNumber) {

                        if (random < 0.5) {
                            Enemyfactory = new MobFactory();
                        } else if (random < 0.7) {
                            Enemyfactory = new EliteFactory();
                        } else if (random < 0.95) {
                            Enemyfactory = new ElitePlusFactory();
                        } else {
                            Enemyfactory = new AceFactory();
                        }
                        AbstractAircraft enemy = Enemyfactory.CreateEnemy();
                        enemyAircrafts.add(enemy);
                    }
                }

                // 飞机发射子弹
                shootAction();
                // 子弹移动
                bulletsMoveAction();
                // 飞机移动
                aircraftsMoveAction();

                // 撞击检测
                crashCheckAction();
                // 后处理
                postProcessAction();
                // 重绘界面
                repaint();
                // 游戏结束检查
                checkResultAction();
            }
        };
        // 以固定延迟时间进行执行：本次任务执行完成后，延迟 timeInterval 再执行下一次
        timer.schedule(task, 0, timeInterval);

    }

    // ***********************
    // Action 各部分
    // ***********************
    private void playSound(String fileName) {
        // false 表示不循环播放，播放完即销毁线程
        new MusicThread("src/videos/" + fileName, false).start();
    }
    private void shootAction() {
        shootCounter++;
        if (shootCounter >= shootCycle) {
            shootCounter = 0;
            // 英雄机射击
            heroBullets.addAll(heroAircraft.shoot());
            // TODO 敌机射击√
            for (AbstractAircraft enemy : enemyAircrafts) {
                enemyBullets.addAll(enemy.shoot());
            }
        }
    }

    private void bulletsMoveAction() {
        for (BaseBullet bullet : heroBullets) {
            bullet.forward();
        }
        for (BaseBullet bullet : enemyBullets) {
            bullet.forward();
        }
    }

    private void aircraftsMoveAction() {
        for (AbstractAircraft enemyAircraft : enemyAircrafts) {
            enemyAircraft.forward();
        }

        for (AbstractProp prop : props) {
            prop.forward();
        }

    }

    /**
     * 碰撞检测：
     * 1. 敌机攻击英雄
     * 2. 英雄攻击/撞击敌机
     * 3. 英雄获得补给
     */
    private void crashCheckAction() {

        // TODO 敌机子弹攻击英雄机√
        // 后续可能需要根据不同敌机设置频率？
        for (BaseBullet bullet : enemyBullets) {
            if (bullet.notValid()) {
                continue;
            }
            if (heroAircraft.crash(bullet)) {
                heroAircraft.decreaseHp(bullet.getPower());
                bullet.vanish();
            }
        }

        // 英雄子弹攻击敌机
        for (BaseBullet bullet : heroBullets) {
            if (bullet.notValid()) {
                continue;
            }
            for (AbstractAircraft enemyAircraft : enemyAircrafts) {
                if (enemyAircraft.notValid()) {
                    // 已被其他子弹击毁的敌机，不再检测
                    // 避免多个子弹重复击毁同一敌机的判定
                    continue;
                }
                if (enemyAircraft.crash(bullet)) {
                    // 敌机撞击到英雄机子弹
                    // 敌机损失一定生命值
                    enemyAircraft.decreaseHp(bullet.getPower());
                    bullet.vanish();
                    if (enemyAircraft.notValid()) {
                        // TODO 获得分数，产生道具补给
                        score += 10;
                        playSound("bullet_hit.wav");
                        // Boss特殊处理
                        if (enemyAircraft instanceof BossEnemy) {
                            String[] types = { "HpProp", "FireProp", "BombProp", "FreezeProp", "SuperFireProp" };
                            for (int i = 0; i < 3; i++) {
                                String type = types[(int) (Math.random() * types.length)];
                                AbstractProp prop = PropFactory.createProp(type,
                                        enemyAircraft.getLocationX() + (int) (Math.random() * 20 - 10),
                                        enemyAircraft.getLocationY());
                                props.add(prop);
                            }
                        } else {
                            String[] types;
                            if (enemyAircraft instanceof AceEnemy) {
                                types = new String[] { "HpProp", "FireProp", "BombProp", "FreezeProp",
                                        "SuperFireProp" };
                            } else if (enemyAircraft instanceof ElitePlusEnemy) {
                                types = new String[] { "HpProp", "FireProp", "BombProp", "SuperFireProp" };

                            } else {
                                types = null;
                            }
                            if (types != null) {
                                String type = types[(int) (Math.random() * types.length)];
                                AbstractProp prop = PropFactory.createProp(type, enemyAircraft.getLocationX(),
                                        enemyAircraft.getLocationY());
                                props.add(prop);
                            }
                        }

                    }

                    // 英雄机 与 敌机 相撞，均损毁
                    if (enemyAircraft.crash(heroAircraft) || heroAircraft.crash(enemyAircraft)) {
                        enemyAircraft.vanish();
                        heroAircraft.decreaseHp(Integer.MAX_VALUE);
                    }
                }
            }

            // Todo: 我方获得道具，道具生效
            for (AbstractProp prop : props) {
                if (prop.notValid()) {
                    continue;
                }
                if (heroAircraft.crash(prop)) {
                    playSound("get_supply.wav");

                    if (prop instanceof BombProp) {
                        playSound("bomb_explosion.wav");
                    }
                    if (prop instanceof FireProp) {
                        new FirePowerThread(heroAircraft, new HeroScatterShoot()).start();
                    }
                    if (prop instanceof SuperFireProp) {
                        new FirePowerThread(heroAircraft, new HeroCircleShoot()).start();
                    }

                    prop.effect(heroAircraft);
                    prop.vanish();
                }
            }
        }

    }

    /**
     * 后处理：
     * 1. 删除无效的子弹
     * 2. 删除无效的敌机
     * 3. 删除无效的道具
     */
    private void postProcessAction() {
        enemyBullets.removeIf(AbstractFlyingObject::notValid);
        heroBullets.removeIf(AbstractFlyingObject::notValid);
        enemyAircrafts.removeIf(AbstractFlyingObject::notValid);
        props.removeIf(AbstractFlyingObject::notValid);
        // Todo: 删除无效道具
        enemyAircrafts.removeIf(enemy -> {
            if (enemy instanceof BossEnemy && enemy.notValid()) {
                if (bossBgmThread != null) {
                    bossBgmThread.stopMusic();
                    bossBgmThread = null;
                }
                return true;
            }
            return enemy.notValid();
        });

    }
    

    /**
     * 检查游戏是否结束，若结束：关闭线程池
     */
    private void checkResultAction() {
        // 游戏结束检查英雄机是否存活
        if (heroAircraft.getHp() <= 0) {
            timer.cancel(); // 取消定时器并终止所有调度任务
            gameOverFlag = true;
            if (bgmThread != null) bgmThread.stopMusic();
            if (bossBgmThread != null) {
                bossBgmThread.stopMusic();
                bossBgmThread = null;
            }
            playSound("game_over.wav");
            int playDuration = (int) ((System.currentTimeMillis() - this.startTime) / 1000);

            this.playerName = JOptionPane.showInputDialog(
                    null,
                    "游戏结束，你的分数是: " + score + "\n本局用时: " + playDuration + " 秒\n请输入名字：",
                    "输入名字",
                    JOptionPane.INFORMATION_MESSAGE
            );

            if (this.playerName == null || this.playerName.isEmpty()) {
                this.playerName = "匿名玩家";
            }

            if (bgmThread != null) {
            bgmThread.stopMusic(); 
            }
            new MusicThread("src/videos/game_over.wav", false).start();
            ScoreValue record = new ScoreValue(
                                                playerName,
                                                score,
                                                0,                 // rank先随便，DAO会重排
                                                playDuration
                                            );
            dao.update(record);
            List<ScoreValue> list = dao.getAll();
            for(ScoreValue item : list){
                System.out.println(item.getPlayerName()+","+
                item.getrank()+","+
                item.getscore()+","+
                item.gettime());
            }
            
            System.out.println("Game Over!");
            fatherFrame.goToShowScore(this.difficulty);
        }
    };

    // ***********************
    // Paint 各部分
    // ***********************
    /**
     * 重写 paint方法
     * 通过重复调用paint方法，实现游戏动画
     */
    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // 绘制背景,图片滚动
        g.drawImage(ImageManager.BACKGROUND_IMAGE, 0, this.backGroundTop - Main.WINDOW_HEIGHT, null);
        g.drawImage(ImageManager.BACKGROUND_IMAGE, 0, this.backGroundTop, null);
        this.backGroundTop += 1;
        if (this.backGroundTop == Main.WINDOW_HEIGHT) {
            this.backGroundTop = 0;
        }

        // 先绘制子弹，后绘制飞机
        // 这样子弹显示在飞机的下层
        paintImageWithPositionRevised(g, enemyBullets);
        paintImageWithPositionRevised(g, heroBullets);
        paintImageWithPositionRevised(g, enemyAircrafts);
        paintImageWithPositionRevised(g, props);

        // Todo: 绘制道具

        g.drawImage(ImageManager.HERO_IMAGE, heroAircraft.getLocationX() - ImageManager.HERO_IMAGE.getWidth() / 2,
                heroAircraft.getLocationY() - ImageManager.HERO_IMAGE.getHeight() / 2, null);

        // 绘制得分和生命值
        paintScoreAndLife(g);

    }

    private void paintImageWithPositionRevised(Graphics g, List<? extends AbstractFlyingObject> objects) {
        if (objects.isEmpty()) {
            return;
        }

        for (AbstractFlyingObject object : objects) {
            BufferedImage image = object.getImage();
            assert image != null : objects.getClass().getName() + " has no image! ";
            g.drawImage(image, object.getLocationX() - image.getWidth() / 2,
                    object.getLocationY() - image.getHeight() / 2, null);
        }
    }

    private void paintScoreAndLife(Graphics g) {
        int x = 10;
        int y = 25;
        g.setColor(Color.RED);
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.drawString("SCORE: " + this.score, x, y);
        y = y + 20;
        g.drawString("LIFE: " + this.heroAircraft.getHp(), x, y);
    }

}
