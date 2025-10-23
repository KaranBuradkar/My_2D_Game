package src.ui;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

import src.main.GamePanel;
import src.resource.UtilityTool;
import src.storage.SpriteStorage;
import src.utilz.Constants;
import src.utilz.CustomLogging;

public class UI extends AbstractUI {

    // Screens
    protected final UI_LoadingScreen loadingScreen;
    protected final UI_TitleScreen titleScreen;
    protected final UI_PlayScreen playScreen;
    protected final UI_PauseScreen pauseScreen;
    protected final UI_DialogueScreen dialogueScreen;
    protected final UI_CharacterScreen characterScreen;
    protected final UI_OptionScreen optionScreen;

    private final CustomLogging log = CustomLogging.instance(getClass().getName());
    BufferedImage heart_full, heart_half, heart_blank, loading_Bar;
    boolean messageOn = false;

    public UI(GamePanel gp) {
        super(gp);

        // screens
        loadingScreen = new UI_LoadingScreen(gp);
        titleScreen = new UI_TitleScreen(gp);
        playScreen = new UI_PlayScreen(gp);
        pauseScreen = new UI_PauseScreen(gp);
        dialogueScreen = new UI_DialogueScreen(gp);
        characterScreen = new UI_CharacterScreen(gp);
        optionScreen = new UI_OptionScreen(gp);

        // CREATE HUD OBJECT
        heart_half = SpriteStorage.HEART_IMAGES[0];
        heart_blank = SpriteStorage.HEART_IMAGES[1];
        heart_full = SpriteStorage.HEART_IMAGES[2];
        loading_Bar = setUp("/res/ui/loadingScreen/loadBar", 162, gp.tileSize);
    }

    public void addMessage(String text) {

        message.add(text);
        messageCounter.add(0);

    }

    @Override
    public void draw(Graphics2D g2) {
        AbstractUI.g2 = g2;

        switch (gp.getGameState()) {
            // Loading screen
            case Constants.loadingState -> loadingScreen.draw(g2);
            case Constants.titleState -> titleScreen.draw(g2);
            case Constants.playState -> playScreen.draw(g2);
            case Constants.pauseState -> pauseScreen.draw(g2);
            case Constants.dialogueState -> dialogueScreen.draw(g2);
            case Constants.characterState -> characterScreen.draw(g2);
            case Constants.optionState -> optionScreen.draw(g2);
        }
    }

    protected BufferedImage setUp(String imagePath, int width, int height) {
        UtilityTool uTool = UtilityTool.instance();
        BufferedImage image = null;
        try {

            InputStream imageStream = getClass().getResourceAsStream(imagePath+".png");
            if (imageStream == null) {
                log.warn("sprite image not found \"" + imagePath+".png\"");
            }
            else {
                image = ImageIO.read(imageStream);
                image = uTool.scaleImage(image, width, height);
            }
        } catch (IOException e) {
            log.warn(e.getMessage());
        }
        return image;
    }
}
