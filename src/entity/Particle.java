package src.entity;

import java.awt.Color;
import java.awt.Graphics2D;

import src.main.GamePanel;
import src.utilz.GameConstant;

public class Particle extends Entity {

    private final Color color;
    private final int size;
    private int xd;
    private int yd;

    public Particle(GamePanel gp, Entity generator, Color color, int size, int speed, int maxLife, int xd, int yd) {
        super(gp);

        this.color = color;
        this.size = size;
        this.speed = speed;
        this.xd = xd;
        this.yd = yd;
        this.life = maxLife;

        int offset =(GameConstant.TILE_SIZE/2) - size/2;

        worldX = generator.worldX + offset;
        worldY = generator.worldY + offset;
        alive = true;
    }

    public void update() {

        life--;
        if(life <= maxLife/3) {
            yd++;
        }
        worldX += xd * speed;
        worldY += yd * speed;
        if(life <= 0) {
            alive = false;
        }
    }
    public void draw(Graphics2D g2) {

        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        g2.setColor(color);
        g2.fillRect(screenX, screenY, size, size);
    }

}
