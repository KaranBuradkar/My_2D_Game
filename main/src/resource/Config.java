package main.src.resource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import main.src.main.GamePanel;

public class Config {
    
    GamePanel gp;
    String filePath = "main\\res\\config\\config.text";

    public Config(GamePanel gp) {
        this.gp = gp;
    }

    public void saveConfig() {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter(filePath));
            // Music
            bw.write(String.valueOf(gp.music.getVolumeScale()));
            bw.newLine();

            // SE
            bw.write(String.valueOf(gp.se.getVolumeScale()));

            bw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void loadConfig() {

        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));

            // Sound
            String s = br.readLine();
            gp.music.setVolumeScale(Integer.parseInt(s));

            // SE
            s = br.readLine();
            gp.se.setVolumeScale(Integer.parseInt(s));

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
