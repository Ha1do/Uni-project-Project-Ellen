package sk.tuke.kpi.oop.game.items;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.oop.game.openables.LockedDoor;

public class AccessCard extends AbstractActor implements Collectible, Usable<Actor> {
//    private boolean cardState;

    public AccessCard() {
        Animation cardAnimation = new Animation("sprites/key.png", 16, 16);
        setAnimation(cardAnimation);
//        this.cardState = false;
    }

    @Override
    public void useWith(Actor actor) {
        if (actor instanceof LockedDoor && !((LockedDoor) actor).isLocked()) {
            ((LockedDoor) actor).unlock();
        }
    }

    @Override
    public Class<Actor> getUsingActorClass() {
        return Actor.class;
    }

}
