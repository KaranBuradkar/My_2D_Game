package src.ui;

import src.main.GamePanel;
import src.utilz.Constants;

import java.awt.*;

public class UI_OptionScreen extends AbstractUI{
    public UI_OptionScreen(GamePanel gp) {
        super(gp);
    }

    @Override
    protected void draw(Graphics2D g2) {
        g2.setColor(Color.WHITE);
        g2.setFont(g2.getFont().deriveFont(32F));

        // SUB WINDOW
        int frameX = gp.screenWidth/2 - (gp.tileSize*10)/2;
        int frameY = gp.tileSize * 2;
        int frameWidth = gp.tileSize*10;
        int frameHeight = gp.tileSize * 12;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        switch (subState) {
            case 0: options_top(frameX, frameY); break;
            case 1: options_control(frameX, frameY); break;
            case 2: options_endGameConfirmation(frameX, frameY);break;
        }
    }

    private void options_top(int frameX, int frameY) {
        int textX;
        int textY;

        // FIRST TITLE
        String text = "Options";
        textX = getXForCenteredText(text);
        textY = frameY + gp.tileSize*2;
        g2.drawString(text, textX, textY);

        // MUSIC VOLUME
        textX = frameX + gp.tileSize;
        textY += gp.tileSize*2;
        g2.drawString("Music", textX, textY);
        if(commandNum == 0) {
            g2.drawString(">", textX-gp.tileSize/2, textY);
        }

        // SE VOLUME
        textY += gp.tileSize;
        g2.drawString("SE", textX, textY);
        if(commandNum == 1) {
            g2.drawString(">", textX-gp.tileSize/2, textY);
        }

        // CONTROL
        textY += gp.tileSize;
        g2.drawString("Control", textX, textY);
        if(commandNum == 2) {
            g2.drawString(">", textX-gp.tileSize/2, textY);
            if(gp.keyH.enterPressed) {
                subState = 1;
                commandNum = 0;
                gp.keyH.enterPressed = false;
            }
        }

        // END GAME
        textY += gp.tileSize;
        g2.drawString("End Game", textX, textY);
        if(commandNum == 3) {
            g2.drawString(">", textX-gp.tileSize/2, textY);
            if(gp.keyH.enterPressed) {
                subState = 2;
                commandNum = 0;
                gp.keyH.enterPressed = false;
            }
        }

        // BACK
        textY += gp.tileSize*3;
        g2.drawString("Back", textX, textY);
        if(commandNum == 4) {
            g2.drawString(">", textX-gp.tileSize/2, textY);
            if(gp.keyH.enterPressed) {
                gp.setPlayState();
                gp.keyH.enterPressed = false;
            }
        }

        // MUSIC CHECK BOX
        textX = frameX + gp.tileSize*6;
        textY = frameY + gp.tileSize*3;
        g2.drawRect(textX, textY, 120, 24);
        int volumeWidth = 24 * gp.music.getVolumeScale();
        g2.fillRect(textX, textY, volumeWidth, 24);

        // SE
        volumeWidth = 24 * gp.se.getVolumeScale();
        textY += gp.tileSize;
        g2.drawRect(textX, textY, 120, 24);
        g2.fillRect(textX, textY, volumeWidth, 24);

        gp.config.saveConfig();
        gp.keyH.enterPressed = false;
    }


    private void options_control(int frameX, int frameY) {

        int textX;
        int textY;

        // TITLE
        String text = "Control";
        textX = getXForCenteredText(text);
        textY = frameY + gp.tileSize;
        g2.drawString(text, textX, textY);

        textX = frameX + gp.tileSize;
        textY += gp.tileSize;
        g2.drawString("Move", textX, textY); textY += gp.tileSize;
        g2.drawString("Confirm/Attack", textX, textY); textY += gp.tileSize;
        g2.drawString("Shoot/Cast", textX, textY); textY += gp.tileSize;
        g2.drawString("Character Screen", textX, textY); textY += gp.tileSize;
        g2.drawString("Pause", textX, textY); textY += gp.tileSize;
        g2.drawString("Options", textX, textY); textY += gp.tileSize*2;

        textX = frameX + gp.tileSize*7;
        textY = frameY + gp.tileSize*2;
        g2.drawString("WSAD", textX, textY); textY += gp.tileSize;
        g2.drawString("ENTER", textX, textY); textY += gp.tileSize;
        g2.drawString("F", textX, textY); textY += gp.tileSize;
        g2.drawString("C", textX, textY); textY += gp.tileSize;
        g2.drawString("P", textX, textY); textY += gp.tileSize;
        g2.drawString("O", textX, textY); textY += gp.tileSize;

        // BACK
        textX = frameX + gp.tileSize;
        textY = frameY + gp.tileSize*9;
        g2.drawString("Back", textX, textY);
        if(commandNum == 0) {
            g2.drawString(">", textX-25, textY);
            if(gp.keyH.enterPressed) {
                subState = 0;
                gp.keyH.enterPressed = false;
            }
        }
    }

    private void options_endGameConfirmation(int frameX, int frameY) {

        int textX = frameX + gp.tileSize;
        int textY = frameY + gp.tileSize*3;

        currentDialogue = "Quit the game and \nreturn to the title screen?";
        for(String line : currentDialogue.split("\n")) {
            g2.drawString(line, textX, textY);
            textY += gp.tileSize;
        }

        // YES
        String text = "Yes";
        textX = getXForCenteredText(text);
        textY += gp.tileSize*3;
        g2.drawString(text, textX, textY);
        if(commandNum == 1) {
            g2.drawString(">", textX-25, textY);
            if(gp.keyH.enterPressed) {
                subState = 0;
                gp.keyH.enterPressed = false;
                gp.setTitleState();
            }
        }

        // NO
        text = "No";
        textX = getXForCenteredText(text);
        textY += gp.tileSize;
        g2.drawString(text, textX, textY);
        if(commandNum == 0) {
            g2.drawString(">", textX-25, textY);
            if(gp.keyH.enterPressed) {
                subState = 0;
                gp.keyH.enterPressed = false;
            }
        }
    }
}
