package main.src.entity;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

import main.src.main.GamePanel;
import main.src.resource.UtilityTool;
import main.src.utilz.EntityType;

public class Entity {

    public GamePanel gp;
    public BufferedImage image0, image1, image2;
    public boolean collision;
    public int entityWidth = 48;
    public int entityHeight = 48;
    public int scaledTimes = 1;
    public int animationSpeed = 10;

    // IMAGES
    public BufferedImage up1, up2, up3, up4, 
    down1, down2, down3, down4, 
    left1, left2, left3, left4, 
    right1, right2, right3, right4, 
    ideal1, ideal2, ideal3, ideal4;
    public BufferedImage dyingSprite[];
    public BufferedImage attackup1, attackup2, attackDown1, attackDown2, attackLeft1, attackLeft2, attackRight1, attackRight2;
    // SOLID AREA
    public int solidAreaDefaultX, solidAreaDefaultY;
    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public Rectangle attackArea = new Rectangle(0, 0, 0, 0);

    // DIALOGUES
    int dialogueIndex = 0;
    public String[] dialogues = new String[20];

    // STATES
    public int worldX = 0, worldY = 0;
    public String direction = "down";
    public int spriteNum = 1;
    public boolean collisionOn = false;
    public boolean invincible = false;
    public boolean attacking = false;
    public boolean damaging = false;
    public boolean alive = false;
    public boolean dying = false;
    public boolean hpBarOn = false;
    public boolean onPath = false;
    public boolean hasShadow = false;
    public boolean hasAnimation = false;
    public boolean hasBoost = false;
    public boolean canJump = false;
    public boolean knockBack = false;

    // COUNTER
    public int animalActionCounter = 0;
    public int spriteCounter = 0;
    public int actionLockCounter = 0;
    public int invincibleCounter = 0;
    public int shootAvailableCounter = 0;
    public int dyingCounter = 0;
    public int hpBarCounter = 0;
    public int boostCounter = 0;
    public int knockBackCounter = 0;

    // CHARACTER ATTRIBUTE
    public EntityType type;
    public int speed = 0;
    public int digonalSpeed = 0;
    public int defaultSpeed;
    public String name = "";
    public int maxLife = 0;
    public int life= 0;
    public int maxMana;
    public int mana;
    public int level= 0;
    public int strength= 0;
    public int dexterity= 0;
    public int attack= 0;
    public int defense= 0;
    public int exp = 0;
    public int nextLevelExp = 0;
    public int coin = 0;
    protected int itemCount = 0;
    public Entity currentWeapon;
    public Entity currentShield;
    public Projectile projectile;
    public Entity currentLight;

    // ITEM ATTRIBUES
    public int attackValue;
    public int knockBackPower = 0;
    public int defenseValue;
    public String description = "item";
    public int useCost;
    public int lightRadius;

    // ENTITY TYPES
    public final int type_player = 0;
    public final int type_npc = 1;
    public final int type_monster = 2;
    public final int type_obj = 3;
    public final int type_animal = 4;
    public final int type_sword = 5;
    public final int type_axe = 6;
    public final int type_shield = 7;
    public final int type_Light = 8;


    public Entity(GamePanel gp) {
        this.gp = gp;
    }

