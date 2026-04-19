package src.ui;

import src.main.GamePanel;
import src.utilz.GameConstant;

import java.awt.*;

import static src.ui.constants.GameFonts.FONT_ARIAL_Option;

public class UI_OptionScreen extends AbstractUI {

    public UI_OptionScreen(GamePanel gp) {
        super(gp);
    }

    @Override
    protected void draw(Graphics2D g2) {
        g2.setColor(Color.WHITE);
        g2.setFont(FONT_ARIAL_Option);

        int frameX = gp.screenWidth * 7 / 10;
        int frameY = gp.screenHeight / 5;
        int frameWidth = gp.screenWidth * 7 / 25;
        int frameHeight = frameWidth * 23 / 20;

        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        switch (subState) {
            case 0:
                options_top(frameX, frameY, frameWidth, frameHeight);
                break;
            case 1:
                options_control(frameX, frameY, frameWidth, frameHeight);
                break;
            case 2:
                options_endGameConfirmation(frameX, frameY, frameWidth, frameHeight);
                break;
        }
    }

    private void options_top(final int frameX, final int frameY, int frameWidth, int frameHeight) {

        int textX;
        int textY;
        final int boxHeight = (int) g2.getFontMetrics().getStringBounds("F", g2).getHeight();
        final int textAssignHeight = frameHeight * 9 / 50;

        g2.setColor(Color.WHITE);

        // FIRST TITLE
        String text = "Options";
        textX = frameX + getXForCenteredTextWith(frameWidth, text);
        textY = frameY + getYForCenteredTextWith(frameHeight / 5, text);
        g2.drawString(text, textX, textY);

        // MUSIC VOLUME
        textX = frameX + frameWidth / 10;
        textY = frameY + (frameHeight * 9 / 50) + getYForCenteredTextWith(textAssignHeight, text);
        g2.drawString("Music", textX, textY);

        final int yIncrement = getYForCenteredTextWith(textAssignHeight, "I");

        // SE VOLUME
        textY += yIncrement;
        g2.drawString("SE", textX, textY);

        // CONTROL
        textY += yIncrement;
        g2.drawString("Control", textX, textY);
        if (commandNum == 2) {
            if (gp.keyH.enterPressed) {
                subState = 1;
                commandNum = 0;
                gp.keyH.enterPressed = false;
            }
        }

        // END GAME
        textY += yIncrement;
        g2.drawString("End Game", textX, textY);
        if (commandNum == 3) {
            if (gp.keyH.enterPressed) {
                subState = 2;
                commandNum = 0;
                gp.keyH.enterPressed = false;
            }
        }

        // BACK
        textY += yIncrement;
        g2.drawString("Back", textX, textY);
        if (commandNum == 4) {
            if (gp.keyH.enterPressed) {
                gp.setPlayState();
                gp.keyH.enterPressed = false;
            }
        }

        g2.setColor(Color.red);
        textY = frameY + frameHeight / 5 + (frameHeight / 5) / 2 + (yIncrement * commandNum);
        g2.drawString(">", frameX + frameWidth / 20, textY);

        // MUSIC CHECK BOX
        textX = frameX + frameHeight / 2;
        textY = frameY + (frameHeight * 9 / 50) + getYForCenteredTextWith(frameHeight / 5, "chj") - boxHeight;
        int volumeWidth = 24 * gp.music.getVolumeScale();
        g2.setColor(Color.green);
        g2.fillRect(textX, textY, volumeWidth, boxHeight);
        g2.setColor(Color.WHITE);
        g2.drawRect(textX, textY, 120, boxHeight);

        // SE
        volumeWidth = 24 * gp.se.getVolumeScale();
        textY += GameConstant.TILE_SIZE;
        g2.setColor(Color.green);
        g2.fillRect(textX, textY, volumeWidth, boxHeight);
        g2.setColor(Color.WHITE);
        g2.drawRect(textX, textY, 120, boxHeight);

        gp.config.saveConfig();
        gp.keyH.enterPressed = false;
    }

    private void options_control(int frameX, int frameY, int frameWidth, int frameHeight) {

        int textX;
        int textY;

        // TITLE
        String text = "Control";
        textX = getXForCenteredText(text);
        textY = frameY + GameConstant.TILE_SIZE;
        g2.drawString(text, textX, textY);

        textX = frameX + GameConstant.TILE_SIZE;
        textY += GameConstant.TILE_SIZE;
        g2.drawString("Move", textX, textY);
        textY += GameConstant.TILE_SIZE;
        g2.drawString("Confirm/Attack", textX, textY);
        textY += GameConstant.TILE_SIZE;
        g2.drawString("Shoot/Cast", textX, textY);
        textY += GameConstant.TILE_SIZE;
        g2.drawString("Character Screen", textX, textY);
        textY += GameConstant.TILE_SIZE;
        g2.drawString("Pause", textX, textY);
        textY += GameConstant.TILE_SIZE;
        g2.drawString("Options", textX, textY);
        textY += GameConstant.TILE_SIZE * 2;

        textX = frameX + GameConstant.TILE_SIZE * 7;
        textY = frameY + GameConstant.TILE_SIZE * 2;
        g2.drawString("WSAD", textX, textY);
        textY += GameConstant.TILE_SIZE;
        g2.drawString("ENTER", textX, textY);
        textY += GameConstant.TILE_SIZE;
        g2.drawString("F", textX, textY);
        textY += GameConstant.TILE_SIZE;
        g2.drawString("C", textX, textY);
        textY += GameConstant.TILE_SIZE;
        g2.drawString("P", textX, textY);
        textY += GameConstant.TILE_SIZE;
        g2.drawString("O", textX, textY);
        textY += GameConstant.TILE_SIZE;

        // BACK
        textX = frameX + GameConstant.TILE_SIZE;
        textY = frameY + GameConstant.TILE_SIZE * 9;
        g2.drawString("Back", textX, textY);
        if (commandNum == 0) {
            g2.drawString(">", textX - 25, textY);
            if (gp.keyH.enterPressed) {
                subState = 0;
                gp.keyH.enterPressed = false;
            }
        }
    }

    private void options_endGameConfirmation(int frameX, int frameY, int frameWidth, int frameHeight) {

        int textX;
        int textY = frameY + frameHeight/5;

        String text = "Quit the game and";
        g2.drawString("Quit the game and", frameX + getXForCenteredTextWith(frameWidth, text), textY);

        final int textHeight = (int) g2.getFontMetrics().getStringBounds(text, g2).getHeight();
        text = "return to the title screen?";
        textY = frameY + frameHeight/5 + textHeight;
        textX = frameX + getXForCenteredTextWith(frameWidth, text);
        g2.drawString(text, textX, textY);

        // YES
        text = "Yes";
        textX = frameX + getXForCenteredTextWith(frameWidth, text);
        textY += textHeight * 5;
        g2.drawString(text, textX, textY);
        if (commandNum == 1) {
            g2.drawString(">", textX - frameWidth / 10, textY);
            if (gp.keyH.enterPressed) setTitleState();
        }

        // NO
        text = "No";
        textX = frameX + getXForCenteredTextWith(frameWidth, text);
        textY += textHeight * 2;
        g2.drawString(text, textX, textY);
        if (commandNum == 0) {
            g2.drawString(">", textX - frameWidth / 10, textY);
            if (gp.keyH.enterPressed) {
                subState = 0;
                gp.keyH.enterPressed = false;
            }
        }
    }

    private void setTitleState(){
        subState = 0;
        gp.keyH.enterPressed = false;
        gp.setTitleState();
    }
}
