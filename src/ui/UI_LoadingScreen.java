package src.ui;

import src.main.GamePanel;
import src.utilz.Constants;

import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.BasicStroke;
import java.awt.Font;

public class UI_LoadingScreen extends AbstractUI {

    private static final Font FONT_ARIAL_70 = new Font("arial", Font.BOLD, 70);
    private static final BasicStroke BASIC_STROKE_5f = new BasicStroke(5.0f);

    public UI_LoadingScreen(GamePanel gp) {
        super(gp);
    }

    @Override
    protected void draw(Graphics2D g2) {
        // CLEAR SCREEN
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        int worldX = gp.tileSize * 2;
        int worldY = gp.tileSize * 15;
        int width = gp.screenWidth - gp.tileSize*6;
        int height = gp.tileSize;
        int eachLoadingBlock = width/ gp.getMaxLoadBar();

        g2.setStroke(BASIC_STROKE_5f);
        g2.setColor(Color.GREEN);
        g2.fillRoundRect(worldX, worldY, gp.getLoadCount() * eachLoadingBlock, height, 20, 20);
        g2.setColor(Color.WHITE);
        g2.drawRoundRect(worldX, worldY, gp.getMaxLoadBar() * eachLoadingBlock, height, 10, 10);

        g2.setFont(FONT_ARIAL_70);
        String text = "Game Loading..";
        worldX = getXForCenteredText(text);
        worldY -= gp.tileSize * 2;
        g2.drawString(text, worldX, worldY);

        if(gp.getLoadCount() == gp.getMaxLoadBar()) {
            gp.setTitleState();
        }
    }
}
