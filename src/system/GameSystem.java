package src.system;

import src.main.GamePanel;

import java.awt.Graphics2D;

public abstract class GameSystem {
    protected abstract void initialize(GamePanel gp);
    protected abstract void update();
    protected abstract void render(Graphics2D g2);
}
