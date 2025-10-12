package src.utilz;

public final class ResPath {

    private static final String resPath = "/res";

    public static final class iTile {
        public static final String prePath = resPath + "/tiles_interactive/";
    }

    public static final class Tiles {
        private static final String tilePath = "";
    }

    public static final class Build {
        public static final String prePath = resPath + "/build/";
    }

    public static class Map {
        public static final String worldMapTxt = resPath + "/maps/worldMap000.txt";
        public static String dungeonMapTxt = resPath + "/maps/dungeonMap03.txt";
        public static String worldTileDateTxt = resPath + "/maps/worldMapData000.txt";
        public static String dungeonTileDateTxt = resPath + "/maps/dungeonTileData03.txt";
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
        public static final String prePath = "res\\Music\\";
    }
    public static final class Monster {
        public static final String prePath = "/res/monster/";

        public static final class Slime {
            public static final String prePath = "/res/monster/slime/";
            public static final String prePathMiniRed = "/res/monster/slime/miniRedSlime/";
            public static final String prePathBlueSlime = "/res/monster/slime/blueSlime/";
            public static final String prePathGreenSlime = "/res/monster/slime/blueSlime/";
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
    public static final class PLayer {
        public static final String prepathIdeal = "/res/player/ideal/";
        public static final class Attack {
            public static final String prepathBlade = "";
            public static final String prepathFireball = "";
            public static final String prepathSward = "/res/player/attack/sward/";
            
        }
    }

}
