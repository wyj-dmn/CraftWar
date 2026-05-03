package edu.hitsz.view;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DifficultyPanel {
    private JButton EASYButton;
    private JButton MEDIUMButton;
    private JButton HARDButton;
    private JPanel DifficultyPanel;
    private GameFrame fatherFrame;

    public DifficultyPanel(GameFrame fatherFrame) {
        this.fatherFrame = fatherFrame;
        if (this.DifficultyPanel == null) {
            this.DifficultyPanel = new JPanel(new GridLayout(3, 1, 0, 20)); // 3行1列，间距20
            this.DifficultyPanel.setBackground(new Color(35, 217, 200));
            // 实例化按钮
            this.EASYButton = new JButton("EASY");
            this.MEDIUMButton = new JButton("MEDIUM");
            this.HARDButton = new JButton("HARD");

            // 将按钮加入面板
            this.DifficultyPanel.add(EASYButton);
            this.DifficultyPanel.add(MEDIUMButton);
            this.DifficultyPanel.add(HARDButton);
        }
        EASYButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                //按了按键分别切换到不同地图
                fatherFrame.startGame("easy");
            }
        });
        MEDIUMButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fatherFrame.startGame("medium");
            }
        });
        HARDButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fatherFrame.startGame("hard");
            }
        });

    }


    public JPanel getMainPanel() {
        return DifficultyPanel;
    }
}
