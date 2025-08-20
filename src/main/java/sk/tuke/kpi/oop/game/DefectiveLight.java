package sk.tuke.kpi.oop.game;

import java.time.Instant;
import java.util.Random;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.actions.ActionSequence;

public class DefectiveLight extends Light implements Repairable
{
    private final Random random = new Random();
    private Disposable flickerLoop = null;
    private Instant lastRepairTime = Instant.MIN;

    private void flicker() {
        if (random.nextInt(21) == 1) {
            if (isOn()) {
                turnOff();
            } else {
                turnOn();
            }
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene)
    {
        super.addedToScene(scene);
        this.flickerLoop =  new Loop<>(new Invoke<>(this::flicker)).scheduleFor(this);
    }

    @Override
    public boolean repair() {
        Instant now = Instant.now();
        if (lastRepairTime.plusSeconds(10).isAfter(now)) {
            return false;
        }
        lastRepairTime = now;

        if (this.flickerLoop != null) {
            this.flickerLoop.dispose();
        }
        turnOn();
        new ActionSequence<>(
            new Wait<>(10),
            new Invoke<>(() -> new Loop<>(new Invoke<>(this::flicker)).scheduleFor(this))
        ).scheduleFor(this);
        return true;
    }

    @Override
    public boolean extinguish() {
        return false;
    }
}
