package src.ui;

import src.storage.SpriteStorage;
import src.main.GamePanel;
import src.utilz.CustomLogging;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public abstract class AbstractUI {

    // logs
    protected final CustomLogging log = CustomLogging.instance(getClass().getName());

    // game panel
    protected final GamePanel gp;
    // Graphics 2d
    protected static Graphics2D g2;

    protected static int slotCol = 0;
    protected static int slotRow = 0;

    protected static final ArrayList<String> message = new ArrayList<>();
    protected static final ArrayList<Integer> messageCounter = new ArrayList<>();

    protected static final Font arial_30 = new Font("arial",Font.BOLD, 30);

    protected static int commandNum = 0;

    protected static int subState = 0;

    protected static String currentDialogue = "";

    protected static boolean showDebugText = false;

    public AbstractUI(GamePanel gp) {
        this.gp = gp;
    }

    protected abstract void draw(Graphics2D g2);

    protected int getXForCenteredText(String text) {
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        return gp.screenWidth/2 - length/2;
    }

    protected int getXForAlignToRightText(String text, int tailX) {
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        return tailX - length;
    }

    protected void drawCharacterScreen() {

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
        textX = getXForAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = gp.player.life + "/" + gp.player.maxLife;
        textX = getXForAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.strength);
        textX = getXForAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.dexterity);
        textX = getXForAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.attack);
        textX = getXForAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.defense);
        textX = getXForAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.exp);
        textX = getXForAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.nextLevelExp);
        textX = getXForAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = String.valueOf(gp.player.coin);
        textX = getXForAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight/2;

        g2.drawImage(gp.player.currentWeapon.getImage(), tailX-16/2, textY, null);
        textY += gp.tileSize+5;

        g2.drawImage(gp.player.currentShield.getImage(), tailX-18, textY, null);
    }

    protected void drawPlayerLife() {

        BufferedImage[] playerHeart = SpriteStorage.HEART_IMAGES;

        int x = gp.tileSize/2;
        int y = gp.tileSize/2;
        int i=0;

        // DRAW BLANK HEART
        while(i < gp.player.maxLife/2) {
            assert playerHeart != null;
            g2.drawImage(playerHeart[0], x, y, null);
            i++;
            x+= gp.tileSize + 5;
        }

        x = gp.tileSize/2;
        i = 0;
        // DRAW CURRENT LIFE
        while (i < gp.player.life) {
            assert playerHeart != null;
            g2.drawImage(playerHeart[1], x, y, null);
            i++;
            if(i < gp.player.life) {
                g2.drawImage(playerHeart[2], x, y, null);
            }
            i++;
            x += gp.tileSize + 5;
        }
    }

    protected void drawDialogueScreen() {

        // WINDOW
        int x = gp.tileSize * 2;
        int y = gp.tileSize / 2;
        int width = gp.screenWidth - x*2;
        int height = gp.tileSize * 4;
        drawSubWindow(x, y, width, height, new BasicStroke(0.6f));

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN,32F));
        x += gp.tileSize;
        y += gp.tileSize;
        if (currentDialogue == null || currentDialogue.isBlank()) {
            currentDialogue = "There is no any Dialogue";
        }

        for(String line : currentDialogue.split("\n")) {
            g2.drawString(line, x, y);
            y += 40;
        }
    }

    protected void drawSubWindow(int x, int y, int width, int height, BasicStroke basicStroke) {
        Color c = new Color(0, 0, 0, 200);
        g2.setColor(c);
        g2.fillRoundRect(x, y, width, height, 30, 30);

        c = new Color(255, 255, 255);
        g2.setColor(c);
        g2.setStroke(basicStroke);
        g2.drawRoundRect(x+5, y+5, width-10, height-10, 30, 30);
    }

    protected void drawSubWindow(int x, int y, int width, int height) {
        drawSubWindow(x, y, width, height, new BasicStroke(3));
    }

    protected void drawGameTime() {

        int width = gp.tileSize * 6;
        int height= gp.tileSize * 3/2;

        int x;
        int y = gp.tileSize/4;

        String text = gp.getCurrentTimeSate() + ": "+gp.getRealTime();
        x = getXForCenteredText(text);

        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();

        drawSubWindow(x, y, gp.tileSize + length, height);

        g2.setColor(Color.WHITE);
        g2.drawString(text, x + gp.tileSize/2, y + gp.tileSize);
    }

    public int getSubState() {
        return subState;
    }

    public void setSubState(int subState) {
        AbstractUI.subState = subState;
    }

    public int getCommandNum() {
        return commandNum;
    }

    public void setCommandNum(int commandNum) {
        AbstractUI.commandNum = commandNum;
    }

    public void addCurrentDialogue(String dialogue) {
        currentDialogue = dialogue;
    }

    public void commandNumDecrement(int maxCommandNum) {
        commandNum--;
        if(gp.ui.commandNum() < 0) {
            commandNum = maxCommandNum;
            gp.playSE(gp.music.tikTik); // TIK TIK SOUNDS
        }
    }

    public void commandNumIncrement(int maxCommandNum) {
        commandNum++;
        if(gp.ui.commandNum() > maxCommandNum) {
            commandNum = 0;
        }
    }

    public int commandNum() {
        return commandNum;
    }

    public int getSlotCol() {
        return slotCol;
    }

    public void setSlotCol(int slotCol) {
        AbstractUI.slotCol = slotCol;
    }

    public void setSlotRow(int slotRow) {
        AbstractUI.slotRow = slotRow;
    }

    public int getSlotRow() {
        return slotRow;
    }

    public void toggleDebugText() {
        showDebugText = !showDebugText;
    }
}
