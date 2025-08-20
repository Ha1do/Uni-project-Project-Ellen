package sk.tuke.kpi.oop.game.controllers;

import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MovableController implements KeyboardListener {
    private Movable actor;
    private Map<Input.Key, Direction> keyDirectionMap;
    private Move<Movable> currentMove = null;
    private Set<Direction> pressedDirections = new HashSet<>();

    public MovableController(Movable actor) {
        this.actor = actor;
        this.keyDirectionMap = Map.ofEntries(
            Map.entry(Input.Key.UP, Direction.NORTH),
            Map.entry(Input.Key.LEFT, Direction.WEST),
            Map.entry(Input.Key.DOWN, Direction.SOUTH),
            Map.entry(Input.Key.RIGHT, Direction.EAST)
        );
    }

    @Override
    public void keyPressed(Input.Key key) {
        Direction direction = keyDirectionMap.get(key);
        if (direction != null) {
            pressedDirections.add(direction);
            updateDirection();
        }
    }

    @Override
    public void keyReleased(Input.Key key) {
        Direction direction = keyDirectionMap.get(key);
        if (direction != null) {
            pressedDirections.remove(direction);
            updateDirection();
        }
    }

    private void updateDirection() {
        Direction combinedDirection = pressedDirections.stream()
            .reduce(Direction.NONE, Direction::combine);

        if (currentMove != null && !currentMove.isDone()) {
            currentMove.stop();
        }

        if (combinedDirection != Direction.NONE) {
            currentMove = new Move<>(combinedDirection, Float.MAX_VALUE);
            currentMove.setActor(this.actor);
            currentMove.scheduleFor(this.actor);
            actor.startedMoving(combinedDirection);
        } else {
            actor.stoppedMoving();
        }
    }
}
