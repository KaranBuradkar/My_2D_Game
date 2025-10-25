package src.resource;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import src.main.GamePanel;
import src.resource.paths.GameFilePath;

public class Config {

    private final Logger log = Logger.getLogger(this.getClass().getName());
    
    private final GamePanel gp;
    private final String filePath = GameFilePath.configFile;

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
            log.setLevel(Level.INFO);
            log.log(Level.WARNING, e.getMessage());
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
            log.log(Level.WARNING, e.getMessage());
            e.printStackTrace();
        }
    }
}
