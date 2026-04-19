package src.strategy.pathFindingStrategy;

import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;

import src.entity.Entity;
import src.main.GamePanel;
import src.utilz.GameConstant;
import src.world.TileManager;
import src.utilz.enums.GameMap;

import static src.utilz.enums.EntityDirection.*;

public class AstarPathFindingStrategy implements PathFindingStrategy{

    private final GamePanel gp;

    private final GameMap gameMap;

    private final Node[][] gridMap;

    private final List<Node> path;

    // We use a PriorityQueue for the open list to always get the node with the lowest F cost.
    private final PriorityQueue<Node> openList;
    // We use a HashSet for the closed list for fast 'contains' checks.
    private final Set<Node> closedList;
    private final Entity entity;

    Node startNode, goalNode;

    public AstarPathFindingStrategy(GamePanel gp, Entity entity, GameMap gameMap) {
        this.gp = gp;
        this.entity = entity;

        this.gameMap = gameMap;

        // *** ADD THESE LINES ***
        this.path = new CopyOnWriteArrayList<>();
        this.openList = new PriorityQueue<>();
        this.closedList = new HashSet<>();

        int[][] map = gp.worldMap.getAllMaps().get(gameMap);
        gridMap = new Node[map.length][map[0].length];
        initNodes();
    }

    private void initNodes() {

        TileManager.Tile[] tiles = gp.tileM.getTile().get(gameMap);
        int[][] map = gp.worldMap.getAllMaps().get(gameMap);

        for (int col = 0; col < gridMap.length; col++) {
            for (int row = 0; row < gridMap[0].length; row++) {
                gridMap[col][row] = new Node(col, row);
                gridMap[col][row].isWall = tiles[map[col][row]] != null && tiles[map[col][row]].collision();
            }
        }
    }

    private void resetPreviousData() {

        // reset previous path
        path.clear();

        // reset previous node visiting data
        openList.clear();
        closedList.clear();

        // reset nodes
        for (Node[] nodes : gridMap) {
            for (int row = 0; row < gridMap[0].length; row++) {
                nodes[row].reset();
            }
        }
    }

    @Override
    public void searchPath(Entity entity, int goalCol, int goalRow) {
        // Validate Target Node
        if (!gp.isValidCoordinate(goalCol, goalRow)) {
            return;
        }
        // Validate start node
        int startCol = (entity.getWorldX() + entity.solidArea.x + (entity.solidArea.width/2)) / GameConstant.TILE_SIZE;
        int startRow = (entity.getWorldY() + entity.solidArea.y + (entity.solidArea.height/2)) / GameConstant.TILE_SIZE;
        if (!gp.isValidCoordinate(startCol, startRow)) {
            return;
        }

        // data reset
        resetPreviousData();
        precomputeObstacles(entity); // <-- Add this cal

        // init start and target
        startNode = gridMap[startCol][startRow];
        goalNode = gridMap[goalCol][goalRow];

        openList.add(startNode);
        startNode.g = 0;
        startNode.h = calculateHeuristic(startNode);
        startNode.f = startNode.g + startNode.h;

        while (!openList.isEmpty()) {

            // Pop least f_cost node
            Node current = openList.poll();
            closedList.add(current);

            // return if it is goal
            if (current.equals(goalNode)) {
                trackThePath(current);
                return;
            }

            double tentativeG = current.g + 1;

            for (Node neighbor: getNeighbors(current)) {
                if (neighbor.isWall || closedList.contains(neighbor) || neighbor.isObstacle) {
                    continue;
                }

                if (tentativeG < neighbor.g) {
                    neighbor.parent = current;
                    neighbor.g = tentativeG;
                    neighbor.h = calculateHeuristic(neighbor);
                    neighbor.f = neighbor.g + neighbor.h;

                    // Add to open list if it's not already there
                    if (!openList.contains(neighbor)) {
                        openList.add(neighbor);
                    }
                }
            }

        }
    }

