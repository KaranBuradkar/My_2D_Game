package src.storage;

import src.utilz.UtilityTool;
import src.resource.paths.SpritePath;
import src.utilz.GameConstant;
import src.utilz.SpriteConstant;

import java.awt.image.BufferedImage;

public class SpriteStorage {

    public static boolean instantiate() {
        BufferedImage[] temp;

        temp = SpriteStorage.IDEAL_PLAYER;
        temp = SpriteStorage.OLD_MAN_WALK;
        temp = SpriteStorage.HEART_IMAGES;
        temp = SpriteStorage.CHICKEN_EAT;
        temp = SpriteStorage.CHICKEN_WALK;
        temp = SpriteStorage.CHICKEN_WALK_SHADOW;
        temp = SpriteStorage.BLUE_BABY_SLIME;
        temp = SpriteStorage.BLUE_BABY_SLIME_SHADOW;
        temp = SpriteStorage.BLADE_THREW;
        temp = SpriteStorage.RED_SLIME;
        temp = SpriteStorage.RED_SLIME_WALK;
        temp = SpriteStorage.COIN;
        temp = SpriteStorage.WOODEN_LOG;
        temp = SpriteStorage.TREE;

        return temp != null;
    }

    public static final BufferedImage[] IDEAL_PLAYER = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.player.player_walk_sprite_sheet,
                    16, 16,
                    GameConstant.TILE_SIZE, GameConstant.TILE_SIZE
            );

    public static final BufferedImage[] OLD_MAN_WALK = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.player.old_man_walk_sprite_sheet,
                    48, 48,
                    (GameConstant.TILE_SIZE / 3) * 4, (GameConstant.TILE_SIZE / 3) * 4
            );

    public static final BufferedImage[] HEART_IMAGES = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.player.player_heart_sheet,
                    16, 16,
                    GameConstant.TILE_SIZE, GameConstant.TILE_SIZE
            );

    public static final BufferedImage[] CHICKEN_WALK = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.animal.chicken_walk_sprite_sheet,
                    32, 32,
                    SpriteConstant.CHICKEN_WIDTH, SpriteConstant.CHICKEN_HEIGHT
            );

    public static final BufferedImage[] CHICKEN_WALK_SHADOW = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.animal.chicken_shadow_sprite_sheet,
                    32, 32,
                    SpriteConstant.CHICKEN_WIDTH, SpriteConstant.CHICKEN_HEIGHT
            );

    public static final BufferedImage[] CHICKEN_EAT = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.animal.chicken_eat_sprite_sheet,
                    32, 32,
                    SpriteConstant.CHICKEN_WIDTH, SpriteConstant.CHICKEN_HEIGHT
            );

    public static final BufferedImage[] BLUE_BABY_SLIME = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.Monster.Slime.blue_baby_slime_sprite_sheet,
                    16, 16,
                    GameConstant.TILE_SIZE, GameConstant.TILE_SIZE
            );

    public static final BufferedImage[] BLUE_BABY_SLIME_SHADOW = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.Monster.Slime.blue_baby_slime_shadow_sprite_sheet,
                    16, 16,
                    GameConstant.TILE_SIZE, GameConstant.TILE_SIZE
            );

    public static final BufferedImage[] RED_SLIME_WALK = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.Monster.Slime.red_slime_walk_sprite_sheet,
                    16, 16,
                    GameConstant.TILE_SIZE, GameConstant.TILE_SIZE
            );

    public static final BufferedImage[] RED_SLIME = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.Monster.Slime.red_slime_sprite_sheet,
                    16, 16,
                    GameConstant.TILE_SIZE, GameConstant.TILE_SIZE
            );
    public static final BufferedImage[] BABY_RABBIT = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.animal.baby_rabbit_sprite_sheet,
                    16, 16,
                    GameConstant.TILE_SIZE, GameConstant.TILE_SIZE
            );

    public static final BufferedImage[] BLADE_THREW = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.Objects.blade_threw_sheet,
                    9, 9,
                    GameConstant.TILE_SIZE / 2, GameConstant.TILE_SIZE / 2
            );
    public static final BufferedImage[] COIN = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.Objects.coin_sprite,
                    12, 12,
                    12 * GameConstant.SCALE / 2, 12 * GameConstant.SCALE / 2
            );

    public static final BufferedImage[] WOODEN_LOG = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.Objects.wooden_log,
                    16, 16,
                    GameConstant.ORIGINAL_TILE_SIZE * (GameConstant.SCALE / 2),
                    GameConstant.ORIGINAL_TILE_SIZE * (GameConstant.SCALE / 2)
            );

    public static final BufferedImage[] TREE = UtilityTool
            .instance().readSpriteSheet(
                    SpritePath.Objects.tree_sprite,
                    16, 32,
                    GameConstant.TILE_SIZE, GameConstant.TILE_SIZE * 2
            );
}
