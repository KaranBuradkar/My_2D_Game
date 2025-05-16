package main.src.enviroment;

import java.awt.Graphics2D;

import main.src.main.GamePanel;

public class EnviromentManager extends Enviroment {

    GamePanel gp;
    Lighting lighting;

    public EnviromentManager(GamePanel gp) {
        super(gp);
        // DEBUG
        if(gp.debug) System.out.println("Star Load : EnviromentManager class");
        
        this.gp = gp;

        // DEBUG
        if(gp.debug) System.out.println("End Load : EnviromentManager class");
    }
    public void setUp() {
        // lighting = new Lighting(gp, 700);
    }
    public void draw(Graphics2D g2) {
        // lighting.draw(g2);
    }
}
