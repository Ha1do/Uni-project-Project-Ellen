package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Computer extends AbstractActor implements EnergyConsumer
{
    private boolean isPowered;
    private final Animation animation;

    public Computer ()
    {
        this.animation = new Animation("sprites/computer.png", 80, 48, 0.2f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(animation);
        animation.pause();
    }

    @Override
    public void setPowered(boolean powered) {
        this.isPowered = powered;
        if (powered) {
            animation.play();
        } else {
            animation.pause();
        }
    }

    public boolean isPowered() {
        return this.isPowered;
    }


    public int add(int a, int b)
    {
        if (!isPowered)
            return 0;
        return a + b;
    }
    public float add(float a, float b)
    {
        if (!isPowered)
            return 0;
        return a + b;
    }

    public int sub(int a, int b)
    {
        if (!isPowered)
            return 0;
        return a - b;
    }
    public float sub(float a, float b)
    {
        if (!isPowered)
            return 0;
        return a - b;
    }
}
