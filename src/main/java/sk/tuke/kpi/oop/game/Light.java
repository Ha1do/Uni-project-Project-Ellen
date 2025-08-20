package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Light extends AbstractActor implements Switchable, EnergyConsumer
{
    private boolean isOn;
    private boolean isPowered;
    private final Animation onAnimation = new Animation("sprites/light_on.png");
    private final Animation offAnimation = new Animation("sprites/light_off.png");

    public Light ()
    {
        this.isOn = false;
        setAnimation(offAnimation);
    }

    @Override
    public boolean isOn ()
    {
        return this.isOn;
    }

    @Override
    public void turnOn ()
    {
        this.isOn = true;
        if (isPowered)
        {
            setAnimation(onAnimation);
        }
    }

    @Override
    public void turnOff ()
    {
        this.isOn = false;
        setAnimation(offAnimation);
    }

    public void toggle ()
    {
        if (isOn)
            turnOff();
        else
            turnOn();
    }

    @Override
    public void setPowered(boolean powered) {
        this.isPowered = powered;
        if (isOn) turnOn();
    }
}