    // This is your haveObstacle logic, but applied ONCE to the whole grid
    private void precomputeObstacles(Entity entity) {
        GameMap currentMap = gp.currentMap();

        for (var tile : gp.iTile.get(currentMap)) {
            if (tile != null && tile.isDestructible()) {
                gridMap[tile.getCol()][tile.getRow()].isObstacle = true;
            }
        }
        for (var obj : gp.obj.get(currentMap)) {
            if (obj != null && obj.collision) {
                gridMap[obj.getCol()][obj.getRow()].isObstacle = true;
            }
        }
        for (var b : gp.build.get(currentMap)) {
            if (b != null && b.collision) {
                gridMap[b.getCol()][b.getRow()].isObstacle = true;
            }
        }
        for (var animal : gp.animal.get(currentMap)) {
            // Add check to not block on the entity doing the searching
            if (animal != null && animal != entity && animal.alive) {
                gridMap[animal.getCol()][animal.getRow()].isObstacle = true;
            }
        }
        for (var npc : gp.npc.get(currentMap)) {
            if (npc != null) {
                gridMap[npc.getCol()][npc.getRow()].isObstacle = true;
            }
        }
    }

    @Override
    public void followPath() {
        if (path.isEmpty()) {
            entity.onPath = false;
            return;
        }

        Node nextNode = path.get(0);

        // 1. Get target left, right, top, bottom
//        int targetLeftX = nextNode.col * GameConstant.TILE_SIZE;
//        int targetRightX = nextNode.col * GameConstant.TILE_SIZE + GameConstant.TILE_SIZE;
//        int targetTopY = nextNode.row * GameConstant.TILE_SIZE;
//        int targetBottomY = nextNode.row * GameConstant.TILE_SIZE + GameConstant.TILE_SIZE;
//        // 2. Get entity left, right, top, bottom
//        int entityLeftX = entity.getWorldX() + entity.solidArea.x;
//        int entityRightX = entity.getWorldX() + entity.solidArea.x + entity.solidArea.width;
//        int entityTopY = entity.getWorldY() + entity.solidArea.x;
//        int entityBottomY = entity.getWorldY() + entity.solidArea.x + entity.solidArea.height;

        // 3. direct base x, y check
//        switch (entity.direction) {
//            case UP -> {
//                if (targetBottomY > entityBottomY) {
//                    path.remove(0);
//                    if (path.isEmpty()) {
//                        entity.onPath = false; // Path is complete
//                    }
//                    return; // Stop for this frame; new direction will be set next frame
//                }
//            }
//            case DOWN -> {
//                if (targetTopY < entityTopY) {
//                    path.remove(0);
//                    if (path.isEmpty()) {
//                        entity.onPath = false; // Path is complete
//                    }
//                    return; // Stop for this frame; new direction will be set next frame
//                }
//            }
//            case LEFT -> {
//                if (targetRightX > entityRightX) {
//                    path.remove(0);
//                    if (path.isEmpty()) {
//                        entity.onPath = false; // Path is complete
//                    }
//                    return; // Stop for this frame; new direction will be set next frame
//                }
//            }
//            case RIGHT -> {
//                if (targetLeftX < entityLeftX) {
//                    path.remove(0);
//                    if (path.isEmpty()) {
//                        entity.onPath = false; // Path is complete
//                    }
//                    return; // Stop for this frame; new direction will be set next frame
//                }
//            }
//        }

        // 1. Get Target Node's center pixel coordinates
        int targetWorldX = nextNode.col * GameConstant.TILE_SIZE + (GameConstant.TILE_SIZE / 2);
        int targetWorldY = nextNode.row * GameConstant.TILE_SIZE + (GameConstant.TILE_SIZE / 2);

        // 2. Get Entity's center pixel coordinates
        int entityWorldX = entity.getWorldX() + entity.solidArea.x + (entity.solidArea.width / 2);
        int entityWorldY = entity.getWorldY() + entity.solidArea.y + (entity.solidArea.height / 2);

        // 3. Check for arrival at the node's center
        // We check if the entity's center is within one 'speed' step of the target's center.
        if (Math.abs(entityWorldX - targetWorldX) < entity.speed &&
                Math.abs(entityWorldY - targetWorldY) < entity.speed) {

            switch (entity.direction) {
                case LEFT -> {
                    int targetRightX = (nextNode.col + 1) * GameConstant.TILE_SIZE;
                    int entityX = entity.getWorldX() + entity.solidArea.width;

                    if (targetRightX > entityX) {
                        path.remove(0); // Reached the node, remove it
                        if (path.isEmpty()) {
                            entity.onPath = false; // Path is complete
                        }
                        gp.ui.addMessage("TAKE Left");
                        return; // Stop for this frame; new direction will be set next frame
                    }
                }
                case RIGHT -> {
                    int targetLeftX = (nextNode.col) * GameConstant.TILE_SIZE;
                    int entityX = entity.getWorldX();

                    if (targetLeftX < entityX) {
                        path.remove(0); // Reached the node, remove it
                        if (path.isEmpty()) {
                            entity.onPath = false; // Path is complete
                        }
                        gp.ui.addMessage("TAKE Right");
                        return; // Stop for this frame; new direction will be set next frame
                    }
                }
            }

            path.remove(0); // Reached the node, remove it
            if (path.isEmpty()) {
                entity.onPath = false; // Path is complete
            }
            return; // Stop for this frame; new direction will be set next frame
        }

        // 4. Set direction to move toward the target's center
        int xDiff = entityWorldX - targetWorldX;
        int yDiff = entityWorldY - targetWorldY;

        // Prioritize the axis with the greater distance for more direct movement
        if (Math.abs(xDiff) > Math.abs(yDiff)) {
            if (xDiff > 0) {
                entity.direction = LEFT;
            } else {
                entity.direction = RIGHT;
            }
        } else {
            if (yDiff > 0) {
                entity.direction = UP;
            } else {
                entity.direction = DOWN;
            }
        }
    }

