package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Cooler extends AbstractActor implements Switchable
{
    private Reactor reactor;
    private boolean isOn;
    private final Animation fanAnimation;

    public Cooler(Reactor reactor) {
        this.reactor = reactor;
        this.isOn = false;
        this.fanAnimation = new Animation("sprites/fan.png", 32, 32, 0.2f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(fanAnimation);
        fanAnimation.pause();
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        fanAnimation.play();
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        fanAnimation.pause();
    }

    @Override
    public boolean isOn() {
        return this.isOn;
    }

    public void setReactor(Reactor reactor) {
        this.reactor = reactor;
    }

    public void coolReactor() {
        if (isOn && reactor != null) {
            reactor.decreaseTemperature(1);
        }
    }

    @Override
    public void addedToScene(Scene scene) {
        super.addedToScene(scene);
        new Loop<>(new Invoke<>(this::coolReactor)).scheduleFor(this);
    }
}
