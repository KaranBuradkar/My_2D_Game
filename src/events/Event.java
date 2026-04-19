package src.events;

import src.utilz.GameConstant;
import src.utilz.enums.EntityDirection;

import java.awt.*;

import static src.utilz.enums.EntityDirection.ANY;

public abstract class Event {

    private final EntityDirection reqDirection;

    private final Rectangle eventArea;

    protected Event(int col, int row, EntityDirection reqDirection) {
        this(col, row, reqDirection, GameConstant.TILE_SIZE, GameConstant.TILE_SIZE);
    }

    protected Event(int col, int row, EntityDirection reqDirection, int width, int height) {
        this.reqDirection = reqDirection;
        this.eventArea = new Rectangle(col * GameConstant.TILE_SIZE, row * GameConstant.TILE_SIZE, width, height);
    }

    public abstract void triggerEvent();

    public boolean checkCondition(Rectangle playerArea, EntityDirection playerDir) {
        return playerArea.intersects(eventArea) && (playerDir.equals(this.reqDirection) || ANY.equals(this.reqDirection));
    }

    public Rectangle getEventArea() {
        return this.eventArea;
    }
}