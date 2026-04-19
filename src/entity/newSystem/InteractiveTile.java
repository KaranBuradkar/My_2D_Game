package src.entity.newSystem;

import src.entity.Entity;
import src.main.GamePanel;
import src.utilz.GameConstant;

public abstract class InteractiveTile extends Entity implements Cloneable {

    protected InteractiveTileModel model;
    protected boolean destructible;

    public InteractiveTile(GamePanel gp, int col, int row) {
        super(gp);
        this.worldX = GameConstant.TILE_SIZE * col;
        this.worldY = GameConstant.TILE_SIZE * row;
    }

    public abstract InteractiveTile cloneEntity(int col, int row);

    public void setModel(InteractiveTileModel model) {
        this.model = model;
    }

    public InteractiveTileModel getModel() {
        return model;
    }

    public InteractiveTile getDestroyedForm() {
        return null;
    }

    public boolean isDestructible() {
        return destructible;
    }
}
