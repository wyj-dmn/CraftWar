package edu.hitsz.view;

import edu.hitsz.DAO.ScoreValueDao;
import edu.hitsz.DAO.ScoreValueDaoImp;
import edu.hitsz.application.Game;
import edu.hitsz.application.Main;

import javax.swing.*;
import java.awt.*;

//cardlayout布局把其所有panel加进去
public class GameFrame extends JFrame {

    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);
    private ShowScore showScore;// 成员变量，供全局调用刷新数据

    public GameFrame() {
        this.setTitle("Aircraft War");
        this.setSize(Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
        this.setResizable(false);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setBounds(((int) screenSize.getWidth() - Main.WINDOW_WIDTH) / 2, 0,
                Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.showScore = new ShowScore();
        DifficultyPanel difficultyPanel = new DifficultyPanel(this);

        mainPanel.add(difficultyPanel.getMainPanel(), "DIFF_MENU");
        mainPanel.add(showScore.getMainPanel(), "SHOW_SCORE");

        // 将 mainPanel 设置为主容器
        this.setContentPane(mainPanel);
        // 默认显示难度选择界面
        cardLayout.show(mainPanel, "DIFF_MENU");

        this.setVisible(true);

    }

    public void changeCard(String name) {

        cardLayout.show(mainPanel, name);
    }

    public void goToShowScore(String difficulty) {
        ScoreValueDao dao = new ScoreValueDaoImp(difficulty + ".txt");
        showScore.updateData(dao);
        cardLayout.show(mainPanel, "SHOW_SCORE");
    }

    public ShowScore getShowScore() {
        return this.showScore;
    }

    public void startGame(String difficulty) {
        Game game = new Game(difficulty, "DefaultPlayer", this);
        mainPanel.add(game, "GAME");

        cardLayout.show(mainPanel, "GAME");

        game.action();
        // 刷新一下布局，确保游戏画面能显示
        // 关键：游戏面板需要获取焦点才能响应键盘/鼠标
        game.requestFocusInWindow();
        mainPanel.validate();

    }

}
