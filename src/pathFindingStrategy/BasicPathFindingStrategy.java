package src.pathFindingStrategy;

import src.entity.Entity;

import java.awt.*;
import java.util.List;

import static src.utilz.enums.EntityDirection.*;

public class BasicPathFindingStrategy implements PathFindingStrategy {

    private final Entity entity;
    private int goalCol = 0;
    private int goalRow = 0;

    public BasicPathFindingStrategy(Entity entity) {
        this.entity = entity;
    }

    @Override
    public List<Node> getPath() {
        return List.of();
    }

    @Override
    public void searchPath(Entity entity, int goalCol, int goalRow) {
//        if (entity.getCol() == goalCol && entity.getRow() == goalRow) {
//            entity.onPath = false;
//        }
//        if (entity.getCol() > goalCol) {
//            entity.direction = LEFT;
//        }
//        else if (entity.getRow() > goalRow) {
//            entity.direction = UP;
//        }
//        else if (entity.getCol() < goalCol) {
//            entity.direction = RIGHT;
//        }
//        else if (entity.getRow() < goalRow) {
//            entity.direction = DOWN;
//        }
        this.goalCol = goalCol;
        this.goalRow = goalRow;
    }

    @Override
    public void followPath() {
        if (entity.getCol() == goalCol && entity.getRow() == goalRow) {
            entity.onPath = false;
            return;
        }

        int colDiff = entity.getCol() - goalCol;
        int rowDiff = entity.getRow() - goalRow;

        if (Math.abs(colDiff) > Math.abs(rowDiff)) {
            if (colDiff > 0) {
                entity.direction = LEFT;
            } else {
                entity.direction = RIGHT;
            }
        } else {
            if (rowDiff > 0) {
                entity.direction = UP;
            } else {
                entity.direction = DOWN;
            }
        }
    }

    @Override
    public void drawPath(Graphics2D g2) {

    }
}
