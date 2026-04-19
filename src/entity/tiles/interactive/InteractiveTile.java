package src.entity.tiles.interactive;

import src.entity.Entity;
import src.entity.object.OBJ_Chair;
import src.main.GamePanel;

public abstract class InteractiveTile extends Entity {

    public boolean destructible = false;

    public InteractiveTile(GamePanel gp, int col, int row) {
        super(gp, col, row);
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
      super.update();
    }
}
