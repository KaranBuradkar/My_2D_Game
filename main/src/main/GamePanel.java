package main.src.main;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Random;

import javax.swing.JPanel;

import main.src.ai.PathFinder;
import main.src.collision.CollisionChecker;
import main.src.collision.CollisionDectector;
import main.src.entity.Entity;
import main.src.entity.Player;
import main.src.enviroment.EnviromentManager;
import main.src.inputs.KeyHandler;
import main.src.inputs.MouseInputs;
import main.src.resource.Config;
import main.src.resource.Sound;
import main.src.tile.TileManager;
import main.src.tiles_interactive.InteractiveTile;
import main.src.utilz.Calculate;

public class GamePanel extends JPanel implements Runnable
{
    //FPS
    int FPS = 60;

    // DEBUG
    public boolean debug = false;

    // SCREEN SETTINGS
    final int originalTileSize = 16;
    final int scale = 3;

    public final int tileSize = originalTileSize * scale; //48 x 48
    public final int maxScreenRows = 22;
    public final int maxScreenCols = 40;
    // public final int maxScreenRows = 11;
    // public final int maxScreenCols = 20;
    public final int screenWidth = maxScreenCols * tileSize; // 40*48 = 1920
    public final int screenHeight = maxScreenRows  * tileSize; // 22*48 = 1056

    // GAME LOADING
    public boolean loading = false;
    public boolean initClasses = false;
    public final int maxLoadBar = 15;
    public int loadCount = 0;
    public int loadBar = 0;
    // STATES OF LOADING
    public boolean CLASSES_INIT = false;
    public boolean CONFIG_LOAD = false;
    public boolean ASSETS_SET = false;
    

    //World Settings  // MY SCREEN 1920 X 1080
    public int maxWorldCol = 100;
    public int maxWorldRow = 100;
    public final int worldWidth = tileSize * maxWorldCol;
    public final int worldHeight = tileSize * maxWorldRow;
    public final int maxMap = 10;
    public final int worldMap = 0;
    public final int dungeonMap = 1;
    public int currentMapNum = worldMap;

    // SYSTEM
    public KeyHandler keyH;
    public MouseInputs mouseInputs;
    private Thread gameThread;
    public UI ui;
    public Sound se;
    public Sound music;
    public Random random = new Random();
    public Config config;
    public TileManager tileM;
    public PathFinder pFinder;
    public AssetSetter aSetter;
    public EventHandler eHandler;
    public CollisionChecker cChecker;
    public CollisionDectector<Entity> cDectector;
    public EnviromentManager eManager;

    // ENTITY AND OBJECTS
    public Player player;
    public Entity npc[][] = new Entity[maxMap][5];
    public Entity obj[][] = new Entity[maxMap][20];
    public Entity monster[][] = new Entity[maxMap][10];
    public Entity build[][] = new Entity[maxMap][20];
    public Entity animal[][] = new Entity[maxMap][10];
    public InteractiveTile iTile[][] = new InteractiveTile[maxMap][10];
    public Entity[][] projectile = new Entity[maxMap][20];
    public Entity[][] drop = new Entity[maxMap][20];
    public ArrayList<Entity> particleList = new ArrayList<>();
    // public ArrayList<Entity> projectileList = new ArrayList<>();
    public ArrayList<Entity> entityList = new ArrayList<Entity>();
    

    // GAME STATE
    public int gameState;
    public final int loadingState = -1;
    public final int titleState = 0;
    public final int playState = 1;
    public final int pauseState = 2;
    public final int dialogueState = 3;
    public final int characterState = 4;
    public final int optionState = 5;
    // DAY OR NIGHT TIME
    public final int dayMode = 0;
    public final int nightMode = 1;
    public int currentMode = dayMode;

    GamePanel(KeyHandler keyH) {
        
        if(this.debug) System.out.println("Start Load : GamePanel class");
        // w --> 1920
        // h --> 980

        this.keyH = keyH;
        keyH.setValue(this);
        this.setLayout(null);
        this.setBounds(20,20,screenWidth,screenHeight);
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);

        gameState = loadingState;

