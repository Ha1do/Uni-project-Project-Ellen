package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.messages.Topic;

public class Ventilator extends AbstractActor implements Repairable {
    public static final Topic<Ventilator> VENTILATOR_REPAIRED = Topic.create("ventilator repaired", Ventilator.class);
    private boolean repaired;

    public Ventilator() {
        Animation ventilatorAnimation = new Animation("sprites/ventilator.png", 32, 32);
        setAnimation(ventilatorAnimation);
        ventilatorAnimation.stop();
        this.repaired = false;
    }

    @Override
    public boolean repair()
    {
        if (repaired)
            return false;

        repaired = true;
        getAnimation().play();
        return false;
    }

    @Override
    public boolean extinguish() {
        return false;
    }

}
