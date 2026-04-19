package src.system;

import src.main.GamePanel;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

public class GameSystemManager {

    private final List<GameSystem> gameSystems = new ArrayList<>();

    private Graphics2D g2;

    public void register(GameSystem system) {
        gameSystems.add(system);
    }

    public void initializeAll(GamePanel gp) {
        gameSystems.forEach(system -> system.initialize(gp));
    }

    public void update() {
        gameSystems.forEach(GameSystem::update);
    }

    public void initializeG2(Graphics2D g2) {
        this.g2 = g2;
    }

    public void render() {
        if (g2 == null) return;
        gameSystems.forEach(system -> system.render(g2));
    }
}
