package src.entity;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import src.inputs.KeyHandler;
import src.main.GamePanel;
import src.object.OBJ_Blade;
import src.object.OBJ_Null;
import src.object.OBJ_Shield_Normal;
import src.object.OBJ_Sward_Normal;
import src.utilz.Constants;
import src.utilz.EntityType;
import src.utilz.ResPath;

import static src.utilz.EntityDirection.*;

public class Player extends Entity {
    
    KeyHandler keyH;
    public final int screenX;
    public final int screenY;
    public int damageCounter = 0;
    // public ArrayList<Entity> inventory = new ArrayList<>();
    private final Inventory inventory;
    public final int maxInventorySize = 20;

    public Player(GamePanel gp, KeyHandler keyH) {
        super(gp);
        
        this.keyH = keyH;
        inventory = new Inventory(gp);

        screenX = gp.screenWidth/2;
        screenY = gp.screenHeight/2 - (gp.tileSize/2);

        // PLAYER SOLID AREA
        solidArea = new Rectangle();
        solidArea.x = 3*3;
        solidArea.y = 6*3;
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.width = 9*3;
        solidArea.height = 9*3;

        setDefaultValues();
        getPlayerImage();
        setItem();
    }

    private void setDefaultValues() {
        
        worldX = gp.tileSize * 44;
        worldY = gp.tileSize * 66;
        this.entityWidth = gp.tileSize;
        this.entityHeight = gp.tileSize;
        attackArea.width = 48;
        attackArea.height = 48;
        defaultSpeed = 8;
        speed = defaultSpeed;
        type = EntityType.PLAYER;
        animationSpeed = 10;

        // PLAYER STATUS
        maxLife = 10;
        life = maxLife;
        level = 1;
        strength = 1;
        dexterity = 0;
        exp = 0;
        nextLevelExp = 6;
        coin = 0;
        maxMana = 4;
        mana = maxMana;
        currentWeapon = new OBJ_Sward_Normal(gp);
        currentShield = new OBJ_Null(gp);
        projectile = new OBJ_Blade(gp);
        attack = getAttack();
        defense = getDefense();
    }
    public void setItem() {
        inventory.addItem(currentWeapon);
    }
    private int getAttack() {
        return attack = strength * currentWeapon.attackValue;
    }
    private int getDefense() {
        return defense = dexterity * currentShield.defenseValue;
    }
    private void getPlayerImage() {
        up1 =   setUp(ResPath.PLayer.prepathIdeal+"up1", gp.tileSize, gp.tileSize);
        up2 =   setUp(ResPath.PLayer.prepathIdeal+"up2", gp.tileSize, gp.tileSize);
        up3 =   setUp(ResPath.PLayer.prepathIdeal+"up3", gp.tileSize, gp.tileSize);
        up4 =   setUp(ResPath.PLayer.prepathIdeal+"up4", gp.tileSize, gp.tileSize);
        down1 = setUp(ResPath.PLayer.prepathIdeal+"down1", gp.tileSize, gp.tileSize);
        down2 = setUp(ResPath.PLayer.prepathIdeal+"down2", gp.tileSize, gp.tileSize);
        down3 = setUp(ResPath.PLayer.prepathIdeal+"down3", gp.tileSize, gp.tileSize);
        down4 = setUp(ResPath.PLayer.prepathIdeal+"down4", gp.tileSize, gp.tileSize);
        left1 = setUp(ResPath.PLayer.prepathIdeal+"left1", gp.tileSize, gp.tileSize);
        left2 = setUp(ResPath.PLayer.prepathIdeal+"left2", gp.tileSize, gp.tileSize);
        left3 = setUp(ResPath.PLayer.prepathIdeal+"left3", gp.tileSize, gp.tileSize);
        left4 = setUp(ResPath.PLayer.prepathIdeal+"left4", gp.tileSize, gp.tileSize);
        right1= setUp(ResPath.PLayer.prepathIdeal+"right1", gp.tileSize, gp.tileSize);
        right2= setUp(ResPath.PLayer.prepathIdeal+"right2", gp.tileSize, gp.tileSize);
        right3= setUp(ResPath.PLayer.prepathIdeal+"right3", gp.tileSize, gp.tileSize);
        right4= setUp(ResPath.PLayer.prepathIdeal+"right4", gp.tileSize, gp.tileSize);

        getPlayerAttackImages();
    }
    private void getPlayerAttackImages() {
        attackUp1 = setUp(ResPath.PLayer.Attack.prepathSward+ "upAttack1", gp.tileSize, gp.tileSize * 2);
        attackUp2 = setUp(ResPath.PLayer.Attack.prepathSward+ "upAttack1", gp.tileSize, gp.tileSize * 2);
        attackDown1 = setUp(ResPath.PLayer.Attack.prepathSward+ "downAttack2", gp.tileSize, gp.tileSize * 2);
        attackDown2 = setUp(ResPath.PLayer.Attack.prepathSward+ "downAttack2", gp.tileSize, gp.tileSize * 2);
        attackLeft1 = setUp(ResPath.PLayer.Attack.prepathSward+ "leftAttack2", gp.tileSize*2, gp.tileSize);
        attackLeft2 = setUp(ResPath.PLayer.Attack.prepathSward+ "leftAttack2", gp.tileSize*2, gp.tileSize);
        attackRight1= setUp(ResPath.PLayer.Attack.prepathSward+ "rightAttack2", gp.tileSize*2, gp.tileSize);
        attackRight2= setUp(ResPath.PLayer.Attack.prepathSward+ "rightAttack2", gp.tileSize*2, gp.tileSize);
    }
    public void update() {

        if(!knockBack) {
            if(attacking) {
                attacking();
            }
            else if(keyH.upPressed || keyH.downPressed ||
                    keyH.leftPressed || keyH.rightPressed ||
                    keyH.enterPressed) {
    
                if(keyH.upPressed) {
                    direction = UP;
                }
                else if(keyH.downPressed) {
                    direction = DOWN;
                }
                else if(keyH.leftPressed) {
                    direction = LEFT;
                }
                else if(keyH.rightPressed) {
                    direction = RIGHT;
                }
        
                collisionOn = false;

                // CHECK TILE COLLISION
                gp.cChecker.checkTile(this);
                // // OBJECT COLLISION
                int objIndex = gp.cChecker.checkEntity(this, gp.obj);
                pickUpObject(objIndex);
                // // OBJECT COLLISION
                int dropIndex = gp.cChecker.checkEntity(this, gp.drop);
                pickUpDrop(dropIndex);
                // CHECK NPC COLLISION
                int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
                interactNPC(npcIndex);
                // CHECK EVENT
                gp.eHandler.checkEvent();
    
                gp.keyH.enterPressed = false;
    
                // CHECK MONSTER COLLISION
                int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
                contactMonster(monsterIndex);
                // CHECK ANIMAL COLLISION
                int animalIndex = gp.cChecker.checkEntity(this, gp.animal);
                contactAnimal(animalIndex);
                // CHECK BUILD COLLISION
                int buildIndex = gp.cChecker.checkEntity(this, gp.build);
                checkBuild(buildIndex);
                // CHECK INTERACTIVE TILE COLLISION
                int iTileIndex = gp.cChecker.checkEntity(this, gp.iTile);
                checkInteractiveTile(iTileIndex);
    
                // IF COLLISION IS FALSE, PLAYER CAN MOVE
                if(keyH.upPressed || keyH.downPressed ||
                        keyH.leftPressed || keyH.rightPressed)
                {
                    if(!collisionOn) {
                        switch (direction) {
                            case UP: worldY -= speed; break;
                            case DOWN: worldY += speed; break;
                            case LEFT: worldX -= speed; break;
                            case RIGHT: worldX += speed; break;
                        }
                    }
                }
    
                // sprite change on each 10 frame
                spriteCounter++;
                if(spriteCounter > animationSpeed) {
                    if(spriteNum == 1) {
                        spriteNum = 2;
                    } else if(spriteNum == 2) {
                        spriteNum = 3;
                    } else if(spriteNum == 3) {
                        spriteNum = 4;
                    } else if(spriteNum == 4) {
                        spriteNum = 1;
                    }
                    spriteCounter = 0;
                }
    
            } else spriteNum =1;
    
            if(gp.keyH.shootKeyPressed && !projectile.alive && shootAvailableCounter >= 30) {
    
                shootAvailableCounter = 0;
                
                // // SET ARGUMENTS IN PROJECTILE
                projectile.set(worldX+this.solidArea.x, worldY+this.solidArea.y, direction, true, projectile.maxLife, this, 1, 1);
    
                // CHECK VACANCY
                for(int i=0; i < gp.projectile[0].length; i++) {
                    if(gp.projectile[gp.getCurrentMapNum()][i] == null) {
                        gp.projectile[gp.getCurrentMapNum()][i] = projectile;
                        break;
                    }
                }
                
                gp.playSE(gp.se.swardAttack); // SE BLADE
            }
    
            // THIS NEEDS TO BE OUTSIDE OF KEY IF STATEMENT
            if(invincible) {
                invincibleCounter++;
                if(invincibleCounter > 60) {
                    invincible = false;
                    invincibleCounter = 0;
                }
            }
            if(shootAvailableCounter <= 30) {
                shootAvailableCounter++;
            }
        } else {
            collisionOn = false;
            // CHECK TILE COLLISION
            gp.cChecker.checkTile(this);
            // // OBJECT COLLISION
            int objIndex = gp.cChecker.checkEntity(this, gp.obj);
            pickUpObject(objIndex);
            // // OBJECT COLLISION
            int dropIndex = gp.cChecker.checkEntity(this, gp.drop);
            pickUpDrop(dropIndex);
            // CHECK NPC COLLISION
            int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
            interactNPC(npcIndex);

            knockBackCounter++;
            if(collisionOn || knockBackCounter >= 10) {
                knockBackCounter = 0;
                knockBack = false;
                speed = defaultSpeed;

            } else {
                switch (direction) {
                    case UP: worldY -= speed; break;
                    case DOWN: worldY += speed; break;
                    case LEFT: worldX -= speed; break;
                    case RIGHT: worldX += speed; break;
                }
            }
        }
    }
    private void attacking() {
        spriteCounter += 5;

        if(spriteCounter <= 5) {
            spriteNum = 1;
        }
        if(spriteCounter > 5 && spriteCounter <= 25) {
            spriteNum = 2;

            int currentWorldX = worldX;
            int currentWorldY = worldY;
            int solidAreaWidth = solidArea.width;
            int solidAreaHeight = solidArea.height;

            // ADJUST PLAYER'S WorldX/Y FOR THE ATTACK AREA
            switch (direction) {
                case UP: worldY -= attackArea.height; break;
                case DOWN: worldY += attackArea.height; break;
                case LEFT: worldX -= attackArea.width; break;
                case RIGHT: worldX += attackArea.width; break;
            }

            // attackArea becomes solidArea
            solidArea.width = attackArea.width;
            solidArea.height = attackArea.height;

            // check monster collision with the updated worldX, worldY and solidArea
            int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
            damageMonster(monsterIndex, this.attack, this.currentWeapon.knockBackPower);

            // check monster collision with the updated worldX, worldY and solidArea
            int animalIndex = gp.cChecker.checkEntity(this, gp.animal);
            damageMob(animalIndex, this.attack);

            // check INTERACTIVE TILE collision with the updated worldX, worldY and solidArea
            int[] iTileIndex = gp.cDetector.checkEntity(this, gp.iTile);
            if(iTileIndex != null) damageInteractiveTile(iTileIndex, currentWeapon.attack);

            int projectileIndex = gp.cChecker.checkEntity(this, gp.projectile);
            damageProjectile(projectileIndex);

            worldX = currentWorldX;
            worldY = currentWorldY;
            solidArea.width = solidAreaWidth;
            solidArea.height = solidAreaHeight;
        }
        if(spriteCounter > 25) {
            spriteNum = 1;
            spriteCounter = 0;
            keyH.enterPressed = false;
            attacking = false;
        }
    }
    private void contactAnimal(int i) {
        if(i != 999) {
            if(gp.animal != null && gp.animal[i] != null && gp.animal[gp.getCurrentMapNum()][i] != null) {
                gp.animal[gp.getCurrentMapNum()][i].hasBoost = true;
            }
        }
    }
    private void contactMonster(int i) {
        if(i != 999) {
            if(gp.monster != null && gp.monster[i] != null && gp.monster[gp.getCurrentMapNum()][i] != null) {
                // Proceed with access
                if(!invincible && !gp.monster[gp.getCurrentMapNum()][i].dying) {
                    int damage = gp.monster[gp.getCurrentMapNum()][i].attack - defense;
                    if(damage < 0) {
                        damage = 0;
                    }
                    life -= damage;
                    invincible = true;
                    gp.ui.addMessage("Receiving " + damage+" damage!");
                    if(life <= 0) {
//                        gp.gameState = Constants.dialogueState;
                        gp.ui.addMessage("You are died");
//                        life = 0;
                    }
                }
            }
        }
    }
    private void knockBack(Entity entity, int knockbackPower) {

        entity.direction = direction;
        entity.speed = knockbackPower;
        entity.knockBack = true;
        gp.playSE(gp.se.knockback);
        
    }
    public void damageMonster(int i, int attack, int knockbackPower) {
        if(i != 999) {
            if(!gp.monster[gp.getCurrentMapNum()][i].invincible && !gp.monster[gp.getCurrentMapNum()][i].dying) {

                knockBack(gp.monster[gp.getCurrentMapNum()][i], knockbackPower);
                int damage = attack - gp.monster[gp.getCurrentMapNum()][i].defense;
                if(damage < 0) {
                    damage = 0;
                }
                gp.monster[gp.getCurrentMapNum()][i].life -= damage;
                gp.monster[gp.getCurrentMapNum()][i].onPath = true;
                gp.monster[gp.getCurrentMapNum()][i].invincible = true;
                gp.monster[gp.getCurrentMapNum()][i].hpBarOn = true;
                gp.monster[gp.getCurrentMapNum()][i].damageReaction();

                if(gp.monster[gp.getCurrentMapNum()][i].life <= 0) {
                    gp.playSE(gp.se.slimeDead); // SLIME DIE SE
                    gp.monster[gp.getCurrentMapNum()][i].invincible = false;
                    gp.monster[gp.getCurrentMapNum()][i].dying = true;
                    gp.monster[gp.getCurrentMapNum()][i].spriteNum = 0;
                    gp.monster[gp.getCurrentMapNum()][i].spriteCounter = 0;
                    generateParticle(gp.monster[gp.getCurrentMapNum()][i], gp.monster[gp.getCurrentMapNum()][i]);
                    // gp.monster[gp.getCurrentMapNum()][i].direction = ;
                    gp.monster[gp.getCurrentMapNum()][i].hpBarOn = false;
                    gp.ui.addMessage("Killed the "+gp.monster[gp.getCurrentMapNum()][i].name + "!");
                    exp += gp.monster[gp.getCurrentMapNum()][i].exp;
                    
                } else {
                    gp.ui.addMessage(damage+" damage!");
                    gp.monster[gp.getCurrentMapNum()][i].damaging = true;
                    gp.monster[gp.getCurrentMapNum()][i].spriteNum = 1;
                    gp.monster[gp.getCurrentMapNum()][i].spriteCounter = 0;
                }
            }
        }
    }
    public void damageMob(int i, int attack) {
        if(i != 999) {
            if(gp.animal != null && gp.animal[gp.getCurrentMapNum()] != null && gp.animal[gp.getCurrentMapNum()][i] != null) {
                if(!gp.animal[gp.getCurrentMapNum()][i].invincible) {
                    int damage = attack - gp.animal[gp.getCurrentMapNum()][i].defense;
                    if(damage <= 0) {
                        damage = 0;
                    }
                    gp.animal[gp.getCurrentMapNum()][i].life -= damage;
                    gp.ui.addMessage(damage+" damage!");
                    gp.animal[gp.getCurrentMapNum()][i].invincible = true;
                    gp.animal[gp.getCurrentMapNum()][i].hpBarOn = true;
                    gp.animal[gp.getCurrentMapNum()][i].hasBoost = true;
                    gp.animal[gp.getCurrentMapNum()][i].direction = direction;
                    gp.animal[gp.getCurrentMapNum()][i].actionLockCounter = 0;
                    gp.animal[gp.getCurrentMapNum()][i].damageReaction();

                    if(gp.animal[gp.getCurrentMapNum()][i].life <= 0) {
                        gp.animal[gp.getCurrentMapNum()][i].dying = true;
                        gp.ui.addMessage("Killed the "+gp.animal[gp.getCurrentMapNum()][i].name + "!");
                        exp += gp.animal[gp.getCurrentMapNum()][i].exp;
                        gp.animal[gp.getCurrentMapNum()][i] = null;
                    }
                }
            }
        }
    }
    public void damageInteractiveTile(int[] index, int attack) {
        int k = 0, i;
        while (k < index.length) {
            i = index[k]; k++;
            if(gp.iTile != null && gp.iTile[gp.getCurrentMapNum()] != null && gp.iTile[gp.getCurrentMapNum()][i] != null) {
                if(i != 999 && i < gp.iTile[0].length) {
                    if(gp.iTile[gp.getCurrentMapNum()][i].destructible
                            && !gp.iTile[gp.getCurrentMapNum()][i].invincible) {

                        gp.iTile[gp.getCurrentMapNum()][i].life -= attack;
                        gp.iTile[gp.getCurrentMapNum()][i].invincible = true;

                        //  GENERATE PARTICLE
                        generateParticle(gp.iTile[gp.getCurrentMapNum()][i], gp.iTile[gp.getCurrentMapNum()][i]);

                        if(gp.iTile[gp.getCurrentMapNum()][i].life <= 0) {
                            gp.iTile[gp.getCurrentMapNum()][i] = gp.iTile[gp.getCurrentMapNum()][i].getDestroyedForm();
                        }
                    }
                }
            }
        }
    }
    public void damageProjectile(int i) {
        if(i != 999) {
            Entity projectile = gp.projectile[gp.getCurrentMapNum()][i];
            projectile.alive = false;
            generateParticle(projectile, projectile);
        }
    }
    private void pickUpDrop(int i) {
        if(i != 999) {
            if(gp.drop[gp.getCurrentMapNum()][i] != null && gp.drop[gp.getCurrentMapNum()][i].alive) {

                for(Entity entity : inventory.getStorage()) {
                    if(entity.name.equalsIgnoreCase(gp.drop[gp.getCurrentMapNum()][i].name)) {
                        entity.increment();
                        gp.drop[gp.getCurrentMapNum()][i].alive = false;
                        return;
                    }
                }
                if(inventory.isAvailableSpace()) {
                    gp.drop[gp.getCurrentMapNum()][i].alive = false;
                    inventory.addItem(gp.drop[gp.getCurrentMapNum()][i]);
                    gp.ui.addMessage(gp.drop[gp.getCurrentMapNum()][i].name+" Collected");
                    gp.playSE(gp.se.coin); // COIN SE
                } else gp.ui.addMessage("Inventory is full.");
            }
        }
    }
    private void pickUpObject(int i) {
        if(i != 999) {
            if(gp.obj != null && gp.obj[gp.getCurrentMapNum()] != null && gp.obj[gp.getCurrentMapNum()][i] != null) {
                switch (gp.obj[gp.getCurrentMapNum()][i].name) {
                    case "spike":
                        if(damageCounter == 0) {
                            if(Constants.playState > 0) gp.player.life -= 1;
                            // gp.playSE(1);
                            damageCounter = 60;
                        }
                        damageCounter--;
                        break;

                    case "Normal Sward":
                        gp.obj[gp.getCurrentMapNum()][i] = null;
                        currentWeapon = new OBJ_Sward_Normal(gp);
                        getAttack();
                        gp.playSE(gp.se.coin); // COIN SE
                        break;

                    case "Normal Shield":
                        gp.obj[gp.getCurrentMapNum()][i] = null;
                        currentShield = new OBJ_Shield_Normal(gp);
                        getDefense();
                        gp.playSE(gp.se.coin); // COIN SE
                        break;

                    case "Coin":
                        gp.obj[gp.getCurrentMapNum()][i] = null;
                        coin++;
                        gp.playSE(gp.se.coin); // COIN SE
                        break;
                }
            }
        }
    }
    private void interactNPC(int i) {
        if(gp.keyH.enterPressed) {
            if(i != 999) {
                if(gp.npc != null && gp.npc[gp.getCurrentMapNum()] != null && gp.npc[gp.getCurrentMapNum()][i] != null) {
                    gp.gameState = Constants.dialogueState;
                    gp.npc[gp.getCurrentMapNum()][i].speak();
                }
            }
            else {
                attacking = true;
            }
        }
        // gp.keyH.enterPressed = false;
    }
    public void draw(Graphics2D g2) {

        BufferedImage image = null;
        int tempScreenX = screenX;
        int tempScreenY = screenY;

        switch (direction) {
            case UP:
                if(!attacking) {
                    if(spriteNum == 1) {image = up1;} 
                    else if(spriteNum == 2) {image = up2;
                    } else if(spriteNum == 3) {image = up3;
                    } else if(spriteNum == 4) {image = up4;}
                } else {
                    tempScreenY = screenY - gp.tileSize;
                    if(spriteNum == 1 || spriteNum == 3) {image = attackUp1;}
                    else if(spriteNum == 2 || spriteNum == 4) {image = attackUp2;}
                }    
                break;

            case DOWN:
                if(!attacking) {

                    if(spriteNum == 1) {image = down1;} 
                    else if(spriteNum == 2) {image = down2;} 
                    else if(spriteNum == 3) {image = down3;} 
                    else if(spriteNum == 4) {image = down4;}
                } 
                else {
                    if(spriteNum == 1 || spriteNum == 3) {image = attackDown1;} 
                    else if(spriteNum == 2 || spriteNum == 4) {image = attackDown2;}
                }
                break;

            case LEFT:
                if(!attacking) {
                    if(spriteNum == 1) {image = left1;} 
                    else if(spriteNum == 2) {image = left2;} 
                    else if(spriteNum == 3) {image = left3;} 
                    else if(spriteNum == 4) {image = left4;}
                } 
                else {
                    tempScreenX = screenX - gp.tileSize;
                    if(spriteNum == 1 || spriteNum == 3) {image = attackLeft1;} 
                    else if(spriteNum == 2 || spriteNum == 4) {image = attackLeft2;}
                }
                break;

            case RIGHT:
                if(!attacking) {
                    if(spriteNum == 1) {image = right1;} 
                    else if(spriteNum == 2) {image = right2;} 
                    else if(spriteNum == 3) { image = right3;}
                    else if(spriteNum == 4) {image = right4;}
                }
                else {
                    if(spriteNum == 1 || spriteNum == 3) {image = attackRight1;} 
                    else if(spriteNum == 2 || spriteNum == 4) {image = attackRight2;}
                }
                break;
        }

//         g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f));
         // player Shadow
//         g2.setColor(Color.black);
//         g2.fillOval(screenX-2, screenY + 42, gp.tileSize, 10);
//         g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
        drawShadow(g2, tempScreenX - 2, tempScreenY + 42, gp.tileSize);

        if(invincible) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
        }

        // PLAYER
        g2.drawImage(image, tempScreenX, tempScreenY, null);

        // DEBUG
        g2.setColor(Color.RED);
        g2.drawRect(tempScreenX+solidArea.x, tempScreenY+solidArea.y, solidArea.width, solidArea.height);

        // RESET ALPHA
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    }
    private void checkBuild(int i) {}
    private void checkInteractiveTile(int i) {}

    // getters
    public Inventory getInventory() {
        return this.inventory;
    }

    public void teleport(int map, int col, int row) {
        gp.setCurrentMapNum(map);
        gp.player.worldX = gp.tileSize * col;
        gp.player.worldY = gp.tileSize * row;
    }

    public Rectangle getAbsolutePosition() {
        Rectangle solidArea = new Rectangle();
        solidArea.x = this.worldX;
        solidArea.y = this.worldY;
        solidArea.width = this.entityWidth;
        solidArea.height = this.entityHeight;
        return solidArea;
    }
}