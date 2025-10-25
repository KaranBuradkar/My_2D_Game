package src.strategy.pathFindingStrategy;

import src.entity.Entity;

import java.awt.*;
import java.util.List;

public interface PathFindingStrategy {
    List<Node> getPath();
    void searchPath(Entity entity, int goalCol, int goalRow);
    void followPath();

    void drawPath(Graphics2D g2);
}
