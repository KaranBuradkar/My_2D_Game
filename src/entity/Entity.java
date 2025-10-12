package src.entity;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

import javax.imageio.ImageIO;

import src.main.GamePanel;
import src.resource.UtilityTool;
import src.utilz.EntityDirection;
import src.utilz.EntityType;

import static src.utilz.EntityDirection.*;

public abstract class Entity {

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
    public BufferedImage[] dyingSprite;
    public BufferedImage attackUp1, attackUp2, attackDown1, attackDown2, attackLeft1, attackLeft2, attackRight1, attackRight2;
    // SOLID AREA
    public int solidAreaDefaultX, solidAreaDefaultY;
    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public Rectangle attackArea = new Rectangle(0, 0, 0, 0);

    // DIALOGUES
    int dialogueIndex = 0;
    public String[] dialogues = new String[20];

    // STATES
    public int worldX = 0, worldY = 0;
    public EntityDirection direction = DOWN;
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

    // ITEM ATTRIBUTES
    public int attackValue;
    public int knockBackPower = 0;
    public int defenseValue;
    public String description = "item";
    public int useCost;
    public int lightRadius;

    public Entity(GamePanel gp) {
        this.gp = gp;
    }

    public void checkCollision() {
        collisionOn = false;
        gp.cChecker.checkTile(this);
//        int objectIndex = gp.cChecker.checkObject(this, collision);
        int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
        int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
        int buildIndex = gp.cChecker.checkEntity(this, gp.build);
        int animalIndex = gp.cChecker.checkEntity(this, gp.animal);
        int objIndex = gp.cChecker.checkEntity(this, gp.obj);
        gp.cChecker.checkEntity(this, gp.iTile);
        boolean contactPlayer = gp.cChecker.checkPlayer(this);

        if (this.type == EntityType.MONSTER) {
            if (npcIndex != 999 || monsterIndex != 999 || animalIndex != 999) {
                this.direction = IDEAL;
            }
            if (objIndex != 999 || buildIndex != 999) {
                switch (direction) {
                    case UP -> direction = DOWN;
                    case DOWN -> direction = UP;
                    case LEFT -> direction = RIGHT;
                    case RIGHT -> direction = LEFT;
                }
            }
        }

        if(this.type == EntityType.MONSTER && contactPlayer) {
            damagePlayer(this.attack, this.knockBackPower);
        }

        // ANIMAL BOOST
        if(this.type == EntityType.ANIMAL) {
            if(contactPlayer) {
                hasBoost = true;
            }
            if(hasBoost) {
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

        if(knockBack) {
            checkCollision();

            knockBackCounter++;
            if(knockBackCounter == 10 || collisionOn) {
                knockBackCounter = 0;
                knockBack = false;
                speed = defaultSpeed;
            }
            else {
                // IF COLLISION IS FALSE, PLAYER CAN MOVE
                switch (gp.player.direction) {
                    case UP: worldY -= speed; break;
                    case DOWN: worldY += speed; break;
                    case LEFT: worldX -= speed; break;
                    case RIGHT: worldX += speed; break;
                }
            }
        }
        else {

            setAction();
            checkCollision();

            // IF COLLISION IS FALSE, PLAYER CAN MOVE
            if(!collisionOn) {
                switch (direction) {
                    case UP: worldY -= speed; break;
                    case DOWN: worldY += speed; break;
                    case LEFT: worldX -= speed; break;
                    case RIGHT: worldX += speed; break;

                    case UP_LEFT: worldX -= digonalSpeed; worldY += defaultSpeed; break;
                    case UP_RIGHT: worldX += digonalSpeed; worldY += defaultSpeed; break;
                    case DOWN_LEFT: worldX -= digonalSpeed; worldY -= defaultSpeed; break;
                    case DOWN_RIGHT: worldX += digonalSpeed; worldY -= defaultSpeed; break;
                }
            }
        }

        if(collisionOn) {
            this.actionLockCounter = 120;
        }

        // sprite change on each 12 frame
        spriteCounter++;
        if(spriteCounter > animationSpeed) {
            spriteCounter = 0;

            if(!dying) {
                if(spriteNum < 4) {
                    spriteNum++;
                } else if(spriteNum == 4) {
                    spriteNum = 1;
                }
            }
        }

        // THIS NEEDS TO BE OUTSIDE OF KEY IF STATEMENT
        if(invincible) {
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

            if(this.hasAnimation) showAnimation();

            switch (direction) {
                case UP:
                    if(spriteNum == 1) {image = up1;} 
                    else if(spriteNum == 2) {image = up2;} 
                    else if(spriteNum == 3) {image = up3;}
                    else if(spriteNum == 4) {image = up4;}
                    break;

                case LEFT:
                    if(spriteNum == 1) {image = left1;} 
                    else if(spriteNum == 2) {image = left2;} 
                    else if(spriteNum == 3) {image = left3;} 
                    else if(spriteNum == 4) {image = left4;}
                    break;

                case RIGHT:
                    if(spriteNum == 1) {image = right1;} 
                    else if(spriteNum == 2) {image = right2;} 
                    else if(spriteNum == 3) {image = right3;}
                    else if(spriteNum == 4) {image = right4;}
                    break;
                
                case IDEAL:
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
            if(hpBarOn) this.showHealthBar(g2, screenX, screenY);
            if(this.hasShadow) drawShadow(g2, screenX, screenY, this.solidArea.width);

            // Dying ANIMATION
            if(type == EntityType.MONSTER && dying) {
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

            // DRAW ENTITY
            if(image != null) {

                if(this.invincible) {
                    changeAlpha(g2, 0.5f);
                }

                if((canJump && !Objects.equals(direction, IDEAL)) && (spriteNum == 2 || spriteNum == 3)) screenY -= 7;
                g2.drawImage(image, screenX, screenY, null);
            }

            // RESET ALPHA
            changeAlpha(g2, 1f);

            // DEBUG
            // g2.setColor(Color.RED);
            // g2.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);
            if (onPath)  g2.fillRect(screenX, screenY, 10, 10);
        }
    }

    public void setAction() {}
    public void damageReaction() {}
    public void animalAction() {}
    public void changeDirection() {}
    public void damagePlayer(int attack, int knockBackPower) {
        knockBack(knockBackPower);
        if(!gp.player.invincible) {
            if(onPath) onPath = false;
            gp.player.life -= attack;
            gp.player.invincible = true;
            gp.ui.addMessage("Receiving 1 damage!");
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

            if(invincible) {
                hpBarOn = true;
                changeAlpha(g2, 0.4f);
            }
        }
    }
    public void searchPath(int goalCol, int goalRow) {
        int startCol = (worldX + solidArea.x) / gp.tileSize;
        int startRow = (worldY + solidArea.y) / gp.tileSize;

        gp.pFinder.setNodes(startCol, startRow, goalCol, goalRow, this);

        if(gp.pFinder.search()) {

            // NEXT WorldX AND WorldY
            int nextX = gp.pFinder.pathList.getFirst().col * gp.tileSize;
            int nextY = gp.pFinder.pathList.getFirst().row * gp.tileSize;

            // Entity's solidArea position
            int enLeftX = worldX + solidArea.x;
            int enRightX = worldX + solidArea.x + solidArea.width;
            int enTopY = worldY + solidArea.y;
            int enBottomY = worldY + solidArea.y + solidArea.height;

            if(enTopY > nextY && enLeftX >= nextX && enRightX < nextX + gp.tileSize) {
                direction = UP;
            }
            else if(enTopY < nextY && enLeftX >= nextX && enRightX < nextX + gp.tileSize) {
                direction = DOWN;
            }
            else if(enTopY >= nextY && enBottomY < nextY + gp.tileSize) {
                if(enLeftX > nextX) {
                    direction = LEFT;
                }
                else if(enLeftX < nextX) {
                    direction = RIGHT;
                }
            }
            else if(enTopY > nextY && enLeftX > nextX) {
                // UP OR LEFT
                direction = UP;
                checkCollision();
                if(collisionOn) {
                    direction = LEFT;
                }
            }
            else if(enTopY > nextY && enLeftX < nextX) {
                // UP OR RIGHT
                direction = UP;
                checkCollision();
                if(collisionOn) {
                    direction = RIGHT;
                }
            }
            else if(enTopY < nextY && enLeftX > nextX) {
                // DOWN OR LEFT
                direction = DOWN;
                checkCollision();
                if(collisionOn) {
                    direction = LEFT;
                }
            }
            else if(enTopY < nextY && enLeftX < nextX) {
                // DOWN OR RIGHT
                direction = DOWN;
                checkCollision();
                if(collisionOn) {
                    direction = RIGHT;
                }
            }

            int nextCol = gp.pFinder.pathList.getFirst().col;
            int nextRow = gp.pFinder.pathList.getFirst().row;
            if(nextCol == goalCol && nextRow == goalRow) {
                reachedToPlayer();
            }
        }
    }

    protected void reachedToPlayer() {
        onPath = false;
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
            if(canJump && !Objects.equals(direction, IDEAL) && (spriteNum == 2 || spriteNum == 3)) { screenX += 5; shadowWidth -= 10;}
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
            case UP: direction = DOWN; break;
            case DOWN: direction = UP; break;
            case LEFT: direction = RIGHT; break;
            case RIGHT: direction = LEFT; break;
        }
    }
    public Entity getDrop(){
        return null;
    }
    public void dyingAnimation(Graphics2D g2) {
        dyingCounter++;

        int i = 5;
        if(dyingCounter <= i) {changeAlpha(g2,0f);}
        if(dyingCounter > i && dyingCounter <= i*2) {changeAlpha(g2,1f);}
        if(dyingCounter > i*2 && dyingCounter <= i*3) {changeAlpha(g2,0f);}
        if(dyingCounter > i*3 && dyingCounter <= i*4) {changeAlpha(g2,1f);}
        if(dyingCounter < i*4) {changeAlpha(g2,0f);}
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
            System.out.println(e.getMessage());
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
            System.out.println(e.getMessage());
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
        return null;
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