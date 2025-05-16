package main.src.entity;

import main.src.main.GamePanel;

public class Projectile extends Entity {

    Entity user;

    int xd = 1;
    int yd = 1;

    public Projectile(GamePanel gp) {
        super(gp);
    }

    public void set(int worldX, int worldY, String direction, boolean alive, int maxLife, Entity user, int xd, int yd) {
        this.user = user;
        this.worldX = worldX;
        this.worldY = worldY;
        this.direction = direction;
        this.alive = alive;
        this.life = maxLife;
        this.xd = xd;
        this.yd = yd;
    }
    public void update() {

        if(user == gp.player) {
            int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
            if(monsterIndex != 999) {
                gp.player.damageMonster(monsterIndex, this.attack, user.projectile.knockBackPower);
                generateParticle(user.projectile, gp.monster[gp.currentMapNum][monsterIndex]);
                gp.playSE(gp.se.blade); // NINJA BLADE SE
                alive = false;
            }
            // FOR ANIMAL COLLISION
            int animalIndex = gp.cChecker.checkEntity(this, gp.animal);
            if(animalIndex != 999) {
                gp.player.damageMob(animalIndex, this.attack);
                generateParticle(user.projectile, gp.animal[gp.currentMapNum][animalIndex]);
                gp.playSE(gp.se.blade); // NINJA BLADE SE
                alive = false;
            }

            int[] iTileIndex = gp.cDectector.checkEntity(this, gp.iTile);
            int k = 0, i = 0;
            if(iTileIndex != null)
            while (k < iTileIndex.length) {
                i = iTileIndex[k]; k++;
                if(i != 999) {
                    // gp.ui.addMessage("hit to iTile at "+i+" with index "+iTileIndex[0]);
                    gp.player.damageInteractiveTile(iTileIndex, this.attack);
                    generateParticle(user.projectile, gp.iTile[gp.currentMapNum][i]);
                    gp.playSE(gp.se.blade); // NINJA BLADE SE
                    alive = false;
                }
            }
        }

        if(user != gp.player) {
            boolean contactPlayer = gp.cChecker.checkPlayer(this);
            if(gp.player.invincible == false && contactPlayer == true) {
                damagePlayer(attack, user.projectile.knockBackPower);
                generateParticle(user.projectile, gp.player);
                alive = false;
            }
        }

        collisionOn = false;
        gp.cChecker.checkTile(this);
        // int i = gp.cChecker.checkEntity(this, gp.iTile);
        gp.cChecker.checkEntity(this, gp.obj);
        if(collisionOn == true) {
            alive = false;
            generateParticle(user.projectile, this);
            if(user == gp.player) gp.playSE(gp.se.blade); // NINJA BLADE SE
            // if(i < 999) {
            //     gp.player.damageInteractiveTile(i, this.attack);
            // }
        }

        switch (direction) {
            case "up": worldY -= speed; break;
            case "down": worldY += speed; break;
            case "left": worldX -= speed; break;
            case "right": worldX += speed; break;
        }

        life--;
        if(life <= 0) {
            alive = false;
            generateParticle(this, this);
        }

        spriteCounter++;
        if(spriteCounter > 12) {
            if(spriteNum == 1) {
                spriteNum = 2;
            }
            else if(spriteNum == 2) {
                spriteNum = 3;
            }
            spriteCounter = 0;
        }
    }
    
}
