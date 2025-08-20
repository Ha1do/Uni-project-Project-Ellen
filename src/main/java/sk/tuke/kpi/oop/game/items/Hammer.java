package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Repairable;


public class Hammer extends BreakableTool<Repairable> implements Collectible
{
    private final Animation anim;

    public Animation getAnim()
    {
        return anim;
    }

    public Hammer ()
    {
        super(1);
        this.anim = new Animation("sprites/hammer.png");
        setAnimation(anim);
    }
    public Hammer (int uses)
    {
        super(uses);
        this.anim = new Animation("sprites/hammer.png");
        setAnimation(anim);
    }

    @Override
    public Class<Repairable> getUsingActorClass() {
        return Repairable.class;
    }

    @Override
    public void useWith(Repairable repairable) {
        if (repairable != null && repairable.repair()) {
            super.useWith(repairable);
        }
    }
}
