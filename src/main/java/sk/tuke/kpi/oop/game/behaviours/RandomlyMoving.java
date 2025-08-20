package sk.tuke.kpi.oop.game.behaviours;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.Direction;

import java.util.Random;

public class RandomlyMoving<A extends Movable & Actor> implements Behaviour<Movable> {
    private static final int MAX_MOVEMENTS = 10; // Limit the number of movements
    private int movementCount = 0;

    @Override
    public void setUp(Movable actor) {
        if (actor == null) return;

        Random random = new Random();
        new Loop<>(
            new Invoke<>(() -> {
                if (movementCount >= MAX_MOVEMENTS) return; // Stop after max movements
                int directionIndex = random.nextInt(Direction.values().length - 1);
                Direction direction = Direction.values()[directionIndex];
                int duration = random.nextInt(2) + 1; // Reduce the maximum duration
                new Move<>(direction, duration).scheduleFor(actor);
                movementCount++;
            })
        ).scheduleFor(actor);
    }
}
