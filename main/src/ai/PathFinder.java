package main.src.ai;

import java.util.ArrayList;

import main.src.entity.Entity;
import main.src.main.GamePanel;

public class PathFinder {
    GamePanel gp;
    Node[][] node;
    ArrayList<Node> openList = new ArrayList<>();
    public ArrayList<Node> pathList = new ArrayList<>();
    Node startNode, goalNode, currentNode;
    boolean goalReached = false;
    int step = 0;

    public PathFinder(GamePanel gp) {
        // DEBUG
        if(gp.debug) System.out.println("Star Load : PathFinder class at "+ System.currentTimeMillis()/1000);

        this.gp = gp;
        node = new Node[gp.maxWorldCol][gp.maxWorldRow];
        initNodes();
        
        // DEBUG
        if(gp.debug) System.out.println("End Load : PathFinder class at "+ System.currentTimeMillis()/1000);
    }
    public void initNodes() {
        node = new Node[gp.maxWorldCol][gp.maxWorldRow];
        int col = 0;
        int row = 0;
        while(col < gp.maxWorldCol && row < gp.maxWorldRow) {

            if (col < gp.maxWorldCol && row < gp.maxWorldRow) {
                node[col][row] = new Node(col, row); // safe access

                col++;
                if(col == gp.maxWorldCol) {
                    col = 0;
                    row++;
                }
            } else {
                System.out.println("Out of bounds! col=" + col + " row=" + row);
            }
        }
    }
    public void resetNodes() {
        int col = 0;
        int row = 0;
        while(col < gp.maxWorldCol && row < gp.maxWorldRow) {
            if (node[col][row] != null) {
                // RESET NODE -> open, checked, and solid
                node[col][row].open = false;
                node[col][row].checked = false;
                node[col][row].solid = false;       

                col++;
                if(col == gp.maxWorldCol) {
                    col = 0;
                    row++;
                }
            } else {
                System.out.println("Out of bounds! col=" + col + " row=" + row);
            }
        }

        // RESET OTHER SETTINGS
        openList.clear();
        pathList.clear();
        goalReached = false;
        step = 0;
    }
    // THIS METHOD ADD NODES SOLID OR NOT AND ASSIGN ALL NODE THIR fCost, hCost, gCost.
    public void setNodes(int startCol, int startRow, int goalCol, int goalRow, Entity entity) {
        resetNodes();

        if(startCol >= 0 && startCol < gp.maxWorldCol && startRow >= 0 && startRow < gp.maxWorldRow
        && goalCol >= 0 && goalCol < gp.maxWorldCol && goalRow >= 0 && goalRow < gp.maxWorldRow) {

            // SET START AND GOAL NODE
            if(node[startCol][startRow] != null && node[goalCol][goalRow] != null) {
                startNode = node[startCol][startRow];
                currentNode = startNode;
                goalNode = node[goalCol][goalRow];
                openList.add(currentNode);
            }
            else {
                System.out.println("Error : node is null at col "+startCol+" and row "+startRow);
            }

            int col = 0;
            int row = 0;
            while(col < gp.maxWorldCol && row < gp.maxWorldRow) {

                // set SOLID NODE
                // CHECK TILE
                int tileNum = gp.tileM.mapTileNum[gp.currentMapNum][col][row];
                if (gp.tileM.tile[gp.currentMapNum][tileNum] != null && gp.tileM.tile[gp.currentMapNum][tileNum].collision == true) {
                    node[col][row].solid = true;
                }

                int itCol = 0, itRow = 0;
                // CHECK INTERACTIVE TILES
                for(int i = 0; i < gp.iTile[gp.currentMapNum].length; i++) {
                    if(gp.iTile[gp.currentMapNum][i] != null && gp.iTile[gp.currentMapNum][i].destructible == true) {
                        itCol = gp.iTile[gp.currentMapNum][i].worldX/gp.tileSize;
                        itRow = gp.iTile[gp.currentMapNum][i].worldY/gp.tileSize;
                        if(itCol < gp.maxWorldCol && itRow < gp.maxWorldRow) {
                            node[itCol][itRow].solid = true;
                        } else System.out.println("Error : build position col or row out of bound for iTile["+i+"]");
                    }
                }

                // CHECK OBJ
                for(int i=0; i < gp.obj[gp.currentMapNum].length; i++) {
                    if(gp.obj[gp.currentMapNum][i] != null && gp.obj[gp.currentMapNum][i].collision == true) {
                        itCol = gp.obj[gp.currentMapNum][i].worldX/gp.tileSize;
                        itRow = gp.obj[gp.currentMapNum][i].worldY/gp.tileSize;
                        if(itCol < gp.maxWorldCol && itRow < gp.maxWorldRow) {
                            node[itCol][itRow].solid = true;
                        } else System.out.println("Error : build position col or row out of bound for obj["+i+"]");
                    }
                }

                // CHECK BUILD 
                for(int i=0; i < gp.build[gp.currentMapNum].length; i++) {
                    if(gp.build[gp.currentMapNum][i] != null) {
                        itCol = gp.build[gp.currentMapNum][i].worldX/gp.tileSize;
                        itRow = gp.build[gp.currentMapNum][i].worldY/gp.tileSize;
                        if(itCol < gp.maxWorldCol && itRow < gp.maxWorldRow) {
                            node[itCol][itRow].solid = true;
                        } else System.out.println("Error : build position col or row out of bound for build["+i+"]");
                    }
                }

                // SET COST
                getCost(node[col][row]);

                col++;
                if(col == gp.maxWorldCol) {
                    col = 0;
                    row++;
                }
            }

        }
    }
    public void getCost(Node node) {

        // G COST
        int xDistance = Math.abs(node.col - startNode.col);
        int yDistance = Math.abs(node.row - startNode.row);
        node.gCost = xDistance + yDistance;

        // H COST
        xDistance = Math.abs(node.col - goalNode.col);
        yDistance = Math.abs(node.row - goalNode.row);
        node.hCost = xDistance + yDistance;

        // F COST
        node.fCost = node.gCost + node.hCost;
    }
    public boolean search() {
        while (goalReached == false && step < 100) {
            int col = currentNode.col;
            int row = currentNode.row;

            // CHECKED THE CURRENT NODE
            currentNode.checked = true;
            openList.remove(currentNode);

            // OPEN THE UP NODE
            if(row -1 >= 0) {
                openNode(node[col][row-1]);
            }
            if(col -1 >= 0) {
                openNode(node[col-1][row]);
            }
            if(row +1  < gp.maxWorldRow) {
                openNode(node[col][row+1]);
            }
            if(col +1  < gp.maxWorldCol) {
                openNode(node[col+1][row]);
            }

            // OPEN THE UP NODE
            if(row +1 < gp.maxWorldRow && col +1 < gp.maxWorldCol) {
                if(node[col+1][row].solid == false || node[col][row+1].solid == false) {
                    openNode(node[col+1][row+1]);
                }
            }
            if(row +1 < gp.maxWorldRow && col - 1 >= 0) {
                if(node[col-1][row].solid == false || node[col][row+1].solid == false) {
                    openNode(node[col-1][row+1]);
                }
            }
            if(row -1 >= 0 && col +1 >= 0) {
                if(node[col+1][row].solid == false || node[col][row-1].solid == false) {
                    openNode(node[col+1][row-1]);
                }
            }
            if(row -1 >= 0 && col -1 >= 0) {
                if(node[col-1][row].solid == false || node[col][row-1].solid == false) {
                    openNode(node[col-1][row-1]);
                }
            }

            // FIND THE BEST NODE
            int bestNodeIndex = 0;
            int bestNodeCost = 999;

            for(int i = 0; i < openList.size(); i++) {
                // CHECKED IF THIS F IS BETTER
                if(openList.get(i).fCost < bestNodeCost) {
                    bestNodeCost = openList.get(i).fCost;
                    bestNodeIndex = i;
                }
                // IF F COST IS EQUAL , CHECK THE G COST
                else if(openList.get(i).fCost == bestNodeCost) {
                    if(openList.get(i).gCost < openList.get(bestNodeIndex).gCost) {
                        bestNodeIndex = i;
                    }
                }
            }

            // IF THERE IS NO NODE IS THE OPENLIST, END THE LOOP
            if(openList.size() == 0) {
                break;
            }

            // AFTER THE LOOP, openList[BestNodeIndex] IS THE NEXT STEP (= currentNode)
            currentNode = openList.get(bestNodeIndex);

            if(currentNode == goalNode) {
                goalReached = true;
                trackThePath();
            }
            step++;
        }

        return goalReached;
    }

    public void openNode(Node node) {
        // TO CHECK THIS NODE IS NOT OPENED BEFORE, NODE NOT CHECKED, NOT SOLID
        if(node.open == false && node.checked == false && node.solid == false) {
            node.open = true;
            node.parent = currentNode;
            openList.add(node);
        }
    }
    public void trackThePath() {

        Node current = goalNode;

        while (current != startNode) {
            
            pathList.add(0, current);
            current = current.parent;
        }
    }
}
