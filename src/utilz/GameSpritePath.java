package src.utilz;

public final class GameSpritePath {

    private static final String resPath = "/res";

    public static class animal {
        public static final String chicken_walk_sprite_sheet = "/res/animals/chicken/chicken_walk";
        public static final String chicken_shadow_sprite_sheet = "/res/animals/chicken/chicken_shadow";
        public static final String chicken_eat_sprite_sheet = "/res/animals/chicken/chicken_eat";
    }

    public static final class iTile {
        public static final String prePath = resPath + "/tiles/interactive/";
    }

    public static final class Tiles {
        private static final String tilePath = "";
        public static final String open_world_tile_sheet = "/res/tiles/sheets/world_tile_sheet";
        public static final String dungeon_tile_sheet = "/res/tiles/sheets/dungeon_tiles_sheet";
    }

    public static final class Build {
        public static final String prePath = resPath + "/build/";
    }

    public static class Map {
        public static final String worldMapTxt = resPath + "/maps/worldMap000.txt";
        public static String dungeonMapTxt = resPath + "/maps/dungeonMap03.txt";
        public static String worldTileDateTxt = resPath + "/maps/worldMapData000.txt";
        public static String dungeonTileDateTxt = resPath + "/maps/dungeon_tiles_collision.txt";
        public static String defaultMap = worldMapTxt;
        public static String tilesPrePath = resPath + "/tiles/";
    }

    public static final class Objects {
        public static final String prePath = resPath + "/objects/";
        public static final String prePathBlade = resPath + "/objects/blade/";
        public static final String prePathCoin = resPath + "/objects/coin/";
        public static final String prePathFireball = resPath + "/objects/fireBall/";
        public static final String prePathTree = resPath + "/objects/tree/";
    }
    public static final class Sound {
        public static final String prePath = "res/Music/";
    }
    public static final class Monster {
        public static final String prePath = "/res/monster/";

        public static final class Slime {
            public static final String prePath = "/res/monster/slime/";
            public static final String prePathMiniRed = "/res/monster/slime/miniRedSlime/";
            public static final String prePathBlueSlime = "/res/monster/slime/blueSlime/";
            public static final String prePathGreenSlime = "/res/monster/slime/blueSlime/";
            public static final String blue_baby_slime_sprite_sheet = "/res/monster/slime/blueSlime/blue_baby_slime_sprite_sheet";
            public static final String blue_baby_slime_shadow_sprite_sheet = "/res/monster/slime/blueSlime/blue_baby_slime_shadow_sprite_sheet";
            public static final String red_slime_walk_sprite_sheet = "/res/monster/slime/miniRedSlime/red_slime_walk_sprite_sheet";
            public static final String red_slime_sprite_sheet = "/res/monster/slime/miniRedSlime/red_slime_sprite_sheet";
        }
    }
    public static final class NPC {
        public static final String prePath = "/res/npc/";

        public static final class OldMan {
            public static final String prePath = "/res/npc/NPC_Old_Man/";
        }
        public static final class Guard {
            public static final String prePath = "/res/npc/NPC_GAURD/";
        }
    }
    public static final class player {
        public static final String prePathIdeal = "/res/player/ideal/";
        public static final String player_ideal_sprite_sheet = prePathIdeal + "player_ideal_sprite_sheet";
        public static final String old_man_walk_sprite_sheet = "/res/npc/NPC_Old_Man/old_man_walk_sprite_sheet";
        public static String player_heart_sheet = "/res/objects/player_heart_sheet";

        public static final class Attack {
            public static final String prePathBlade = "";
            public static final String prePathFireball = "";
            public static final String prePathSward = "/res/player/attack/sward/";
            
        }
    }

}
