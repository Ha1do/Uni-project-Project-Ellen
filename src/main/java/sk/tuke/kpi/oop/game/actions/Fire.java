package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.characters.Armed;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.weapons.Fireable;

public class Fire<A extends Armed & Actor> extends AbstractAction<A> {
    private boolean isDone;

    public Fire() {
        isDone = false;
    }

    @Override
    public void execute(float deltaTime) {
        A actor = this.getActor();
        if(actor == null) {
            isDone = true;
            return;
        }

        Fireable bullet = actor.getFirearm().fire();
        if (bullet != null && actor.getScene() != null) {
            actor.getScene().addActor(bullet, actor.getPosX() + (actor.getWidth() / 2), actor.getPosY() + (actor.getHeight() / 2));
            Direction direction = Direction.fromAngle(actor.getAnimation().getRotation());
            new Move<>(direction, Float.MAX_VALUE).scheduleFor(bullet);
        }
        isDone = true;
    }

    @Override
    public boolean isDone() {
        return isDone;
    }

    @Override
    public void reset() {
        isDone = false;
    }
}
