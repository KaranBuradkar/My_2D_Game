package src.ui;

import src.main.GamePanel;
import src.storage.SpriteStorage;
import src.ui.constants.GameFonts;
import src.utilz.GameConstant;

import java.awt.*;
import java.awt.image.BufferedImage;

public class UI_TitleScreen extends AbstractUI {

    private final BufferedImage playerImage;

    public UI_TitleScreen(GamePanel gp) {
        super(gp);

        assert SpriteStorage.IDEAL_PLAYER != null;
        playerImage = SpriteStorage.IDEAL_PLAYER[0];
    }

    @Override
    protected void draw(Graphics2D g2) {
        // Background screen
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        int x;
        int y = (GameConstant.TILE_SIZE * 3) / GameConstant.TILE_SIZE;
        String text;

        this.drawGameTitle(g2);

        // MAIN CHARACTER
        x = (gp.screenWidth - (GameConstant.SCALE * GameConstant.TILE_SIZE))/2;
        y += GameConstant.TILE_SIZE * GameConstant.SCALE;
        g2.drawImage(playerImage, x, y, GameConstant.TILE_SIZE * GameConstant.SCALE, GameConstant.TILE_SIZE * GameConstant.SCALE, null);

        // MENU
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 48F));

        text = "NEW GAME";
        x = getXForCenteredText(text);
        y += GameConstant.TILE_SIZE * GameConstant.SCALE + GameConstant.TILE_SIZE;
        g2.drawString(text, x, y);
        if(commandNum == 0) {
            g2.drawString(">", x - GameConstant.TILE_SIZE, y);
        }

        text = "LOAD GAME";
        x = getXForCenteredText(text);
        y += GameConstant.TILE_SIZE + GameConstant.TILE_SIZE/2;
        g2.drawString(text, x, y);
        if(commandNum == 1) {
            g2.drawString(">", x - GameConstant.TILE_SIZE, y);
        }

        text = "QUIT";
        x = getXForCenteredText(text);
        y += GameConstant.TILE_SIZE + GameConstant.TILE_SIZE/2;
        g2.drawString(text, x, y);
        if(commandNum == 2) {
            g2.drawString(">", x - GameConstant.TILE_SIZE, y);
        }
    }

    private void drawGameTitle(Graphics2D g2) {
        // Game Title
        g2.setFont(GameFonts.arial_bold_title);
        String text = "Adventure Boy";
        int x = getXForCenteredText(text);
        int y = GameConstant.TILE_SIZE * 3;

        // Game Title Shadow
        g2.setColor(Color.gray);
        g2.drawString(text, x+5, y+5);

        // MAIN TEXT
        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);
    }
}
