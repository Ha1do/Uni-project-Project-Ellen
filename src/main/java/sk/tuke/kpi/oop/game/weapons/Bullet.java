package sk.tuke.kpi.oop.game.weapons;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.characters.Alive;
import sk.tuke.kpi.oop.game.characters.Ripley;

public class Bullet extends AbstractActor implements Fireable, Movable {
    private int speed;

    public Bullet() {
        Animation bulletAnimation = new Animation("sprites/bullet.png", 16, 16);
        setAnimation(bulletAnimation);
        this.speed = 5;
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void startedMoving(Direction direction) {
        switch (direction) {
            case EAST:
                getAnimation().setRotation(270);
                new Move<>(direction, Float.MAX_VALUE).scheduleFor(this);
                break;
            case NORTH:
                getAnimation().setRotation(0);
                new Move<>(direction, Float.MAX_VALUE).scheduleFor(this);
                break;
            case WEST:
                getAnimation().setRotation(90);
                new Move<>(direction, Float.MAX_VALUE).scheduleFor(this);
                break;
            case SOUTH:
                getAnimation().setRotation(180);
                new Move<>(direction, Float.MAX_VALUE).scheduleFor(this);
                break;
            default:
                break;
        }
    }

    @Override
    public void collidedWithWall() {
        if (getScene() != null) {
            getScene().removeActor(this);
        }
    }

    public void checkCollisionWithAlive() {
        Scene scene = this.getScene();
        if (scene == null) return;

        for (Actor otherActor : scene.getActors()) {
            if (otherActor instanceof Alive && this.intersects(otherActor) && !(otherActor instanceof Ripley) ) {

                new ActionSequence<>(
                    new Invoke<>(() -> ((Alive) otherActor).getHealth().drain(15)),
                    new Invoke<>(this::stoppedMoving),
                    new Invoke<>(() -> scene.removeActor(this))
                ).scheduleFor(this);

//                stoppedMoving();
//                scene.removeActor(this);

                int HP = ((Alive) otherActor).getHealth().getValue();
                System.out.println("HP: " + HP);
                break;
            }
        }
    }
}