    @Override
    public void drawPath(Graphics2D g2) {
        g2.setColor(Color.red);
        for (Node n : path) {
            int nx = n.col * GameConstant.TILE_SIZE - gp.player.getWorldX() + gp.player.screenX;
            int ny = n.row * GameConstant.TILE_SIZE - gp.player.getWorldY() + gp.player.screenY;
            g2.fillOval(nx, ny, GameConstant.TILE_SIZE, GameConstant.TILE_SIZE);
        }
    }

    private List<Node> getNeighbors(Node current) {
        ArrayList<Node> neighbours = new ArrayList<>();

        int[] dCol = {0, 0, -1, 1};
        int[] dRow = {-1, 1, 0, 0};

        for (int i = 0; i < 4; i++) {

            int col = current.col + dCol[i];
            int row = current.row + dRow[i];

            if (gp.isValidCoordinate(col, row)) {
                neighbours.add(gridMap[col][row]);
            }
        }
        return neighbours;
    }

    /**
     * Calculates the H and F costs for a given node.
     * G cost is calculated dynamically in the search.
     * @param node The node to calculate costs for.
     */
    // Heuristic function (Manhattan distance)
    private double calculateHeuristic(Node node) {
        return Math.abs(goalNode.row - node.row) + Math.abs(goalNode.col - node.col);
    }

    /**
     * Backtracks from the goal node to the start node to build the final path.
     */
    private void trackThePath(Node node) {
        Node current = node;
        while (current != startNode) {
            path.add(current);
            current = current.parent;
        }
        // The path is built backwards, so we reverse it to get the correct order
        Collections.reverse(path);
    }

    public List<Node> getPath() {
        if(path.isEmpty())
            return List.of(new Node(entity.getCol(), entity.getRow()));

        return this.path;
    }
}
