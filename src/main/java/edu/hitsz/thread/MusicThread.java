package edu.hitsz.thread;


import javax.sound.sampled.*;
import java.io.*;
public class MusicThread extends Thread{
    private String filename;// 音乐文件路径
    private boolean isLoop; // 是否循环播放
    private volatile boolean stop = false; // 用于外部停止 BGM
    public MusicThread(String filename, boolean isLoop) {
        this.filename = filename;
        this.isLoop = isLoop;
    }
    public void stopMusic() {
        this.stop = true;
    }
    @Override
    public void run() {
        do {
            play(filename);
            // 如果不是循环播放，放完一遍就跳出
        } while (isLoop && !stop); 
    }

    private void play(String fileName) {
        try {
            // 获取音频输入流
            AudioInputStream ais = AudioSystem.getAudioInputStream(new File(fileName));
            AudioFormat format = ais.getFormat();
            DataLine.Info info = new DataLine.Info(SourceDataLine.class, format);
            SourceDataLine line = (SourceDataLine) AudioSystem.getLine(info);

            line.open(format);
            line.start();

            int nBytesRead = 0;
            byte[] abData = new byte[524288]; // 缓冲区

            // 循环读取数据并写入声卡
            while (nBytesRead != -1 && !stop) {
                nBytesRead = ais.read(abData, 0, abData.length);
                if (nBytesRead >= 0) {
                    line.write(abData, 0, nBytesRead);
                }
            }
            
            // 清理资源
            line.drain();
            line.close();
            ais.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
