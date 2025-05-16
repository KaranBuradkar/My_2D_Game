package main.src.tiles_interactive;

import main.src.entity.Entity;
import main.src.main.GamePanel;

public class InteractiveTile extends Entity {

    GamePanel gp;
    public boolean destructible = false;

    public InteractiveTile(GamePanel gp, int col, int row) {
        super(gp);
        this.gp = gp;
    }
    public boolean isCorrectItem(Entity entity) {
        boolean isCorrectItem = false;
        return isCorrectItem;
    }
    public InteractiveTile getDestroyedForm() {
        InteractiveTile tile = null;
        return tile;
    }
    public void update() {
          if(invincible == true) {
            invincibleCounter++;
            if(invincibleCounter > 30) {
                invincibleCounter = 0;
                invincible = false;
            }
        }
    }
}
