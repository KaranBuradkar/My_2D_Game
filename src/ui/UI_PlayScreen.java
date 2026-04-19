package src.ui;

import src.main.GamePanel;
import src.utilz.GameConstant;

import java.awt.*;

import static src.ui.constants.GameFonts.ARIAL_30;

public class UI_PlayScreen extends AbstractUI {

    public UI_PlayScreen(GamePanel gp) {
        super(gp);
    }

    @Override
    protected void draw(Graphics2D g2) {
        this.drawPlayerLife();
        this.debugContent();
        this.drawMessage();
        this.drawGameTime();
    }

    private void drawMessage() {

        int messageX = GameConstant.TILE_SIZE;
        int messageY = GameConstant.TILE_SIZE * 4;
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 32F));

        for (int i = 0; i < message.size(); i++) {

            if (message.get(i) != null) {

                g2.setColor(Color.BLACK);
                g2.drawString(message.get(i), messageX + 2, messageY + 2);

                g2.setColor(Color.WHITE);
                g2.drawString(message.get(i), messageX, messageY);

                int counter = messageCounter.get(i) + 1;
                messageCounter.set(i, counter);

                messageY += 50;

                if (messageCounter.get(i) > 100) {
                    message.remove(i);
                    messageCounter.remove(i);
                }
            }
        }
    }

    private void debugContent() {
        if (showDebugText) {

            g2.setFont(ARIAL_30);
            g2.setColor(Color.LIGHT_GRAY);
            int x = gp.screenWidth / 20;
            int y = gp.screenHeight / 2;
            int width = gp.screenWidth / 5;
            int height = gp.screenHeight * 7 / 20;
            int lineHeight = GameConstant.TILE_SIZE;

            drawSubWindow(x, y, width, height);

            x += GameConstant.TILE_SIZE/2;
            y += (int) g2.getFontMetrics().getStringBounds("G", g2).getHeight() + GameConstant.TILE_SIZE/4;
            int temp = y;

            for (int i = 0; i < 2; i++) {

                g2.drawString("WorldX " + gp.player.getWorldX(), x, y);
                y += lineHeight;
                g2.drawString("WorldY " + gp.player.getWorldY(), x, y);
                y += lineHeight;
                g2.drawString("Col " + gp.player.getCol(), x, y);
                y += lineHeight;
                g2.drawString("Row " + gp.player.getRow(), x, y);

                g2.setColor(Color.WHITE);
                y = temp - 1;
            }
        }
    }
}
