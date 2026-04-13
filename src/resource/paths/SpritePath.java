package src.resource.paths;

public final class GameSpritePath {

    public static class animal {
        public static final String chicken_walk_sprite_sheet = "/res/animals/chicken/chicken_walk";
        public static final String chicken_shadow_sprite_sheet = "/res/animals/chicken/chicken_shadow";
        public static final String chicken_eat_sprite_sheet = "/res/animals/chicken/chicken_eat";

        public static final String baby_rabbit_sprite_sheet = "/res/animals/rabbit/baby_rabbit_sprite_sheet";
    }

    public static final class iTile {
        public static final String prePath = "/res/tiles/interactive/";
    }

    public static final class Tiles {
        public static final String open_world_tile_sheet = "/res/tiles/sheets/world_tile_sheet";
        public static final String dungeon_tile_sheet = "/res/tiles/sheets/dungeon_tiles_sheet";
        public static final String village_tile_sheet = "/res/tiles/sheets/village_tile_sheet";
    }

    public static final class Build {
        public static final String prePath = "/res/build/";
    }

    public static final class Objects {
        public static final String prePath = "/res/objects/";
        public static final String prePathBlade = "/res/objects/blade/";
        public static final String prePathCoin = "/res/objects/coin/";
        public static final String prePathFireball = "/res/objects/fireBall/";
        public static final String prePathTree = "/res/objects/tree/";
        public static final String normal_shield = "/res/objects/normalShield";
        public static final String blade_threw_sheet = "/res/objects/blade/blade_threw_sheet";
        public static final String coin_sprite = "/res/objects/coin/coin_sprite";
        public static final String wooden_log = "/res/objects/wooden_log";
        public static final String tree_sprite = "/res/objects/tree_sprite";
    }
    public static final class Sound {
        public static final String prePath = "res/Music/";
    }
    public static final class Monster {
        public static final String prePath = "/res/monster/";

        public static final class Slime {
            public static final String prePath = "/res/monster/slime/";
            public static final String prePathMiniRed = "/res/monster/slime/miniRedSlime/";
            public static final String blue_baby_slime_sprite_sheet = "/res/monster/slime/blueSlime/blue_baby_slime_sprite_sheet";
            public static final String blue_baby_slime_shadow_sprite_sheet = "/res/monster/slime/blueSlime/blue_baby_slime_shadow_sprite_sheet";
            public static final String red_slime_walk_sprite_sheet = "/res/monster/slime/miniRedSlime/red_slime_walk_sprite_sheet";
            public static final String red_slime_sprite_sheet = "/res/monster/slime/miniRedSlime/red_slime_sprite_sheet";
        }
    }
    public static final class NPC {
        public static final String prePath = "/res/npc/";

        public static final class OldMan {
            public static final String prePath = "/res/npc/old_man/";
        }

        public static final class Guard {
            public static final String prePath = "/res/npc/guard/";
        }
    }
    public static final class player {
        public static final String prePathIdeal = "/res/player/ideal/";
        public static final String player_walk_sprite_sheet = prePathIdeal + "player_walk_sprite_sheet";
        public static final String old_man_walk_sprite_sheet = "/res/npc/old_man/old_man_walk_sprite_sheet";
        public static String player_heart_sheet = "/res/objects/player_heart_sheet";

        public static final class Attack {
            public static final String prePathBlade = "";
            public static final String prePathFireball = "";
            public static final String prePathSward = "/res/player/attack/sward/";
            
        }
    }

}
