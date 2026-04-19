package src.system;

import java.awt.*;
import java.io.File;
import java.util.logging.Level;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

import src.main.GamePanel;
import src.resource.paths.SpritePath;
import src.utilz.CustomLogging;

public class SoundManager extends GameSystem {

    private final CustomLogging log = CustomLogging.instance(getClass().getName());

    // --- Sound Pool ---
    private final Clip[][] clipPool;
    private final FloatControl[][] fcPool;
    private final int poolSize = 5; // How many instances of each sound to load
    private final int[] poolIndex; // Keeps track of which clip to play next (round-robin)
    // ------------------

    private final String[] soundUrls = new String[30];

    // SOUND INDEX
    public final static int Attack = 0;
    public final static int Fireball = 1;
    public final static int tikTik = 2;
    public final static int coin = 3;
    public final static int swardAttack = 4;
    public final static int slimeDead = 5;
    public final static int melody = 6;
    public final static int blade = 7;
    public final static int knockback = 8;

    private final int MAX_SOUNDS = 30;

    // VOLUME ADJUSTMENT
    private int volumeScale = 3;
    private float volume = 3f;

    public SoundManager() {
        // Initialize the pools
        clipPool = new Clip[MAX_SOUNDS][poolSize];
        fcPool = new FloatControl[MAX_SOUNDS][poolSize];
        poolIndex = new int[MAX_SOUNDS]; // All default to 0

        // Initialize all sound paths
//        soundUrls[Attack] = SpritePath.Sound.prePath + "Attack.wav";
//        soundUrls[Fireball] = SpritePath.Sound.prePath + "fireball.wav";
        soundUrls[tikTik] = SpritePath.Sound.prePath + "tiktik.wav";
        soundUrls[coin] = SpritePath.Sound.prePath + "coinReceived.wav";
        soundUrls[swardAttack] = SpritePath.Sound.prePath + "swardSwing.wav";
        soundUrls[slimeDead] = SpritePath.Sound.prePath + "slimeDead.wav";
        soundUrls[melody] = SpritePath.Sound.prePath + "melody.wav";
        soundUrls[blade] = SpritePath.Sound.prePath + "ninjaBlade.wav";
        soundUrls[knockback] = SpritePath.Sound.prePath + "knockback.wav";

        loadAllSounds();
    }

    private void loadAllSounds() {
        for (int i = 0; i < soundUrls.length; i++) {
            if (soundUrls[i] != null) {
                // Load 'poolSize' number of clips for this sound
                for (int j = 0; j < poolSize; j++) {
                    clipPool[i][j] = loadClip(soundUrls[i]);
                    if (clipPool[i][j] != null) {
                        fcPool[i][j] = (FloatControl) clipPool[i][j].getControl(FloatControl.Type.MASTER_GAIN);
                    }
                }
            }
        }
        checkVolume();
    }

    private Clip loadClip(String path) {
        try {
            File file = new File(path);
            if (!file.exists()) {
                log.log(Level.WARNING, "Sound file not found: " + path);
                return null;
            }
            AudioInputStream ais = AudioSystem.getAudioInputStream(file);
            Clip clip = AudioSystem.getClip();
            clip.open(ais); // This is the slow part, now done only at startup
            return clip;
        } catch (Exception e) {
            log.warn("Error loading sound: " + path);
            return null;
        }
    }

    /**
     * Plays a sound effect from the beginning.
     * Will automatically find an available Clip from the pool.
     *
     * @param i The index of the sound to play (e.g., Attack, coin).
     */
    public void play(int i) {
        // Get the next clip in the pool for this sound
        Clip clip = clipPool[i][poolIndex[i]];

        if (clip != null) {
            clip.setFramePosition(0); // Rewind to the beginning
            clip.start(); // Play
        }

        // Move to the next clip in the pool for the *next* time
        poolIndex[i]++;
        if (poolIndex[i] >= poolSize) {
            poolIndex[i] = 0; // Wrap around
        }
    }

    /**
     * Loops a sound. Note: This will only loop ONE instance of the sound.
     *
     * @param i The index of the sound to loop (e.g., melody).
     */
    public void loop(int i) {
        // We'll just use the first clip in the pool for looping
        Clip clip = clipPool[i][0];
        if (clip != null) {
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }
    }

    /**
     * Stops a sound. Note: This will stop ALL instances of the sound.
     * (Or just the looping one, depending on your needs).
     *
     * @param i The index of the sound to stop.
     */
    public void stop(int i) {
        // This will stop all clips in the pool for this sound
        for (int j = 0; j < poolSize; j++) {
            if (clipPool[i][j] != null && clipPool[i][j].isRunning()) {
                clipPool[i][j].stop();
            }
        }
    }

    public void setVolumeScale(int volumeScale) {
        if (0 <= volumeScale && volumeScale <= 5) {
            this.volumeScale = volumeScale;
            checkVolume();
        }
    }

    public int getVolumeScale() {
        return volumeScale;
    }

    public void checkVolume() {
        switch (volumeScale) {
            case 0:
                volume = -80f;
                break;
            case 1:
                volume = -20f;
                break;
            case 2:
                volume = -12f;
                break;
            case 3:
                volume = -5f;
                break;
            case 4:
                volume = 1f;
                break;
            default:
                volume = 6f;
                break;
        }

        // Apply this volume to EVERY clip in EVERY pool
        for (FloatControl[] floatControls : fcPool) {
            for (FloatControl floatControl : floatControls) {
                if (floatControl != null) {
                    try {
                        floatControl.setValue(volume);
                    } catch (Exception e) {
                        log.warn(e.getMessage());
                    }
                }
            }
        }
    }

    @Override
    protected void initialize(GamePanel gp) {}

    @Override
    protected void update() {}

    @Override
    protected void render(Graphics2D g2) {}
}