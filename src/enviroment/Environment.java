package src.enviroment;

import src.main.GamePanel;

public abstract class Environment {

    protected GamePanel gp;
    public Environment(GamePanel gp) {
        this.gp = gp;
    }
}
