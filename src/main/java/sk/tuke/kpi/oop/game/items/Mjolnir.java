package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.Repairable;

public class Mjolnir extends Hammer
{

    public Mjolnir ()
    {
        super(4);
        Animation anim = new Animation("sprites/hammer.png");
        setAnimation(anim);
    }

    @Override
    public void useWith(Repairable repairable) {
        if (repairable != null && repairable.repair()) {
            super.useWith(repairable);
        }
    }
}
