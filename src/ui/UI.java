package src.ui;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import javax.imageio.ImageIO;

import src.entity.Entity;
import src.main.GamePanel;
import src.object.OBJ_Heart;
import src.resource.UtilityTool;
import src.utilz.Constants;

public class UI {

    private boolean showDebugText = false;
    private final GamePanel gp;
    private Graphics2D g2;
    BufferedImage heart_full, heart_half, heart_blank, loading_Bar;
    boolean messageOn = false;
    public int commandNum = 0;
    public int slotCol = 0;
    public int slotRow = 0;
    public int subState = 0;

    ArrayList<String> message = new ArrayList<>();
    ArrayList<Integer> messageCounter = new ArrayList<>();

    Font arial_50 = new Font("arial", Font.BOLD, 50);
    Font calibri_30 = new Font("arial",Font.BOLD, 30);
    public String currentDialogue = "";

    public UI(GamePanel gp) {
        if(gp.isDebugOn()) System.out.println("Start Load : UI class");
        this.gp = gp;

        // CREATE HUD OBJECT
        Entity heart = new OBJ_Heart(gp);
        heart_full = heart.image0;
        heart_half = heart.image1;
        heart_blank = heart.image2;
        loading_Bar = setUp("/res/ui/loadingScreen/loadBar", 162, gp.tileSize);
        if(gp.isDebugOn()) System.out.println("End Load : UI class");
    }

    public void addMessage(String text) {

        message.add(text);
        messageCounter.add(0);

    }

