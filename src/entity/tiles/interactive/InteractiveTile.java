package src.entity.tiles.interactive;

import src.entity.Entity;
import src.main.GamePanel;

public class InteractiveTile extends Entity {

    GamePanel gp;
    public boolean destructible = false;

    public InteractiveTile(GamePanel gp, int col, int row) {
        super(gp);
        this.gp = gp;
    }

    public InteractiveTile(GamePanel gp) {
        super(gp);
    }

    public boolean isCorrectItem(Entity entity) {
        return false;
    }
    public InteractiveTile getDestroyedForm() {
        return null;
    }
    public void update() {
          if(invincible) {
            invincibleCounter++;
            if(invincibleCounter > 30) {
                invincibleCounter = 0;
                invincible = false;
            }
        }
    }
}
