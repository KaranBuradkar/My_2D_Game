package src.ui;

import src.entity.Inventory;
import src.main.GamePanel;
import src.utilz.GameConstant;

import java.awt.*;

public class UI_CharacterScreen extends AbstractUI {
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
        int frameX = gp.screenWidth * 13 / 20;
        int frameY = gp.screenHeight / 10;
        int frameWidth = GameConstant.TILE_SIZE * 6;
        int frameHeight = GameConstant.TILE_SIZE * 5;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        // SLOT
        final int slotXStart = frameX + GameConstant.TILE_SIZE / 2;
        final int slotYStart = frameY + GameConstant.TILE_SIZE / 2;
        int slotX = slotXStart;
        int slotY = slotYStart;

        g2.setColor(Color.white);
        // DRAW PLAYER'S ITEM
        Inventory playerInventory = gp.player.getInventory();
        for (int i = 0; i < playerInventory.getOccupiedSpace(); i++) {

            g2.drawImage(playerInventory.getItem(i).getImage(), slotX, slotY, GameConstant.TILE_SIZE, GameConstant.TILE_SIZE, null);
            if (playerInventory.getItem(i).getCount() > 0) {
                g2.drawString("" + (playerInventory.getItem(i).getCount() + 1), slotX + GameConstant.TILE_SIZE / 2, slotY + GameConstant.TILE_SIZE);
            }

            slotX += GameConstant.TILE_SIZE;

            if (i == 4 || i == 9 || i == 14) {
                slotX = slotXStart;
                slotY += GameConstant.TILE_SIZE;
            }
        }

        // CURSOR
        int cursorX = slotXStart + (GameConstant.TILE_SIZE * slotCol);
        int cursorY = slotYStart + (GameConstant.TILE_SIZE * slotRow);
        int cursorWidth = GameConstant.TILE_SIZE;
        int cursorHeight = GameConstant.TILE_SIZE;
        // DRAW CURSOR
        g2.setColor(Color.WHITE);
        g2.setStroke(BASIC_STROKE_3);
        g2.drawRoundRect(cursorX, cursorY, cursorWidth, cursorHeight, 10, 10);

        frameX = gp.screenWidth * 13 / 20;
        frameY = gp.screenHeight / 10 + GameConstant.TILE_SIZE * 5;
        frameWidth = GameConstant.TILE_SIZE * 6;
        frameHeight = GameConstant.TILE_SIZE * 2;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        g2.setColor(Color.WHITE);
        int index = slotRow * 5 + slotCol;
        if (playerInventory.getOccupiedSpace() > index) {
            String[] description = playerInventory.getItem(index).description.trim().split("\n");
            for (String text : description) {
                g2.drawString(
                        text,
                        frameX + GameConstant.TILE_SIZE / 3, frameY + GameConstant.TILE_SIZE
                );
                frameY += GameConstant.TILE_SIZE / 2;
            }
        }
    }
}
