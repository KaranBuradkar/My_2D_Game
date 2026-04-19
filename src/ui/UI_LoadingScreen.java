package src.ui;

import src.main.GamePanel;
import src.utilz.GameConstant;

import java.awt.Graphics2D;
import java.awt.Color;

import static src.ui.constants.GameFonts.FONT_ARIAL_Loading;
import static src.ui.constants.GameStroke.BASIC_STROKE_Loading;

public class UI_LoadingScreen extends AbstractUI {

    public UI_LoadingScreen(GamePanel gp) {
        super(gp);
    }

    @Override
    protected void draw(Graphics2D g2) {
        // CLEAR SCREEN
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        int worldY = (GameConstant.TILE_SIZE * 45) / GameConstant.SCALE;
        int width = gp.screenWidth - GameConstant.TILE_SIZE * 6;
        int height = (GameConstant.TILE_SIZE * 4) / GameConstant.SCALE;
        int eachLoadingBlock = width/ gp.getMaxLoadBar();

        int loadBarX = gp.screenWidth / 2 - (gp.getMaxLoadBar() * eachLoadingBlock) / 2;

        g2.setStroke(BASIC_STROKE_Loading);
        g2.setColor(Color.GREEN);
        g2.fillRoundRect(loadBarX, worldY, gp.getLoadCount() * eachLoadingBlock, height, 20, 20);
        g2.setColor(Color.WHITE);
        g2.drawRoundRect(loadBarX, worldY, gp.getMaxLoadBar() * eachLoadingBlock, height, 10, 10);

        g2.setFont(FONT_ARIAL_Loading);
        String text = "Game Loading..";
        loadBarX = getXForCenteredText(text);
        worldY -= GameConstant.TILE_SIZE * 2;
        g2.drawString(text, loadBarX, worldY);

        if(gp.getLoadCount() == gp.getMaxLoadBar()) {
            gp.setTitleState();
        }
    }
}
