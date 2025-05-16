package main.src.enviroment;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.image.BufferedImage;

import main.src.main.GamePanel;

public class Lighting {

    GamePanel gp;
    BufferedImage[] darknessFilter = new BufferedImage[10];
    private int spriteCounter = 0;
    private int spriteNum = 1;
    
    public Lighting(GamePanel gp, int circleSize) {
        System.out.println("Star Load : Lighting class");
        this.gp = gp;

        for(int i=0; i < darknessFilter.length; i++) {
            getdarnessFilter(i, circleSize+i*10);
        }
        System.out.println("End Load : Lighting class");
    }
    private void getdarnessFilter(int i, int circleSize) {
        // CREATE A BUFFERED IMAGE
        darknessFilter[i] = new BufferedImage(gp.screenWidth, gp.screenHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = (Graphics2D) darknessFilter[i].getGraphics();

        // GET THE CENTER X AND Y OF THE LIGHT CIRCLE
        int centerX = gp.player.screenX + (gp.tileSize)/2;
        int centerY = gp.player.screenY + (gp.tileSize)/2;

        // CREATE A GRADATION EFFECT WITHIN THE LIGHT CIRCLE
        Color color[] = new Color[4];

        color[0] = new Color(0, 0, 0, 0.10f);
        color[1] = new Color(0, 0, 0, 0.6f);
        color[2] = new Color(0, 0, 0, 0.8f);
        color[3] = new Color(0, 0, 0, 0.95f);

        float[] fraction = { 0.0f, 0.3f, 0.6f, 0.95f};

        // CREATE A GRADATION PAINT SETTINGS FOR THE LIGHT CIRCLE
        RadialGradientPaint gPaint = new RadialGradientPaint(centerX, centerY, (int)(circleSize)/2, fraction, color);

        // SET THE GRADIENT DATA ON g2
        g2.setPaint(gPaint);

        g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

        g2.dispose();
    }
    
    int darnessIndex = 1;
    public void draw(Graphics2D g2) {

        spriteCounter++;
        if(spriteCounter >= 12) {
            spriteCounter = 0;

            spriteNum += darnessIndex;
            if(spriteNum == darknessFilter.length-1) {
                darnessIndex = -1;
            }
            else if(spriteNum == 1) {
                darnessIndex = 1;
            }
        }

        if(darknessFilter[spriteNum] != null) {
            g2.drawImage(darknessFilter[spriteNum], 0, 0, null);
            g2.setColor(Color.GREEN);
            g2.drawRect(0, 0, darknessFilter[spriteNum].getWidth(), darknessFilter[spriteNum].getHeight());
        } else System.out.println("Error : darknessFilter image is null");
    }
}