    public void drawMessage() {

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
    public void draw(Graphics2D g2) {

        this.g2 = g2;

        g2.setColor(Color.WHITE);
        g2.setFont(arial_50);

        // Loading screen
        if(gp.gameState == Constants.loadingState) {
            drawLoadingScreen(g2);
        }

        // TITLE STATE
        if(gp.gameState == Constants.titleState) {
            drawTitleStateScreen();
        }
        
        // THIS IS PLAY STATE
        if(gp.gameState == Constants.playState) {
            drawPlayerLife();
            drawMessage();
            debugContent();
        } 
        // THIS IS PAUSE STATE
        if(gp.gameState == Constants.pauseState) {
            drawPlayerLife();
            drawPauseSreen();
        }
        // THIS IS DIALOGUE STATE
        if(gp.gameState == Constants.dialogueState) {
            drawPlayerLife();
            drawDialogueScreen();
        }
        if(gp.gameState == Constants.characterState) {
            drawCharacterScreen();
            drawInventory();
        }
        if(gp.gameState == Constants.optionState) {
            drawOptionScreen();
        }
    }

    int loadingCounter = 0;
    public void drawLoadingScreen(Graphics2D g2) {

        // CLEAR SCREEN
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        int worldX = gp.tileSize * 2;
        int worldY = gp.tileSize * 15;
        int width = gp.screenWidth - gp.tileSize*6;
        int height = gp.tileSize;
        int eachLoadingBlock = width/ gp.getMaxLoadBar();

        g2.setStroke(new BasicStroke(5.0f));
        g2.setColor(Color.GREEN);
        g2.fillRoundRect(worldX, worldY, gp.getLoadCount() * eachLoadingBlock, height, 20, 20);
        g2.setColor(Color.WHITE);
        g2.drawRoundRect(worldX, worldY, gp.getMaxLoadBar() * eachLoadingBlock, height, 10, 10);
        
        g2.setFont(new Font("arial", Font.BOLD, 70));
        String text = "Game Loading..";
        worldX = getXforCenteredText(text);
        worldY -= gp.tileSize*2;
        g2.drawString(text, worldX, worldY);

        if(gp.getLoadCount() == gp.getMaxLoadBar()) {
            gp.gameState = Constants.titleState;
        }
    }

    public void drawOptionScreen() {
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

    public void options_top(int frameX, int frameY) {
        int textX;
        int textY;

        // FIRST TITLE
        String text = "Options";
        textX = getXforCenteredText(text);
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
                gp.gameState = Constants.playState;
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

    public void options_endGameConfirmation(int frameX, int frameY) {

        int textX = frameX + gp.tileSize;
        int textY = frameY + gp.tileSize*3;

        currentDialogue = "Quit the game and \nreturn to the title screen?";
        for(String line : currentDialogue.split("\n")) {
            g2.drawString(line, textX, textY);
            textY += gp.tileSize;
        }

        // YES
        String text = "Yes";
        textX = getXforCenteredText(text);
        textY += gp.tileSize*3;
        g2.drawString(text, textX, textY);
        if(commandNum == 1) {
            g2.drawString(">", textX-25, textY);
            if(gp.keyH.enterPressed) {
                subState = 0;
                gp.keyH.enterPressed = false;
                gp.gameState = Constants.titleState;
            }
        }

        // NO
        text = "No";
        textX = getXforCenteredText(text);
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

    public void options_control(int frameX, int frameY) {

        int textX;
        int textY;

        // TITLE
        String text = "Control";
        textX = getXforCenteredText(text);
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

    public void drawInventory() {
        // INVENTORY FRAME
        int frameX = gp.tileSize * 20;
        int frameY = gp.tileSize;
        int frameWidth = gp.tileSize*6;
        int frameHeight = gp.tileSize * 5;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        // SLOT
        final int slotXstart = frameX + 20;
        final int slotYstart = frameY + 20;
        int slotX  = slotXstart;
        int slotY = slotYstart;

        g2.setColor(Color.white);
        // DRAW PLAYER'S ITEM
        for(int i = 0; i < gp.player.getInventory().getOccupiedSpace(); i++) {
            
            g2.drawImage(gp.player.getInventory().getItem(i).down1, slotX, slotY, gp.tileSize, gp.tileSize, null);
            if(gp.player.getInventory().getItem(i).getCount() > 0) g2.drawString(""+(gp.player.getInventory().getItem(i).getCount()+1), slotX+gp.tileSize/2, slotY+gp.tileSize);

            slotX += gp.tileSize;

            if(i == 4 || i==9 || i == 14) {
                slotX = slotXstart;
                slotY += gp.tileSize;
            }
        }

        // CURSOR
        int cursorX = slotXstart + (gp.tileSize * slotCol);
        int cursorY = slotYstart + (gp.tileSize * slotRow);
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

    public void debugContent() {
        if(showDebugText) {

            g2.setFont(calibri_30);
            g2.setColor(Color.LIGHT_GRAY);
            int x = gp.tileSize;
            int y = gp.tileSize*10;
            int lineHeight = gp.tileSize;

            drawSubWindow(x - gp.tileSize/2, y - gp.tileSize, gp.tileSize*5, gp.tileSize*5);

            int temp = y;
            for(int i=0; i < 2; i++) {
                g2.drawString("WorldX "+gp.player.worldX, x, y); y += lineHeight;
                g2.drawString("WorldY "+gp.player.worldY, x, y); y += lineHeight;
                g2.drawString("Col "+(gp.player.worldX+gp.player.solidArea.x)/gp.tileSize, x, y); y += lineHeight;
                g2.drawString("Row "+(gp.player.worldY+gp.player.solidArea.y)/gp.tileSize, x, y); y += lineHeight;
                g2.setColor(Color.WHITE);
                y = temp - 1;
            }
        }
    }

    public void drawCharacterScreen() {

        final int frameX = gp.tileSize*2;
        final int frameY = gp.tileSize;
        final int frameWidth = gp.tileSize * 5;
        final int frameHeight = gp.tileSize * 10;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        // TEXT
        g2.setColor(Color.WHITE);
        g2.setFont(g2.getFont().deriveFont(25F));

        int textX = frameX + 20;
        int textY = frameY + gp.tileSize;
        final int lineHeight = 38;

        
        // NAMES
        g2.drawString("Level", textX, textY);
        textY += lineHeight;
        g2.drawString("Life", textX, textY);
        textY += lineHeight;
        g2.drawString("Strength", textX, textY);
        textY += lineHeight;
        g2.drawString("Dexterity", textX, textY);
        textY += lineHeight;
        g2.drawString("Attack", textX, textY);
        textY += lineHeight;
        g2.drawString("Defense", textX, textY);
        textY += lineHeight;
        g2.drawString("Exp", textX, textY);
        textY += lineHeight;
        g2.drawString("Next Level", textX, textY);
        textY += lineHeight;
        g2.drawString("Coin", textX, textY);
        textY += gp.tileSize;
        g2.drawString("Weapon", textX, textY);
        textY += lineHeight+10;
        g2.drawString("Shield", textX, textY);

        // VALUES
        int tailX = (frameX + frameWidth) - 40;
        textY = frameY + gp.tileSize;
        String value;

        value = String.valueOf(gp.player.level);
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;
        
        value = gp.player.life + "/" + gp.player.maxLife;
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.strength);
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;
        
        value = String.valueOf(gp.player.dexterity);
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.attack);
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.defense);
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.exp);
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.nextLevelExp);
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.coin);
        textX = getXforAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight/2;

        g2.drawImage(gp.player.currentWeapon.down1, tailX-16/2, textY, null);
        textY += gp.tileSize+5;

        g2.drawImage(gp.player.currentShield.down1, tailX-18, textY, null);

    }

