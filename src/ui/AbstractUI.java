package src.ui;

import src.storage.SpriteStorage;
import src.main.GamePanel;
import src.utilz.CustomLogging;
import src.utilz.GameConstant;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public abstract class AbstractUI {

    protected static final BasicStroke BASIC_STROKE_3 = new BasicStroke(3);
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

    protected static int commandNum = 0;

    protected static int subState = 0;

    protected static String currentDialogue = "";

    protected static boolean showDebugText = false;

    public AbstractUI(GamePanel gp) {
        this.gp = gp;
    }

    protected abstract void draw(Graphics2D g2);

    protected int getXForCenteredText(String text) {
        return getXForCenteredTextWith(gp.screenWidth, text);
    }

    protected int getXForCenteredTextWith(int width, String text) {
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        return width/2 - length/2;
    }

    protected int getXForAlignToRightText(String text, int tailX) {
        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        return tailX - length;
    }

    protected int getYForCenteredTextWith(int height, String text) {
        double len = g2.getFontMetrics().getStringBounds(text, g2).getHeight();
        return (int) ((double) height /2 + len/2);
    }

    protected void drawCharacterScreen() {

        final int frameX = gp.screenWidth / 20;
        final int frameY = gp.screenHeight / 10;
        final int frameWidth = GameConstant.TILE_SIZE * 5;
        final int frameHeight = GameConstant.TILE_SIZE * 8;
        drawSubWindow(frameX, frameY, frameWidth, frameHeight);

        // TEXT
        g2.setColor(Color.WHITE);
        g2.setFont(g2.getFont().deriveFont(25F));

        int textX = frameX + 6 * GameConstant.SCALE;
        int textY = frameY + GameConstant.TILE_SIZE;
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
        textY += GameConstant.TILE_SIZE;

        g2.drawString("Weapon", textX, textY);
        textY += lineHeight+10;

        g2.drawString("Shield", textX, textY);

        // VALUES
        int tailX = (frameX + frameWidth) - 13 * GameConstant.SCALE;
        textY = frameY + GameConstant.TILE_SIZE;
        String value;

        value = String.valueOf(gp.player.level);
        textX = getXForAlignToRightText(value, tailX);
        g2.drawString(value, tailX, textY);
        textY += lineHeight;

        value = gp.player.life + "/" + gp.player.maxLife;
        int width = (int) g2.getFontMetrics().getStringBounds(value, g2).getWidth();
        textX = getXForAlignToRightText(value, tailX);
        g2.drawString(value, tailX - width/2, textY);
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

        g2.drawImage(gp.player.currentWeapon.getImage(), tailX-16/2, textY, null);
        textY += GameConstant.TILE_SIZE+5;

        g2.drawImage(gp.player.currentShield.getImage(), tailX-18, textY, null);
    }

    protected void drawPlayerLife() {

        BufferedImage[] playerHeart = SpriteStorage.HEART_IMAGES;

        int x = GameConstant.TILE_SIZE/2;
        int y = GameConstant.TILE_SIZE/2;
        int i=0;

        // DRAW BLANK HEART
        while(i < gp.player.maxLife/2) {
            assert playerHeart != null;
            g2.drawImage(playerHeart[0], x, y, null);
            i++;
            x+= GameConstant.TILE_SIZE + 5;
        }

        x = GameConstant.TILE_SIZE/2;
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
            x += GameConstant.TILE_SIZE + 5;
        }
    }

    protected void drawDialogueScreen() {

        // WINDOW
        int x = GameConstant.TILE_SIZE * 2;
        int y = GameConstant.TILE_SIZE / 2;
        int width = gp.screenWidth - x*2;
        int height = GameConstant.TILE_SIZE * 4;
        drawSubWindow(x, y, width, height, new BasicStroke(0.6f));

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN,32F));
        x += GameConstant.TILE_SIZE;
        y += GameConstant.TILE_SIZE;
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
        drawSubWindow(x, y, width, height, BASIC_STROKE_3);
    }

    protected void drawGameTime() {

        int height= GameConstant.TILE_SIZE * 3/2;

        int x;
        int y = GameConstant.TILE_SIZE/4;

        String text = gp.getCurrentTimeSate() + ": "+gp.getRealTime();
        x = getXForCenteredText(text);

        int length = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();

        drawSubWindow(x, y, GameConstant.TILE_SIZE + length, height);

        g2.setColor(Color.WHITE);
        g2.drawString(text, x + GameConstant.TILE_SIZE/2, y + GameConstant.TILE_SIZE);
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
