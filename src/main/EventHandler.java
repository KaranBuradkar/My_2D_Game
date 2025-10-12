package src.main;

import java.util.ArrayList;

public class EventHandler {
    private final GamePanel gp;
    private final ArrayList<Event> events;

    int previousEventX, previousEventY;
    boolean canTouchEvent = true;

    public EventHandler(GamePanel gp) {
        this.gp = gp;

        events = new ArrayList<>();
    }

    public void checkEvent() {

        // CHECK IF YHE PLAYER CHARACTER IS MORE THAN 1 TILE AWAY FROM THE LAST EVENT
        int xDistance = Math.abs(gp.player.worldX - previousEventX);
        int yDistance = Math.abs(gp.player.worldY - previousEventY);
        int distance  = Math.max(xDistance, yDistance);
        if(distance > gp.tileSize) {
            canTouchEvent = true;
        }
        if(canTouchEvent) {
            for (Event e : events) {
                if (e.checkCondition(gp.player.getAbsolutePosition(), gp.player.direction)) {
                    beforeEvent();
                    e.triggerEvent();
                    eventDone();
                }
            }
        }
    }

    private void beforeEvent() {
        previousEventX = gp.player.worldX;
        previousEventY = gp.player.worldY;
    }

    public void eventDone() {
        previousEventX = gp.player.worldX;
        previousEventY = gp.player.worldY;
        canTouchEvent = false;
    }

    public void addEvent(Event event) {
        this.events.add(event);
    }

    public void damagePit(int gameState) {
        gp.gameState = gameState;
        gp.ui.currentDialogue = "You fall into a pit";
        gp.player.life -= 1;

        if(gp.player.life <= 0) {
            gp.player.life = 0;
        }
        canTouchEvent = false;

    }
    public void healingPool(int gameState) {
        if(gp.keyH.enterPressed) {
            gp.gameState = gameState;
            gp.ui.currentDialogue = "You drink the water.\nYour life has been recovered.";
            gp.player.life = gp.player.maxLife;
        }
    }
}