    public void checkCollision() {
        collisionOn = false;
        gp.cChecker.checkTile(this);
        gp.cChecker.checkObject(this, collision);
        gp.cChecker.checkEntity(this, gp.npc);
        gp.cChecker.checkEntity(this, gp.monster);
        gp.cChecker.checkEntity(this, gp.build);
        gp.cChecker.checkEntity(this, gp.animal);
        gp.cChecker.checkEntity(this, gp.obj);
        gp.cChecker.checkEntity(this, gp.iTile);
        boolean contactPlayer = gp.cChecker.checkPlayer(this);

        if(this.type == EntityType.MONSTER && contactPlayer == true) {
            damagePlayer(this.attack, this.knockBackPower);
        }

        // ANIMAL BOOST..
        if(this.type == EntityType.ANIMAL) {
            if(contactPlayer == true) {
                hasBoost = true;
            }
            if(hasBoost == true) {
                animationSpeed = 4;
                speed = 3;
                boostCounter++;
                if(boostCounter >= 120) {
                    speed = 1;
                    animationSpeed = 12;
                    hasBoost = false;
                    boostCounter = 0;
                }
            }
        }
    }
    public void update() {

        if(knockBack == true) {
            checkCollision();

            knockBackCounter++;
            if(knockBackCounter == 10 || collisionOn == true) {
                knockBackCounter = 0;
                knockBack = false;
                speed = defaultSpeed;
            }
            else if(collisionOn == false) {
                // IF COLLISION IS FALSE, PLAYER CAN MOVE
                switch (gp.player.direction) {
                    case "up": worldY -= speed; break;
                    case "down": worldY += speed; break;
                    case "left": worldX -= speed; break;
                    case "right": worldX += speed; break;
                }
            }
        }
        else {

            setAction();
            checkCollision();

            // IF COLLISION IS FALSE, PLAYER CAN MOVE
            if(collisionOn == false) {
                switch (direction) {
                    case "up": worldY -= speed; break;
                    case "down": worldY += speed; break;
                    case "left": worldX -= speed; break;
                    case "right": worldX += speed; break;

                    case "topLeft": worldX -= digonalSpeed; worldY += defaultSpeed; break;
                    case "topRight": worldX += digonalSpeed; worldY += defaultSpeed; break;
                    case "bottomLeft": worldX -= digonalSpeed; worldY -= defaultSpeed; break;
                    case "bottomRight": worldX += digonalSpeed; worldY -= defaultSpeed; break;
                }
            }
        }

        if(collisionOn == true) {
            this.actionLockCounter = 120;
        }

        // sprite change on each 12 frame
        spriteCounter++;
        if(spriteCounter > animationSpeed) {
            spriteCounter = 0;

            if(dying == false) {
                if(spriteNum < 4) {
                    spriteNum++;
                } else if(spriteNum == 4) {
                    spriteNum = 1;
                }
            }
        }

        // THIS NEEDS TO BE OUTSIDE OF KEY IF STATEMENT
        if(invincible == true) {
            invincibleCounter++;
            if(invincibleCounter > 20) {
                invincible = false;
                invincibleCounter = 0;
            }
        }
    }
   
