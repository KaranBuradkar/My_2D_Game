package src.storage;

import src.resource.UtilityTool;
import src.utilz.Constants;
import src.utilz.GameConstants;
import src.resource.paths.GameSpritePath;

import java.awt.image.BufferedImage;

public class SpriteStorage {

    public static final BufferedImage[] IDEAL_PLAYER = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.player.player_ideal_sprite_sheet,
                    16, 16,
                    Constants.tileSize, Constants.tileSize
            );

    public static final BufferedImage[] OLD_MAN_WALK = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.player.old_man_walk_sprite_sheet,
                    48, 48,
                    (Constants.tileSize/3)*4, (Constants.tileSize/3)*4
            );

    public static final BufferedImage[] HEART_IMAGES = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.player.player_heart_sheet,
                    16, 16,
                    Constants.tileSize, Constants.tileSize
            );

    public static final BufferedImage[] CHICKEN_WALK = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.animal.chicken_walk_sprite_sheet,
                    32, 32,
                    GameConstants.CHICKEN_WIDTH, GameConstants.CHICKEN_HEIGHT
            );

    public static final BufferedImage[] CHICKEN_WALK_SHADOW = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.animal.chicken_shadow_sprite_sheet,
                    32, 32,
                    GameConstants.CHICKEN_WIDTH, GameConstants.CHICKEN_HEIGHT
            );

    public static final BufferedImage[] CHICKEN_EAT = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.animal.chicken_eat_sprite_sheet,
                    32, 32,
                    GameConstants.CHICKEN_WIDTH, GameConstants.CHICKEN_HEIGHT
            );

    public static final BufferedImage[] BLUE_BABY_SLIME = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.Monster.Slime.blue_baby_slime_sprite_sheet,
                    16, 16,
                    Constants.tileSize, Constants.tileSize
            );

    public static final BufferedImage[] BLUE_BABY_SLIME_SHADOW = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.Monster.Slime.blue_baby_slime_shadow_sprite_sheet,
                    16, 16,
                    Constants.tileSize, Constants.tileSize
            );

    public static final BufferedImage[] RED_SLIME_WALK = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.Monster.Slime.red_slime_walk_sprite_sheet,
                    16, 16,
                    Constants.tileSize, Constants.tileSize
            );

    public static final BufferedImage[] RED_SLIME = UtilityTool
            .instance().readSpriteSheet(
                    GameSpritePath.Monster.Slime.red_slime_sprite_sheet,
                    16, 16,
                    Constants.tileSize, Constants.tileSize
            );
}
