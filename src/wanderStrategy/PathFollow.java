package src.wanderStrategy;

import src.pathFindingStrategy.AstarPathFindingStrategy;

public abstract class PathFollow {

    private final AstarPathFindingStrategy pathFinder;

    protected PathFollow(AstarPathFindingStrategy pathFinder) {
        this.pathFinder = pathFinder;
    }

    protected void move() {

    }

    protected final void searchPath() {

    }
}
