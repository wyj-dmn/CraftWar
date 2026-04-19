package edu.hitsz.DAO;

import java.util.List;

public interface ScoreValueDao {
    List<ScoreValue> getAll();// 从文读所有记录展示排行

    void update(ScoreValue newRecord);// 读 → 加 → 排序 → 更新rank → 写回

    void delete(int rank);
    
    void writeToFile(List<ScoreValue> list);
}
/**
 * 游戏结束 → 插入一条记录 → 排序 → 存文件 → 再读取显示
 */