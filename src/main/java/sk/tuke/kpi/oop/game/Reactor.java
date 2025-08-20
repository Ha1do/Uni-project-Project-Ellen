package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.actions.PerpetualReactorHeating;

import java.util.HashSet;
import java.util.Set;

public class Reactor extends AbstractActor implements Switchable, Repairable
{
    private int temperature;
    private int damage;
    private int state; // 0 - Normal; 1 - Heating; 2 - Killed
    private boolean running;
    private Set<EnergyConsumer> devices;
    private final Animation normalAnimation;
    private final Animation workingAnimation = new Animation("sprites/reactor_on.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
    private Animation hotAnimation = new Animation("sprites/reactor_hot.png", 80, 80, 0.5f, Animation.PlayMode.LOOP_PINGPONG);
    private final Animation brokenAnimation = new Animation("sprites/reactor_broken.png", 80, 80, 0.1f, Animation.PlayMode.LOOP_PINGPONG);

    public Reactor() {
        this.temperature = 0; // 0-6k
        this.damage = 0;      // 0-100
        this.state = 0;
        this.running = false;
        this.normalAnimation = new Animation("sprites/reactor.png");
        this.devices = new HashSet<>();
        setAnimation(normalAnimation);
    }


    public int getTemperature() {
        return this.temperature;
    }

    public int getDamage() {
        return this.damage;
    }

    public void increaseTemperature(int increment) {
        if (temperature < 0 || !running || increment < 0)
            return;

        if (this.damage < 33) {
            this.temperature += increment;
        } else if (this.damage <= 66) {
            this.temperature += (int)Math.ceil(increment * 1.5);
        } else {
            this.temperature += (int)Math.ceil(increment * 2.0);
        }

        if (temperature >= 2000) {

            int temp = temperature - 2000;
            temp /= 40;
            damage = temp;

            if (damage > 100)
                damage = 100;
        }
        updateAnimation(temperature);
    }

    public void decreaseTemperature(int decrement) {
        if (temperature <= 0 || !running || decrement < 0)
            return;

        if (damage >= 50)
        {
            temperature -= (decrement / 2);
        }
        else
        {
            temperature -= decrement;
        }
        if (temperature < 0)
        {
            temperature = 0;
            return;
        }
        updateAnimation(temperature);
    }

    private void updateAnimation(int temperature)
    {
        if (!running && this.damage != 100)
        {
            setAnimation(normalAnimation);
            return;
        }

        if (temperature < 4000)
            setWorkingAnimation();
        else if (temperature < 6000)
            setHeatingAnimation();
        else
            setKilledAnimation();
    }

    private void setWorkingAnimation() {
        setAnimation(workingAnimation);
    }

    private void setHeatingAnimation()
    {
        state = 1; // Heating
        setAnimation(hotAnimation);
        hotAnimation.setFrameDuration(0.1F);
    }

    private void setKilledAnimation()
    {
        running = false;
        state = 2; // Killed
        setAnimation(brokenAnimation);
        for (EnergyConsumer device : devices) {
            device.setPowered(false);
        }
    }

    @Override
    public boolean repair()
    {
        if (state == 2 || damage == 0)
            return false;

        this.damage -= 50;
        if (this.damage < 0)
            this.damage = 0;
        temperature = 2000 + (this.damage * 4000 / 100);
        if (temperature < 0)
            temperature = 0;

        updateAnimation(temperature);
        return true;
    }

    @Override
    public void turnOn() {
        if (state != 2)
        {
            this.running = true;
            for (EnergyConsumer device : devices) {
                device.setPowered(true);
            }
            updateAnimation(temperature);
        }
    }

    @Override
    public void turnOff() {
        this.running = false;
        for (EnergyConsumer device : devices) {
            device.setPowered(false);
        }
        updateAnimation(temperature);
    }

    @Override
    public boolean isOn() {
        return this.running;
    }

    public void addDevice(EnergyConsumer device) {
        devices.add(device);
        if (isOn())
            device.setPowered(true);
    }

    public void removeDevice(EnergyConsumer device) {
        devices.remove(device);
        device.setPowered(false);
    }

    public boolean extinguish()
    {
        if (state == 2) {
            temperature -= 4000;
            if (temperature < 0)
                temperature = 0;

            Animation ext = new Animation("sprites/reactor_extinguished.png");
            setAnimation(ext);
            return true;
        }
        return false;
    }

    @Override
    public void addedToScene(@NotNull Scene scene)
    {
        super.addedToScene(scene);
        new PerpetualReactorHeating(1).scheduleFor(this);
    }
}
