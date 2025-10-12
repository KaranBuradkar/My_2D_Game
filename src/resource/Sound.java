package src.resource;

import java.io.File;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

import src.utilz.ResPath;

public class Sound {

    private final Logger log = Logger.getLogger(getClass().getName());

    public Clip clip;
    public FloatControl fc;
    public String[] url = new String[30];

    // SOUND INDEX
    public final int Attack = 0;
    public final int tiktik = 2;
    public final int coin = 3;
    public final int swardAttack = 4;
    public final int slimeDead = 5;
    public final int melody = 6;
    public final int blade = 7;
    public final int knockback = 8;

    // VOLUME ADJUSTMENT
    private int volumeScale = 3;
    private float volume = 0.1f;

    public Sound() {
        url[0] = ResPath.Sound.prePath+"Attack.wav";
        url[1] = ResPath.Sound.prePath+"fireball.wav";
        url[2] = ResPath.Sound.prePath+"tiktik.wav";
        url[3] = ResPath.Sound.prePath+"coinReceived.wav";
        url[4] = ResPath.Sound.prePath+"swardSwing.wav";
        url[5] = ResPath.Sound.prePath+"slimeDead.wav";
        url[6] = ResPath.Sound.prePath+"melody.wav";
        url[7] = ResPath.Sound.prePath+"ninjaBlade.wav";
        url[knockback] = ResPath.Sound.prePath+"knockback.wav";
    }
    
    public void setFile(int i) {

        File file = new File(url[i]);
        try {
            
            AudioInputStream ais = AudioSystem.getAudioInputStream(file);
            clip = AudioSystem.getClip();
            clip.open(ais);
            fc = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            this.checkVolume();

        } catch (Exception e) {
            log.log(Level.WARNING, e.getMessage());
        }
    }

    public void play() {
        if(clip != null) clip.start();
    }

    public void loop() {
        if(clip != null) clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stop() {
        if(clip != null) clip.stop();
    }

    public void setVolumeScale(int volumeScale) {
        if(0 <= volumeScale && volumeScale <= 5) this.volumeScale = volumeScale;
    }
    public int getVolumeScale() {
        return volumeScale;
    }
    public void checkVolume() {
        try {
            switch (volumeScale) {
                case 0: volume = -80f; break;
                case 1: volume = -20f; break;
                case 2: volume = -12f; break;
                case 3: volume = -5f; break;
                case 4: volume = 1f; break;
                default: volume = 6f; break;
            }
            fc.setValue(volume);
        } catch (Exception e) {
            log.log(Level.WARNING, e.getMessage()+" volume "+volume+" scale "+volumeScale);
        }
    }
}
