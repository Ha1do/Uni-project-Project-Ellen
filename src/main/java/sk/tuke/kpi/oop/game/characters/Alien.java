package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.behaviours.Behaviour;

public class Alien extends AbstractActor implements Movable, Enemy, Alive {
    private Health health;
    private Behaviour<? super Alien> behaviour;
    private int speed;

    public Alien() {
        this(100, null);
    }

    public Alien(Behaviour<? super Alien> behaviour) {
        this(100, behaviour);
    }

    public Alien(int healthValue, Behaviour<? super Alien> behaviour) {
        Animation alienAnimation = new Animation("sprites/alien.png", 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(alienAnimation);
        this.health = new Health(healthValue, healthValue);
        this.behaviour = behaviour;
        this.speed = 1;
    }

    @Override
    public Health getHealth() {
        return health;
    }

    @Override
    public void addedToScene(Scene scene) {
        super.addedToScene(scene);
        if (behaviour != null) {
            behaviour.setUp(this);
        }
        new Loop<>(
            new Invoke<>(this::checkCollisionAndDrainHealth)
        ).scheduleFor(this);
    }

    private void checkCollisionAndDrainHealth() {
        for (Actor actor : getScene().getActors()) {
            if (actor instanceof Alive && !(actor instanceof Enemy) && this.intersects(actor)) {
                ((Alive) actor).getHealth().drain(1);
            }
        }
    }

    @Override
    public int getSpeed() {
        return speed;
    }
}
