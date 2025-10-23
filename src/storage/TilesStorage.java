package src.storage;

import src.resource.UtilityTool;
import src.utilz.Constants;
import src.utilz.GameSpritePath;

import java.awt.image.BufferedImage;

public interface TilesStorage {

    BufferedImage[] WORLD_SHEET = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.Tiles.open_world_tile_sheet,
                    16, 16,
                    Constants.tileSize, Constants.tileSize
            );

    BufferedImage[] DUNGEON_SHEET = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.Tiles.dungeon_tile_sheet,
                    16, 16,
                    Constants.tileSize, Constants.tileSize
            );


}