    public void draw(Graphics2D g2) {

        BufferedImage image = null;
        int screenX = worldX - gp.player.worldX + gp.player.screenX;
        int screenY = worldY - gp.player.worldY + gp.player.screenY;

        if(worldX + entityWidth > gp.player.worldX - gp.player.screenX 
        && worldX - gp.tileSize < gp.player.worldX + gp.player.screenX 
        && worldY + entityHeight > gp.player.worldY - gp.player.screenY 
        && worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {

            if(this.hasAnimation == true) showAnimation();

            switch (direction) {
                case "up": 
                    if(spriteNum == 1) {image = up1;} 
                    else if(spriteNum == 2) {image = up2;} 
                    else if(spriteNum == 3) {image = up3;}
                    else if(spriteNum == 4) {image = up4;}
                    break;
    
                case "down":
                    if(spriteNum == 1) {image = down1;} 
                    else if(spriteNum == 2) {image = down2;} 
                    else if(spriteNum == 3) {image = down3;} 
                    else if(spriteNum == 4) {image = down4;}
                    break;
    
                case "left":
                    if(spriteNum == 1) {image = left1;} 
                    else if(spriteNum == 2) {image = left2;} 
                    else if(spriteNum == 3) {image = left3;} 
                    else if(spriteNum == 4) {image = left4;}
                    break;

                case "right":
                    if(spriteNum == 1) {image = right1;} 
                    else if(spriteNum == 2) {image = right2;} 
                    else if(spriteNum == 3) {image = right3;}
                    else if(spriteNum == 4) {image = right4;}
                    break;
                
                case "ideal" :
                    if(spriteNum == 1) {image = ideal1;} 
                    else if(spriteNum == 2) {image = ideal2;} 
                    else if(spriteNum == 3) {image = ideal3;} 
                    else if(spriteNum == 4) {image = ideal4;}
                    break;

                default : if(spriteNum == 1) {image = down1;} 
                    else if(spriteNum == 2) {image = down2;} 
                    else if(spriteNum == 3) {image = down3;} 
                    else if(spriteNum == 4) {image = down4;}
                    break;
            }
            if(image == null) {
                image = down1;
            }
            // HP BAR DRAW
            if(hpBarOn == true) this.showHealthBar(g2, screenX, screenY);
            if(this.hasShadow == true) drawShadow(g2, screenX, screenY, this.solidArea.width);

            // Dying ANIMATION
            if(type == EntityType.MONSTER && dying == true) {
                // sprite change on each 12 frame
                if(dyingSprite != null && dyingSprite[spriteNum] != null) {
                    spriteCounter++;
                    if(spriteCounter >= 4) {
                        spriteCounter = 0;
                        spriteNum++;
                        if(spriteNum == dyingSprite.length-1) {
                            alive = false;
                        }
                    }

                    image = dyingSprite[spriteNum];
                } else dyingAnimation(g2);
            }

            // DRAW ENTITY..
            if(image != null) {

                if(this.invincible == true) {
                    changeAlpha(g2, 0.5f);
                }

                if((canJump == true && direction != "ideal") && (spriteNum == 2 || spriteNum == 3)) screenY -= 7;
                g2.drawImage(image, screenX, screenY, null);
            }
            else System.out.println("Error : image is not found.");
        
            // RESET ALPHA
            changeAlpha(g2, 1f);

            // DEBUG
            // g2.setColor(Color.RED);
            // g2.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);
        }
    }

    public void setAction() {}
    public void damageRection() {}
    public void animalAction() {}
    public void changeDirection() {}
    public void damagePlayer(int attack, int knockBackPower) {
        knockBack(knockBackPower);
        if(gp.player.invincible == false) {
            if(onPath) onPath = false;
            gp.player.life -= attack;
            gp.player.invincible = true;
            gp.ui.addMessage("receving 1 damage!");
            if(gp.player.life < 0) gp.player.life = 0;
        }
    }
    public void showHealthBar(Graphics2D g2, int screenX, int screenY) {

        if(this.type == EntityType.ANIMAL || this.type == EntityType.MONSTER) {
            double oneScale = (double)gp.tileSize/maxLife;
            double hpBarValue = oneScale*life;

            g2.setColor(new Color(35, 35, 35));
            g2.fillRect(screenX-1, screenY-16, gp.tileSize+2, 12);
            g2.setColor(new Color(225, 0, 30));
            g2.fillRect(screenX, screenY-15, (int)hpBarValue, 10);

            hpBarCounter++;

            if(hpBarCounter > 300) {
                hpBarCounter = 0;
                hpBarOn = false;
            }

            if(invincible == true) {
                hpBarOn = true;
                changeAlpha(g2, 0.4f);
            }
        }
    }
    public void searchPath(int goalCol, int goalRow) {
        int startCol = (worldX + solidArea.x) / gp.tileSize;
        int startRow = (worldY + solidArea.y) / gp.tileSize;

        gp.pFinder.setNodes(startCol, startRow, goalCol, goalRow, this);

        if(gp.pFinder.search() == true) {

            // NEXT WORLDX AND WORLDY
            int nextX = gp.pFinder.pathList.get(0).col * gp.tileSize;
            int nextY = gp.pFinder.pathList.get(0).row * gp.tileSize;

            // Entity's solidArea position
            int enLeftX = worldX + solidArea.x;
            int enRightX = worldX + solidArea.x + solidArea.width;
            int enTopY = worldY + solidArea.y;
            int enBottomY = worldY + solidArea.y + solidArea.height;

            if(enTopY > nextY && enLeftX >= nextX && enRightX < nextX + gp.tileSize) {
                direction = "up";
            }
            else if(enTopY < nextY && enLeftX >= nextX && enRightX < nextX + gp.tileSize) {
                direction = "down";
            }
            else if(enTopY >= nextY && enBottomY < nextY + gp.tileSize) {
                if(enLeftX > nextX) {
                    direction = "left";
                }
                else if(enLeftX < nextX) {
                    direction = "right";
                }
            }
            else if(enTopY > nextY && enLeftX > nextX) {
                // UP OR LEFT
                direction = "up";
                checkCollision();
                if(collisionOn == true) {
                    direction = "left";
                }
            }
            else if(enTopY > nextY && enLeftX < nextX) {
                // UP OR RIGHT
                direction = "up";
                checkCollision();
                if(collisionOn == true) {
                    direction = "right";
                }
            }
            else if(enTopY < nextY && enLeftX > nextX) {
                // DOWN OR LEFT
                direction = "down";
                checkCollision();
                if(collisionOn == true) {
                    direction = "left";
                }
            }
            else if(enTopY < nextY && enLeftX < nextX) {
                // DOWN OR RIGHT
                direction = "down";
                checkCollision();
                if(collisionOn == true) {
                    direction = "right";
                }
            }

            int nextCol = gp.pFinder.pathList.get(0).col;
            int nextRow = gp.pFinder.pathList.get(0).row;
            if(nextCol == goalCol && nextRow == goalRow) {
                onPath = false;
            }
        }
    }
    public void knockBack(int knockbackPower) {
        gp.player.knockBack = true;
        gp.player.speed = knockbackPower;
        gp.player.direction = this.direction;
        gp.playSE(gp.se.knockback);
    }
    public void drawShadow(Graphics2D g2, int screenX, int screenY, int shadowWidth) {

        if(type != EntityType.PLAYER) {
            screenX = screenX + this.solidArea.x;
            if(canJump == true && direction != "ideal" && (spriteNum == 2 || spriteNum == 3)) { screenX += 5; shadowWidth -= 10;}
            screenY = screenY + entityHeight - 7;
        }

        g2.setColor(Color.black);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
        g2.fillOval(screenX, screenY, shadowWidth, 10);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
        
    }
    public void showAnimation() {
        // sprite change on each 12 frame
        spriteCounter++;
        if(spriteCounter > 12) {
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
    }
    public void speak() {
        if(dialogues[dialogueIndex] == null) {
            dialogueIndex = 0;
        }
        gp.ui.currentDialogue = dialogues[dialogueIndex];
        dialogueIndex++;

        switch (gp.player.direction) {
            case "up": direction = "down"; break;
            case "down": direction = "up"; break;
            case "left": direction = "right"; break;
            case "right": direction = "left"; break;
        }
    }
    public Entity getDrop(){
        Entity entity = null;
        return entity;
    }
    public void dyingAnimation(Graphics2D g2) {
        dyingCounter++;

        int i = 5;
        if(dyingCounter <= i) {changeAlpha(g2,0f);}
        if(dyingCounter > i && dyingCounter <= i*2) {changeAlpha(g2,1f);}
        if(dyingCounter > i*2 && dyingCounter <= i*3) {changeAlpha(g2,0f);}
        if(dyingCounter > i*3 && dyingCounter <= i*4) {changeAlpha(g2,1f);}
        if(dyingCounter < i*4 && dyingCounter <= i*5) {changeAlpha(g2,0f);}
        if(dyingCounter > i*5 && dyingCounter <= i*6) {changeAlpha(g2,1f);}
        if(dyingCounter > i*6 && dyingCounter <= i*7) {changeAlpha(g2,0f);}
        if(dyingCounter > i*7 && dyingCounter <= i*8) {changeAlpha(g2,1f);}
        if(dyingCounter > i*8) {
            alive = false;
        }
    }
    public void changeAlpha(Graphics2D g2, float alphaValue) {
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alphaValue));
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
    public BufferedImage setUp(String imagePath, int x1, int y1, int xWidth, int yHeight, int width, int height) {
        
        UtilityTool uTool = new UtilityTool();
        BufferedImage image = null;

        try {

            InputStream imageStream = getClass().getResourceAsStream(imagePath+".png");
            if (imageStream == null) {
                System.out.println("Error: Sprite image not found: " + imagePath+".png");
            }
            else {
                image = ImageIO.read(imageStream).getSubimage(x1, y1, xWidth, yHeight);
                image = uTool.scaleImage(image, width, height);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return image;
    }

    // ITEM COUNT MODIFICATIONS
    public void increment() {itemCount++;}
    public void decrement(){itemCount--;}
    public int getCount(){ return itemCount;}

    // PARTICLE ATTRIBUTES
    public void generateParticle(Entity generator, Entity target) {
        Color color = generator.getParticleColor();
        int size = generator.getParticleSize();
        int speed = generator.getParticleSpeed();
        int maxLife = generator.getParticleMaxLife();

        Particle p1 = new Particle(gp, generator, color, size, speed, maxLife, 1, -1);
        gp.particleList.add(p1);
        p1 = new Particle(gp, generator, color, size, speed, maxLife, 1, 1);
        gp.particleList.add(p1);
        p1 = new Particle(gp, generator, color, size, speed, maxLife, -1, -1);
        gp.particleList.add(p1);
        p1 = new Particle(gp, generator, color, size, speed, maxLife, -1, 1);
        gp.particleList.add(p1);
    }
    public Color getParticleColor() {
        Color color = null;
        return color;
    }
    public int getParticleSize() {
        int size = 0;
        return size;
    }
    public int getParticleSpeed() {
        int speed = 0;
        return speed;
    }
    public int getParticleMaxLife() {
        int maxLife = 0;
        return maxLife;
    }
}