        // SYSTEM CLASSES INITIALIZATION
        this.initiateClasses();
        if(this.debug) System.out.println("End Load : GamePanel class");
    }

    public void initiateClasses() {
        if(loadCount == 0) ui = new UI(this);
        switch (loadCount) {
            case 0 : player = new Player(this, keyH); break;
            case 1 : se = new Sound(); break;
            case 2 : music = new Sound(); break;
            case 3 : config = new Config(this); break;
            case 4 : tileM = new TileManager(this); break;
            case 5 : pFinder = new PathFinder(this); break;
            case 6 : aSetter = new AssetSetter(this); break;
            case 7 : eHandler = new EventHandler(this); break;
            case 8 : cChecker = new CollisionChecker(this); 
                    cDectector = new CollisionDectector<>(this); 
                    break;
            case 9 : eManager = new EnviromentManager(this); break;
            case 10 : mouseInputs = new MouseInputs(this); 
                this.addMouseListener(mouseInputs);
                this.addMouseMotionListener(mouseInputs);
                break;
            case 11 : break;
            default : CLASSES_INIT = true; break;
        }
        loadCount++;
    }
    public void setupGame() {
        
        aSetter.setNPC();
        aSetter.setMonster();
        aSetter.setObject();
        aSetter.setBuild();
        aSetter.setAnimal();
        aSetter.setInteractiveTile();
        eManager.setUp();
        config.loadConfig();
    }
    public void startGameThread()
    {
        gameThread = new Thread(this);
        gameThread.start();
        // music.setFile(0);
    }
    public void run()
    {
        while (loading != true) {
            updateLoadingScreen();
            repaint();
        }

        double drawInterval = 1000000000/FPS;
        double nextDrawTime = System.nanoTime() + drawInterval;
        while (gameThread != null) {

            update();

            repaint();

            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime = remainingTime/1000000;

                if(remainingTime < 0){
                    remainingTime = 0;
                }

                Thread.sleep((long) remainingTime);

                nextDrawTime = nextDrawTime + drawInterval;
            } catch (InterruptedException e) {}
        }
    }
    public void update()
    {
        // TITLE STATE
        if(gameState == titleState) {
            // NOTHING TO DO
        }
        // PLAY STATE
        else if(gameState == playState) {

            // PLAYER
            player.update();

            int maxLen  = Calculate.getMaxInt(npc[0].length, animal[0].length,drop[0].length, monster[0].length, 
                        projectile[currentMapNum].length, iTile[currentMapNum].length);

            // UPDATE NPC
            for(int i=0; i < maxLen; i++) {
                // UPDATE NPC
                if(i < npc[currentMapNum].length) {
                    if(npc[currentMapNum][i] != null) {
                        npc[currentMapNum][i].update();
                    }
                }

                // UPDATE ANIMAL
                if(i < animal[currentMapNum].length) {
                    if(animal[currentMapNum][i] != null) {
                        animal[currentMapNum][i].update();
                    }
                }

                // UPDATE DROP
                if(i < drop[currentMapNum].length) {
                    if(drop[currentMapNum][i] != null) {
                        if(drop[currentMapNum][i].alive == true && drop[currentMapNum][i].dying == false) {
                            drop[currentMapNum][i].update();
                        }
                        else if(drop[currentMapNum][i].alive == false) {
                            drop[currentMapNum][i] = null;
                        }
                    }
                }

                // UPDATE MONSTER
                if(i < monster[currentMapNum].length) {
                    if(monster[currentMapNum][i] != null) {
                        if(monster[currentMapNum][i].alive == true && monster[currentMapNum][i].dying == false) {
                            monster[currentMapNum][i].update();
                        }
                        if(monster[currentMapNum][i].alive == false) {
                            drop[currentMapNum][i] = monster[currentMapNum][i].getDrop();
                            ui.addMessage("monster dead : " + monster[currentMapNum][i].name);
                            monster[currentMapNum][i] = aSetter.getRedSlimeMonster(i);
                        }
                    }
                }
                // UPDATE PROJECTILE
                if(i < projectile[currentMapNum].length) {
                    if(projectile[currentMapNum][i] != null) {
                        projectile[currentMapNum][i].update();
                    }
                    if(projectile[currentMapNum][i] != null && projectile[currentMapNum][i].alive == false) {
                        projectile[currentMapNum][i] = null;
                    }
                }
                // UPDATE INTERACTIVE TILES
                if(i < iTile[currentMapNum].length) {
                    if(iTile[currentMapNum][i] != null) {
                        iTile[currentMapNum][i].update();
                    }
                }
            }

            Iterator<Entity> iter = particleList.iterator();
            while (iter.hasNext()) {
                Entity p = iter.next();
                p.update();
                if (p.alive == false) {
                    iter.remove();  // Remove particleList from the list when it's no longer alive
                }
            }
        }
        
        // PAUSE STATE
        else if(gameState == pauseState) {
            // NOTHING
        }
    }
    public void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D)g;

        if(gameState == titleState) {
            ui.draw(g2);
        }
        else if(gameState > titleState) {
            
            tileM.draw(g2);
            // ADD ENTITIES
            entityList.add(player);

            int maxLen = 0;

            maxLen = Calculate.getMaxInt(npc[0].length, 
                animal[0].length,
                drop[0].length, 
                monster[0].length, 
                projectile[0].length, 
                iTile[0].length,
                obj[0].length,
                particleList.size(),
                build[0].length);

            // NPC
            for(int i=0; i < maxLen; i++) {
                // ADD OBJECTS
                if(i < obj[currentMapNum].length) {
                    if(obj[currentMapNum][i] != null) {
                        entityList.add(obj[currentMapNum][i]);
                    }
                }
                // ADD DROP
                if(i < drop[currentMapNum].length) {
                    if(drop[currentMapNum][i] != null) {
                        entityList.add(drop[currentMapNum][i]);
                    }
                }
                // ADD MONSTER
                if(i < monster[currentMapNum].length) {
                    if(monster[currentMapNum][i] != null) {
                        entityList.add(monster[currentMapNum][i]);
                    }
                }
                // ADD ANIMAL
                if(i < animal[currentMapNum].length) {
                    if(animal[currentMapNum][i] != null) {
                        entityList.add(animal[currentMapNum][i]);
                    }
                }
                // ADD PROJECTILE
                if(i < projectile[currentMapNum].length) {
                    if(projectile[currentMapNum][i] != null) {
                        entityList.add(projectile[currentMapNum][i]);
                    }
                }
                // ADD PARTICLE
                if(i < particleList.size()) {
                    if(particleList.get(i) != null) {
                        entityList.add(particleList.get(i));
                    }
                }
                // ADD NPC
                if(i < npc[currentMapNum].length) {
                    if(npc[currentMapNum][i] != null) {
                        entityList.add(npc[currentMapNum][i]);
                    }
                }
                // ADD BUILD
                if(i < build[currentMapNum].length) {
                    if(build[currentMapNum][i] != null) {
                        entityList.add(build[currentMapNum][i]);
                    }
                }
                // ADD INTERACTIVE TILE
                if(i < iTile[currentMapNum].length) {
                    if(iTile[currentMapNum][i] != null) {
                        entityList.add(iTile[currentMapNum][i]);
                    }
                }
            }

            // SORTING ENTITY "worldY"
            Collections.sort(entityList, new Comparator<Entity>() {
                @Override
                public int compare(Entity e1, Entity e2) {
                    int result = Integer.compare(e1.worldY + e1.solidArea.y, e2.worldY + e2.solidArea.y); // this is best choice
                    return result;
                }
            });

            // DRAW ALL ENTITIES
            for(int i=0; i<entityList.size(); i++) {
                entityList.get(i).draw(g2);
            }
            // CLEAR ENTITYLIST
            entityList.clear();

            // NIght MODE
            if(currentMode == nightMode) {
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
                g2.setColor(Color.BLACK);
                g2.fillRect(0, 0, screenWidth, screenHeight);
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
            }

            // DRAW ENVIROMENT MANAGER
            // eManager.draw(g2);
            // DARW GAME UI
            ui.draw(g2);
        }
        else if(gameState == loadingState) {
            ui.draw(g2);
        }
        
        g2.dispose();
    }

    // MUSICS
    public void playMusic(int i) {
        music.setFile(i);
        music.play();
        music.loop();
    }
    public void stopMusic() {
        music.stop();
    }
    public void playSE(int i) {
        se.setFile(i);
        se.play();
    }
    public void updateLoadingScreen() {

        if(CLASSES_INIT == false) {
            initiateClasses();
        }
        else if(CONFIG_LOAD == false) {
            config.loadConfig();
            CONFIG_LOAD = true;
            loadCount++;
        }
        else if(ASSETS_SET == false) {
            this.setupGame();
            ASSETS_SET = true;
            loadCount++;
        }

        if(CLASSES_INIT && CONFIG_LOAD && ASSETS_SET) {
            loading = true;
        }
    }
}
