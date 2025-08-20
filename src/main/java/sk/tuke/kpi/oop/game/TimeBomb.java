package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.When;

import java.util.Objects;

public class TimeBomb extends AbstractActor {
    private float time;
    private boolean activated;
    private final Animation activatedAnimation;
    private final Animation allahAnim;

    public TimeBomb(float time) {
        this.time = time;
        this.activated = false;
        Animation bombAnimation = new Animation("sprites/bomb.png");
        this.activatedAnimation = new Animation("sprites/bomb_activated.png");
        this.allahAnim = new Animation("sprites/small_explosion.png", 32, 32, 0.1f, Animation.PlayMode.ONCE);
        setAnimation(bombAnimation);
    }

    public void activate() {
        if (!activated)
        {
            activated = true;
            setAnimation(activatedAnimation);
        }

        ActionSequence<Actor> sequence = new ActionSequence<>(
            new Wait<>(time),
            new Invoke<>(this::detonate)
        );sequence.scheduleFor(this);

    }

    public boolean isActivated() {
        return activated;
    }

    protected void detonate() {
        setAnimation(allahAnim);
        new When<>(
            () -> allahAnim.getCurrentFrameIndex() == allahAnim.getFrameCount() - 1,
            new Invoke<>(() -> Objects.requireNonNull(getScene()).removeActor(this))
        ).scheduleFor(this);
    }

//    @Override
//    public void addedToScene(Scene scene) {
//        super.addedToScene(scene);
//        new Loop<>(
//            new Invoke<>(() -> {
//                if (activated) {
//                    time -= 0.1f;
//                }
//            })
//        ).scheduleFor(this);
//    }
}
