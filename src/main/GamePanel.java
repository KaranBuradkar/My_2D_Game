package src.main;

import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

import src.ai.PathFinder;
import src.collision.CollisionChecker;
import src.collision.CollisionDetector;
import src.entity.Entity;
import src.entity.Player;
import src.enviroment.EnvironmentManager;
import src.inputs.KeyHandler;
import src.inputs.MouseInputs;
import src.resource.Config;
import src.resource.Sound;
import src.tile.TileManager;
import src.tiles_interactive.InteractiveTile;
import src.ui.UI;
import src.utilz.Calculate;
import src.utilz.Constants;

import javax.swing.*;

public class GamePanel extends JPanel implements Runnable
{
    // DEBUG
    private boolean debug = false;
    private final Logger log = Logger.getLogger(this.getClass().getName());

    // SCREEN SETTINGS
    public final int tileSize = Constants.tileSize; //48 x 48

    public final int maxScreenCols;
    public final int maxScreenRows;
    public final int screenWidth; // 40*48 = 1920
    public final int screenHeight; // 22*48 = 1056

    // GAME LOADING
    private boolean loading = false;
    private boolean initClasses = false;
    private int loadCount = 0;
    private int loadBar = 0;
    private final int maxLoadBar = 10;

    // STATES OF LOADING
    private boolean CLASSES_INIT = false;
    private boolean CONFIG_LOAD = false;
    private boolean ASSETS_SET = false;
    

    //World Settings  // MY SCREEN 1920 X 1080
    public final int worldWidth = tileSize * Constants.MAX_WORLD_COL;
    public final int worldHeight = tileSize * Constants.MAX_WORLD_ROW;

    private final int maxMap = Constants.MAX_MAP;
    private int currentMapNum = Constants.DEFAULT_MAP;

    // SYSTEM
    public final KeyHandler keyH;
    public final MouseInputs mouseInputs;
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
    public CollisionDetector cDetector;
    public EnvironmentManager eManager;

    // ENTITY AND OBJECTS
    public Player player;
    public Entity[][] npc = new Entity[maxMap][5];
    public Entity[][] obj = new Entity[maxMap][20];
    public Entity[][] monster = new Entity[maxMap][10];
    public Entity[][] build = new Entity[maxMap][20];
    public Entity[][] animal = new Entity[maxMap][10];
    public InteractiveTile[][] iTile = new InteractiveTile[maxMap][10];
    public Entity[][] projectile = new Entity[maxMap][20];
    public Entity[][] drop = new Entity[maxMap][20];
    public ArrayList<Entity> particleList = new ArrayList<>();
    // public ArrayList<Entity> projectileList = new ArrayList<>();
    public ArrayList<Entity> entityList = new ArrayList<Entity>();
    
    // GAME STATE
    public int gameState;

    // DAY OR NIGHT TIME
    public int currentMode = Constants.DAY_MODE;

    public int maxWorldRow = Constants.MAX_WORLD_ROW;
    public int maxWorldCol = Constants.MAX_WORLD_COL;

    public GamePanel(KeyHandler keyH, int frameWidth, int frameHeight) {
        maxScreenCols = Calculate.getPossibleCol(frameWidth);
        maxScreenRows = Calculate.getPossibleRow(frameHeight);

        this.keyH = keyH;
        this.addKeyListener(keyH);
        keyH.setValue(this);

        mouseInputs = new MouseInputs(this);
        this.addMouseListener(mouseInputs);
        this.addMouseMotionListener(mouseInputs);

        screenWidth = maxScreenCols * tileSize;
        screenHeight = maxScreenRows * tileSize;

        this.setLayout(null);
        this.setBounds(Constants.EXTRA_X, Constants.EXTRA_Y, screenWidth, screenHeight);
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);

        gameState = Constants.loadingState;

