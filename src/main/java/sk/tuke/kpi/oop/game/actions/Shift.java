package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;

public class Shift<K extends Keeper> extends AbstractAction<K> {
    private boolean isDone;

    public Shift() {
        this.isDone = false;
    }

    @Override
    public void execute(float deltaTime) {
        K keeper = getActor();
        if (keeper == null) {
            isDone = true;
            setDone(true);
            return;
        }

        keeper.getBackpack().shift();
        isDone = true;
        setDone(true);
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
