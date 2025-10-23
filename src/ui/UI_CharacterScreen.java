package src.ui;

import src.main.GamePanel;

import java.awt.*;

public class UI_CharacterScreen extends AbstractUI{
    public UI_CharacterScreen(GamePanel gp) {
        super(gp);
    }

    @Override
    protected void draw(Graphics2D g2) {
        drawCharacterScreen();
        drawInventory();
    }

    public void drawInventory() {
        // INVENTORY FRAME
        int frameX = gp.tileSize * 20;
        int frameY = gp.tileSize;
        int frameWidth = gp.tileSize*6;
        int frameHeight = gp.tileSize * 5;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        // SLOT
        final int slotXStart = frameX + 20;
        final int slotYStart = frameY + 20;
        int slotX  = slotXStart;
        int slotY = slotYStart;

        g2.setColor(Color.white);
        // DRAW PLAYER'S ITEM
        for(int i = 0; i < gp.player.getInventory().getOccupiedSpace(); i++) {

            g2.drawImage(gp.player.getInventory().getItem(i).getImage(), slotX, slotY, gp.tileSize, gp.tileSize, null);
            if(gp.player.getInventory().getItem(i).getCount() > 0) g2.drawString(""+(gp.player.getInventory().getItem(i).getCount()+1), slotX+gp.tileSize/2, slotY+gp.tileSize);

            slotX += gp.tileSize;

            if(i == 4 || i==9 || i == 14) {
                slotX = slotXStart;
                slotY += gp.tileSize;
            }
        }

        // CURSOR
        int cursorX = slotXStart + (gp.tileSize * slotCol);
        int cursorY = slotYStart + (gp.tileSize * slotRow);
        int cursorWidth = gp.tileSize;
        int cursorHeight = gp.tileSize;
        // DRAW CURSOR
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(3));
        g2.drawRoundRect(cursorX, cursorY, cursorWidth, cursorHeight, 10, 10);

        frameX = gp.tileSize * 20;
        frameY = gp.tileSize*6;
        frameWidth = gp.tileSize*6;
        frameHeight = gp.tileSize * 2;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        g2.setColor(Color.WHITE);
        int index = slotRow * 5 + slotCol;
        if(gp.player.getInventory().getOccupiedSpace() > index) g2.drawString(gp.player.getInventory().getItem(index).description, frameX+gp.tileSize/4, frameY+gp.tileSize);
    }
}
