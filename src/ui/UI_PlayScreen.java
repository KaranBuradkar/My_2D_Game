package src.ui;

import src.main.GamePanel;

import java.awt.*;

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

        int messageX = gp.tileSize;
        int messageY = gp.tileSize*4;
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 32F));

        for(int i=0; i < message.size(); i++) {

            if(message.get(i) != null) {

                g2.setColor(Color.BLACK);
                g2.drawString(message.get(i), messageX+2, messageY+2);

                g2.setColor(Color.WHITE);
                g2.drawString(message.get(i), messageX, messageY);

                int counter = messageCounter.get(i) + 1;
                messageCounter.set(i, counter);

                messageY += 50;

                if(messageCounter.get(i) > 100) {
                    message.remove(i);
                    messageCounter.remove(i);
                }
            }
        }
    }

    private void debugContent() {
        if(showDebugText) {

            g2.setFont(arial_30);
            g2.setColor(Color.LIGHT_GRAY);
            int x = gp.tileSize;
            int y = gp.tileSize*10;
            int lineHeight = gp.tileSize;

            drawSubWindow(x - gp.tileSize/2, y - gp.tileSize, gp.tileSize*5, gp.tileSize*5);

            int temp = y;
            for(int i=0; i < 2; i++) {
                g2.drawString("WorldX "+ gp.player.getWorldX(), x, y); y += lineHeight;
                g2.drawString("WorldY "+ gp.player.getWorldY(), x, y); y += lineHeight;
                g2.drawString("Col "+(gp.player.getWorldX() +gp.player.solidArea.x)/gp.tileSize, x, y); y += lineHeight;
                g2.drawString("Row "+(gp.player.getWorldY() +gp.player.solidArea.y)/gp.tileSize, x, y); y += lineHeight;
                g2.setColor(Color.WHITE);
                y = temp - 1;
            }
        }
    }
}
