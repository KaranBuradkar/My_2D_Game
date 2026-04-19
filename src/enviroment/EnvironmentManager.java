package src.enviroment;

import java.awt.Graphics2D;

import src.utilz.enums.GameMap;
import src.utilz.enums.GameTimeSate;
import src.main.GamePanel;

public class EnvironmentManager extends Environment {

    private Lighting lighting;

    public EnvironmentManager(GamePanel gp) {
        super(gp);
    }
    public void setUp() {
         lighting = new Lighting(gp, 700);
    }
    public void draw(Graphics2D g2) {
         if (gp.getCurrentTimeSate() == GameTimeSate.NIGHT || gp.currentMap().equals(GameMap.DUNGEON)) {
             lighting.draw(g2);
         }
    }
}
