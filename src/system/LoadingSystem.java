package src.system;

import src.main.GamePanel;
import src.resource.paths.MapPath;
import src.storage.TxtStorage;
import src.utilz.FileLoader;

import java.awt.*;

public class LoadingSystem extends GameSystem {

    @Override
    protected void initialize(GamePanel gp) {
        FileLoader instance = FileLoader.instance();

        TxtStorage.setOpenWorldMap(instance.readMapFile(MapPath.worldMapTxt));
        TxtStorage.setDungeonMap(instance.readMapFile(MapPath.dungeonMapTxt));
        TxtStorage.setVillageMap(instance.readMapFile(MapPath.villageMapTxt));

        TxtStorage.setOpenWorldTilesCollision(instance.readCollisionFile(MapPath.open_world_tiles_collision, 70));
        TxtStorage.setDungeonTilesCollision(instance.readCollisionFile(MapPath.dungeon_tiles_collision, 30));
        TxtStorage.setVillageTilesCollision(instance.readCollisionFile(MapPath.village_tiles_collision, 194));
    }

    @Override
    protected void update() {}

    @Override
    protected void render(Graphics2D g2) {}
}