    public void drawPlayerLife() {

        int x = gp.tileSize/2;
        int y = gp.tileSize/2;
        int i=0;

        // DRAW BLANK HEART
        while(i < gp.player.maxLife/2) {
            g2.drawImage(heart_blank, x, y, null);
            i++;
            x+= gp.tileSize + 5;
        }

        x = gp.tileSize/2;
        i = 0;
        // DRAW CURRENT LIFE
        while (i < gp.player.life) {
            g2.drawImage(heart_half, x, y, null);
            i++;
            if(i < gp.player.life) {
                g2.drawImage(heart_full, x, y, null);
            }
            i++;
            x += gp.tileSize + 5;
        }
    }

    public void drawTitleStateScreen() {

        g2.setColor(new Color(0, 0, 0));
        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
        // TITLE STATE
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 96));
        String text = "Adventure Boy";
        int x = getXforCenteredText(text);
        int y = gp.tileSize * 3;

        // SHADOW
        g2.setColor(Color.gray);
        g2.drawString(text, x+5, y+5);

        // MAIN TEXT
        g2.setColor(Color.WHITE);
        g2.drawString(text, x, y);

        // MAIN CHARACTOR
        x = gp.screenWidth/2 - 2 * gp.tileSize;
        y += gp.tileSize * 2;
        g2.drawImage(gp.player.down1, x, y, gp.tileSize*4, gp.tileSize*4, null);

        // MENU
        g2.setFont(g2.getFont().deriveFont(Font.BOLD, 48F));

        text = "NEW GAME";
        x = getXforCenteredText(text);
        y += gp.tileSize * 6;
        g2.drawString(text, x, y);
        if(commandNum == 0) {
            g2.drawString(">", x - gp.tileSize, y);
        }

        text = "LOAD GAME";
        x = getXforCenteredText(text);
        y += gp.tileSize + gp.tileSize/2;
        g2.drawString(text, x, y);
        if(commandNum == 1) {
            g2.drawString(">", x - gp.tileSize, y);
        }

        text = "OUIT";
        x = getXforCenteredText(text);
        y += gp.tileSize + gp.tileSize/2;
        g2.drawString(text, x, y);
        if(commandNum == 2) {
            g2.drawString(">", x - gp.tileSize, y);
        }

    }

    public void drawPauseSreen() {

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 80f));
        String text = "PAUSED";
        int x = getXforCenteredText(text);
        int y = gp.screenHeight/2;

        g2.drawString(text, x, y);
    }

    public void drawDialogueScreen() {

        // WINDOW
        int x = gp.tileSize * 2;
        int y = gp.tileSize / 2;
        int width = gp.screenWidth - x*2;
        int height = gp.tileSize * 4;
        drawSubWindow(x, y, width, height);

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN,32F));
        x += gp.tileSize;
        y += gp.tileSize;

        for(String line : currentDialogue.split("\n")) {
            g2.drawString(line, x, y);
            y += 40;
        }
    }

    public void drawSubWindow(int x, int y, int width, int height) {

        Color c = new Color(0, 0, 0, 200);
        g2.setColor(c);
        g2.fillRoundRect(x, y, width, height, 35, 20);

        c = new Color(255, 255, 255);
        g2.setColor(c);
        g2.setStroke(new BasicStroke(5));
        g2.drawRoundRect(x+5, y+5, width-10, height-10, 25, 25);
    }

    public int getXforCenteredText(String text) {
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = gp.screenWidth/2 - length/2;
        return x;
    }

    public int getXforAlignToRightText(String text, int tailX) {
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        int x = tailX - length;
        return x;
    }
    public BufferedImage setUp(String imagePath, int width, int height) {
        UtilityTool uTool = new UtilityTool();
        BufferedImage image = null;

        try {

            InputStream imageStream = getClass().getResourceAsStream(imagePath+".png");
            if (imageStream == null) {
                System.out.println("Error: Sprite image not found: " + imagePath+".png");
            }
            else {
                image = ImageIO.read(imageStream);
                image = uTool.scaleImage(image, width, height);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return image;
    }

    public void toggleDebugText() {
        this.showDebugText = !showDebugText;
    }
}
