package src.main;

import src.utilz.Constants;
import src.utilz.enums.EntityDirection;
import src.utilz.enums.GameMap;

import java.awt.*;

import static src.utilz.enums.EntityDirection.ANY;

public abstract class Event {

    private final EntityDirection reqDirection;

    private final Rectangle eventArea;

    protected Event(int col, int row, EntityDirection reqDirection) {
        this(col, row, reqDirection, Constants.tileSize, Constants.tileSize);
    }

    protected Event(int col, int row, EntityDirection reqDirection, int width, int height) {
        this.reqDirection = reqDirection;
        this.eventArea = new Rectangle(col*Constants.tileSize, row*Constants.tileSize, width, height);
    }

    protected abstract void triggerEvent();

    boolean checkCondition(Rectangle playerArea, EntityDirection playerDir) {
        return playerArea.intersects(eventArea) && (playerDir.equals(this.reqDirection) || ANY.equals(this.reqDirection));
    }

    public Rectangle getEventArea() {
        return this.eventArea;
    }
}
