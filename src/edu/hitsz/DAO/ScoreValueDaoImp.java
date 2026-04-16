package edu.hitsz.DAO;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ScoreValueDaoImp implements ScoreValueDao {

    private String filePath;

    public ScoreValueDaoImp(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void writeToFile(List<ScoreValue> list) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (ScoreValue item : list) {
                bw.write(
                        item.getPlayerName() + "," +
                                item.getscore() + "," +
                                item.getrank() + "," +
                                item.gettime());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    // 把文件转成List<ScoreValue>方便后续展示，文本拆分--转类型--建实例--放进list
    public List<ScoreValue> getAll() {

        List<ScoreValue> list = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            return list;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            // 包装成对象
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                ScoreValue sv = new ScoreValue(
                        parts[0],
                        Integer.parseInt(parts[1]),
                        Integer.parseInt(parts[2]),
                        Integer.parseInt(parts[3]));
                list.add(sv);
            }
        }

        catch (IOException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    // 插入新纪录、排序、协会文件
    public void update(ScoreValue newRecord) {
        List<ScoreValue> list = getAll();
        list.add(newRecord);
        // 降序排列
        list.sort((a, b) -> b.getscore() - a.getscore());

        for (int i = 0; i < list.size(); i++) {
            list.get(i).setRank(i + 1);
        }
        writeToFile(list);
    }

    @Override
    // 删除一条记录，先将文件转成list
    public void delete(int rank) {
        List<ScoreValue> list = getAll();
        list.removeIf(item -> item.getrank() == rank);
        for (int i = 0; i < list.size(); i++) {
            list.get(i).setRank(i + 1);
        }
        writeToFile(list);
    }
}
