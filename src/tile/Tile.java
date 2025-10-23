package src.tile;

import java.awt.image.BufferedImage;

public record Tile(BufferedImage image, boolean collision) {

    public String toString() {
        return "collision: "+collision;
    }
}
