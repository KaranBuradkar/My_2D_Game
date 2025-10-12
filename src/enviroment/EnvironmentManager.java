package src.enviroment;

import java.awt.Graphics2D;

import src.main.GamePanel;

public class EnvironmentManager extends Enviroment {

    GamePanel gp;
    Lighting lighting;

    public EnvironmentManager(GamePanel gp) {
        super(gp);
        // DEBUG
        if(gp.isDebugOn()) System.out.println("Star Load : EnvironmentManager class");
        
        this.gp = gp;

        // DEBUG
        if(gp.isDebugOn()) System.out.println("End Load : EnvironmentManager class");
    }
    public void setUp() {
        // lighting = new Lighting(gp, 700);
    }
    public void draw(Graphics2D g2) {
        // lighting.draw(g2);
    }
}
