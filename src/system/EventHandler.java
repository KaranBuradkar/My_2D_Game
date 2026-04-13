package src.main;

import src.utilz.enums.GameMap;
import src.utilz.enums.GameState;

import java.awt.*;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;

public class EventHandler {
    private final GamePanel gp;
    private final Map<GameMap, ArrayList<Event>> events;

    private int previousEventX, previousEventY;
    private boolean canTouchEvent = true;

    public EventHandler(GamePanel gp) {
        this.gp = gp;

        events = new EnumMap<>(GameMap.class);
        for (GameMap map : GameMap.values()) {
            events.put(map, new ArrayList<>());
        }
    }

    public void checkEvent() {

        // CHECK IF YHE PLAYER CHARACTER IS MORE THAN 1 TILE AWAY FROM THE LAST EVENT
        int xDistance = Math.abs(gp.player.getWorldX() - previousEventX);
        int yDistance = Math.abs(gp.player.getWorldY() - previousEventY);
        int distance  = Math.max(xDistance, yDistance);
        if(distance > gp.tileSize) {
            canTouchEvent = true;
        }
        if(canTouchEvent) {
            ArrayList<Event> currentEvents = events.get(gp.currentMap());
            for (Event e : currentEvents) {
                if (e.checkCondition(gp.player.getSpriteAbsolutePosition(), gp.player.direction)) {
                    beforeEvent();
                    e.triggerEvent();
                    eventDone();
                }
            }
        }
    }

    private void beforeEvent() {
        previousEventX = gp.player.getWorldX();
        previousEventY = gp.player.getWorldY();
    }

    public void eventDone() {
        previousEventX = gp.player.getWorldX();
        previousEventY = gp.player.getWorldY();
        canTouchEvent = false;
    }

    public void addEvent(GameMap map, Event event) {
        this.events.get(map).add(event);
    }

    public void damagePit(GameState gameState) {
        gp.setCurrentState(gameState);
        gp.ui.addCurrentDialogue("You fall into a pit");
        gp.player.life -= 1;

        if(gp.player.life <= 0) {
            gp.player.life = 0;
        }
        canTouchEvent = false;
    }

    public void healingPool(GameState gameState) {
        if(gp.keyH.enterPressed) {
            gp.setCurrentState(gameState);
            gp.ui.addCurrentDialogue("You drink the water.\nYour life has been recovered.");
            gp.player.life = gp.player.maxLife;
        }
    }

    public void draw(Graphics2D g2) {
        g2.setColor(Color.pink);
        Rectangle area;
        ArrayList<Event> currentEvents = events.get(gp.currentMap());
        for (Event e : currentEvents) {
            area = e.getEventArea();
            g2.fillRect(area.x - gp.player.getWorldX() + gp.player.screenX, area.y - gp.player.getWorldY() + gp.player.screenY, area.width, area.height);
        }
    }
}
