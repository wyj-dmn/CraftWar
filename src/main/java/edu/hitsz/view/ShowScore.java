package edu.hitsz.view;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import edu.hitsz.DAO.*;
import java.text.SimpleDateFormat;
import java.util.Date;


public class ShowScore {
    private JTable scoreTable;
    private JPanel showScorePanel;
    private JScrollPane tableScrollPanel;
    private JPanel topPanel;
    private JPanel bottomPanel;
    private JButton delete;
    private JButton exit;
    private JLabel label;
    private DefaultTableModel model;
    private ScoreValueDao dao;
    //创建容器
   //不要手动newJPanel否则会一打开就创建空的界面

    public ShowScore() {
        //只定义不操作组件
        String[] columnNames = new String[]{"玩家","分数","排行","时长"};
        model = new DefaultTableModel(null, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
       
    }

    public void updateData(ScoreValueDao dao) {
        this.dao=dao;
        java.util.List<ScoreValue> dataList = dao.getAll();

        model.setRowCount(0);//清空旧数据
        for (ScoreValue sv : dataList) {
            model.addRow(new Object[]{sv.getPlayerName(), sv.getscore(), sv.getrank(), sv.gettime()});
        }//甜心的
        if (scoreTable != null) {
            scoreTable.setModel(model);
        }
        setupActions();
    }

    private void setupActions() {
        // 防止重复添加监听器
        if (delete.getActionListeners().length > 0) return;

        delete.addActionListener(e -> {
            int row = scoreTable.getSelectedRow();
            if (row != -1) {
                int rankToDelete = (int) scoreTable.getValueAt(row, 2);
                int result = JOptionPane.showConfirmDialog(showScorePanel, "是否确定删除排名第 " + rankToDelete + " 的记录？");
                if (result == JOptionPane.YES_OPTION) {
                    // 1. 同步删除文件
                    dao.delete(rankToDelete); 

                    // 2. 重新加载数据刷新界面
                    updateData(dao); 
                }
            } else {
                JOptionPane.showMessageDialog(showScorePanel, "请先选择要删除的行");
            }
        });

        exit.addActionListener(e -> {
            System.exit(0);
        });
            }
        
    
    public JPanel getMainPanel() {
        if (showScorePanel == null) {
            showScorePanel = new JPanel(new BorderLayout());

            // 1. 顶部：标题
            label = new JLabel("排行榜", JLabel.CENTER);
            label.setFont(new Font("黑体", Font.BOLD, 24));
            showScorePanel.add(label, BorderLayout.NORTH);

            // 2. 中间：表格
            scoreTable = new JTable(model);
            tableScrollPanel = new JScrollPane(scoreTable);
            showScorePanel.add(tableScrollPanel, BorderLayout.CENTER);

            // 3. 底部：按钮区
            bottomPanel = new JPanel();
            delete = new JButton("删除选中记录");
            exit = new JButton("退出游戏");
            bottomPanel.add(delete);
            bottomPanel.add(exit);
            showScorePanel.add(bottomPanel, BorderLayout.SOUTH);

            // 初始化监听器
            setupActions();
        }
        return showScorePanel;}
}
