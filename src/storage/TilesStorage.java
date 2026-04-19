package src.storage;

import src.utilz.UtilityTool;
import src.resource.paths.SpritePath;
import src.utilz.GameConstant;

import java.awt.image.BufferedImage;

public interface TilesStorage {

    BufferedImage[] WORLD_SHEET = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.Tiles.open_world_tile_sheet,
                    16, 16,
                    GameConstant.TILE_SIZE, GameConstant.TILE_SIZE
            );

    BufferedImage[] DUNGEON_SHEET = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.Tiles.dungeon_tile_sheet,
                    16, 16,
                    GameConstant.TILE_SIZE, GameConstant.TILE_SIZE
            );

    BufferedImage[] VILLAGE_SHEET = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.Tiles.village_tile_sheet,
                    16, 16,
                    GameConstant.TILE_SIZE, GameConstant.TILE_SIZE
            );
}
