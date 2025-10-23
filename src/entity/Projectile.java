package src.entity;

import src.main.GamePanel;
import src.utilz.enums.EntityDirection;

public class Projectile extends Entity {

    Entity user;

    int xd = 1;
    int yd = 1;

    public Projectile(GamePanel gp) {
        super(gp);
    }

    public void set(int worldX, int worldY, EntityDirection direction, boolean alive, int maxLife, Entity user, int xd, int yd) {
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
                generateParticle(user.projectile, gp.monster.get(gp.currentMap()).get(monsterIndex));
                gp.player.damageMonster(monsterIndex, this.attack, user.projectile.knockBackPower);
                gp.playSE(gp.se.blade); // NINJA BLADE SE
                alive = false;
            }
            // FOR ANIMAL COLLISION
            int animalIndex = gp.cChecker.checkEntity(this, gp.animal);
            if(animalIndex != 999) {
                if (0 <= animalIndex && animalIndex < gp.animal.get(gp.currentMap()).size()) {
                    generateParticle(user.projectile, gp.animal.get(gp.currentMap()).get(animalIndex));
                    gp.player.damageAnimal(animalIndex, this.attack);
                    gp.playSE(gp.se.blade); // NINJA BLADE SE
                    alive = false;
                }
                else {
                    log.error("Animal Index is out of bound " + animalIndex + " of length " + gp.animal.get(gp.currentMap()).size());
                }
            }

            int iTileIndex = gp.cChecker.checkInteractiveTile(this, gp.iTile);
            if(iTileIndex != 999) {
                if (iTileIndex >= 0 && iTileIndex < gp.iTile.get(gp.currentMap()).size()) {
                    // gp.ui.addMessage("hit to iTile at "+i+" with index "+iTileIndex[0]);
                    gp.player.damageInteractiveTile(iTileIndex, this.attack);
                    generateParticle(user.projectile, gp.iTile.get(gp.currentMap()).get(iTileIndex));
                    gp.playSE(gp.se.blade); // NINJA BLADE SE
                    alive = false;
                }
            }
        }

        if(user != gp.player) {
            boolean contactPlayer = gp.cChecker.checkPlayer(this);
            if(!gp.player.invincible && contactPlayer) {
                generateParticle(user.projectile, gp.player);
                damagePlayer(attack, user.projectile.knockBackPower);
                alive = false;
            }
        }

        collisionOn = false;
        gp.cChecker.checkTile(this);
//         int i = gp.cChecker.checkInteractiveTile(this, gp.iTile);
        gp.cChecker.checkEntity(this, gp.obj);
        gp.cChecker.checkEntity(this, gp.build);
        // FOR NPC COLLISION
        int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
        if(npcIndex != 999) {
            generateParticle(user.projectile, gp.npc.get(gp.currentMap()).get(npcIndex));
            gp.playSE(gp.se.blade); // NINJA BLADE SE
            alive = false;
        }
        if(collisionOn) {
            alive = false;
            generateParticle(user.projectile, this);
            if(user == gp.player) gp.playSE(gp.se.blade); // NINJA BLADE SE
        }

        switch (direction) {
            case UP: worldY -= speed; break;
            case DOWN: worldY += speed; break;
            case LEFT: worldX -= speed; break;
            case RIGHT: worldX += speed; break;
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