        // SYSTEM CLASSES INITIALIZATION
        ui = new UI(this);
    }

    public void initiateClasses() {
        switch (loadCount) {
            case 0 -> player = new Player(this, keyH);
            case 1 -> se = new Sound();
            case 2 -> music = new Sound();
            case 3 -> config = new Config(this);
            case 4 -> tileM = new TileManager(this);
            case 5 -> pFinder = new PathFinder(this);
            case 6 -> aSetter = new AssetSetter(this);
            case 7 -> eHandler = new EventHandler(this);
            case 8 -> cChecker = new CollisionChecker(this);
            case 9 -> cDetector = new CollisionDetector(this);
            case 10 -> eManager = new EnvironmentManager(this);
        }

        loadCount++;
        if (loadCount > maxLoadBar) {
            CLASSES_INIT = true;
            loading = false;
            gameState = Constants.titleState;
        }
    }
    private void setAssets() {
        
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
        log.log(Level.INFO, "Game Starts: "+System.currentTimeMillis());
        while (!loading) {
            updateLoadingScreen();
            repaint();
        }

        double drawInterval = (double) 1000000000 / Constants.FPS;
        double nextDrawTime = System.nanoTime() + drawInterval;
        log.log(Level.INFO, "Game loop starts: "+System.currentTimeMillis());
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
            } catch (InterruptedException e) {
                log.log(Level.WARNING, "Game run error"+e.getMessage());
            }
        }
    }
    private void update()
    {
        // TITLE STATE
        if(gameState == Constants.titleState) {
            // NOTHING TO DO
        }
        // PLAY STATE
        else if(gameState == Constants.playState) {

            // PLAYER
            player.update();

            int maxLen  = Calculate.getMaxInt(
                            npc[0].length, 
                            animal[0].length, 
                            drop[0].length, 
                            monster[0].length, 
                            projectile[currentMapNum].length, 
                            iTile[currentMapNum].length
                        );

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
                        if(drop[currentMapNum][i].alive && !drop[currentMapNum][i].dying) {
                            drop[currentMapNum][i].update();
                        }
                        else if(!drop[currentMapNum][i].alive) {
                            drop[currentMapNum][i] = null;
                        }
                    }
                }

                // UPDATE MONSTER
                if(i < monster[currentMapNum].length) {
                    if(monster[currentMapNum][i] != null) {
                        if(monster[currentMapNum][i].alive && !monster[currentMapNum][i].dying) {
                            monster[currentMapNum][i].update();
                        }
                        if(!monster[currentMapNum][i].alive) {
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
                    if(projectile[currentMapNum][i] != null && !projectile[currentMapNum][i].alive) {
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
                if (!p.alive) {
                    iter.remove();  // Remove particleList from the list when it's no longer alive
                }
            }
        }
        
        // PAUSE STATE
        else if(gameState == Constants.pauseState) {
            // NOTHING
        }
    }

    @Override
    public void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D)g;

        g2.setColor(Color.DARK_GRAY);
        g2.fillRect(0, 0, getWidth(), getHeight());

        if(gameState == Constants.titleState) {
            ui.draw(g2);
        }
        else if(gameState > Constants.titleState) {
            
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
            entityList.sort(new Comparator<Entity>() {
                @Override
                public int compare(Entity e1, Entity e2) {
                    // this is the best choice
                    return Integer.compare(e1.worldY + e1.solidArea.y, e2.worldY + e2.solidArea.y);
                }
            });

            // DRAW ALL ENTITIES
            for (Entity entity : entityList) {
                entity.draw(g2);
            }
            // CLEAR ENTITY LIST
            entityList.clear();

            // Night MODE
            if(currentMode == Constants.NIGHT_MODE) {
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
                g2.setColor(Color.BLACK);
                g2.fillRect(0, 0, screenWidth, screenHeight);
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
            }

            // DRAW ENVIRONMENT MANAGER
             eManager.draw(g2);
            // DAR GAME UI
            ui.draw(g2);
        }
        else if(gameState == Constants.loadingState) {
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

        if(!CLASSES_INIT) {
            initiateClasses();
        }
        else if(!CONFIG_LOAD) {
            config.loadConfig();
            CONFIG_LOAD = true;
            loadCount++;
        }
        else if(!ASSETS_SET) {
            this.setAssets();
            ASSETS_SET = true;
            loadCount++;
        }

        if(CLASSES_INIT && CONFIG_LOAD && ASSETS_SET) {
            loading = true;
            log.log(Level.INFO, "Game Resource loading completed: "+System.currentTimeMillis());
        }
    }

    public void setCurrentMapNum(int mapNum) {
        this.currentMapNum = mapNum;
    }
    public int getCurrentMapNum() {
        return this.currentMapNum;
    }
    public int getMaxWorldCol() {
        return this.maxWorldCol;
    }

    public void toggleDebug() {
        debug = !debug;
    }

    public int getMaxWorldRow() {
        return this.maxWorldRow;
    }

    public void setMaxWorldCol(int maxCol) {
        this.maxWorldCol = maxCol;
    }

    public void setMaxWorldRow(int maxRow) {
        this.maxWorldRow = maxRow;
    }

    public boolean isDebugOn() {
        return this.debug;
    }

    public int getLoadCount() {
        return this.loadCount;
    }

    public int getMaxLoadBar() {
        return maxLoadBar;
    }

    public int getLoadBar() {
        return loadBar;
    }

    public void setLoadBar(int loadBar) {
        this.loadBar = loadBar;
    }

    public boolean isInitClasses() {
        return initClasses;
    }

    public void setInitClasses(boolean initClasses) {
        this.initClasses = initClasses;
    }

    public int getMaxMap() {
        return this.maxMap;
    }
}
