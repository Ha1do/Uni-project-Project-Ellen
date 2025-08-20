package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Action;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;

public class Move<A extends Movable & Actor> implements Action<A> {
    private A actor;
    private Direction direction;
    private float duration;
    private float elapsedTime;
    private boolean firstExecution;
    private boolean done;

    public Move(Direction direction, float duration) {
        this.direction = direction;
        this.duration = duration;
        this.elapsedTime = 0;
        this.firstExecution = true;
        this.done = false;
    }

    @Override
    public A getActor() {
        return this.actor;
    }

    @Override
    public void setActor(A actor) {
        if (actor == null) return;
        this.actor = actor;
    }

    @Override
    public boolean isDone() {
        return this.done;
    }

    @Override
    public void execute(float deltaTime) {
        if (actor == null || done) return;

        if (firstExecution) {
            actor.startedMoving(direction);
            firstExecution = false;
        }

        Scene scene = actor.getScene();
        if (scene == null) return;

        int speed = actor.getSpeed();
        int newX = actor.getPosX() + direction.getDx() * speed;
        int newY = actor.getPosY() + direction.getDy() * speed;

        actor.setPosition(newX, newY);
        if (scene.getMap().intersectsWithWall(actor)) {
            actor.setPosition(actor.getPosX() - direction.getDx() * speed, actor.getPosY() - direction.getDy() * speed);
            actor.collidedWithWall();
            stop();
        } else {
            actor.checkCollisionWithAlive();
            if (done) return;
        }

        elapsedTime += deltaTime;
        if (elapsedTime >= duration) {
            stop();
        }
    }



    @Override
    public void reset() {
        this.elapsedTime = 0;
        this.firstExecution = true;
        this.done = false;
    }

    public void stop() {
        this.done = true;
        actor.stoppedMoving();
    }
}
