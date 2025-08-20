package sk.tuke.kpi.oop.game.controllers;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.actions.Take;
import sk.tuke.kpi.oop.game.actions.Drop;
import sk.tuke.kpi.oop.game.actions.Shift;
import sk.tuke.kpi.oop.game.actions.Use;
import sk.tuke.kpi.oop.game.items.Usable;

public class KeeperController implements KeyboardListener {
    private Keeper keeper;

    public KeeperController(Keeper keeper) {
        this.keeper = keeper;
    }

    @Override
    public void keyPressed(Input.Key key) {
        if (keeper == null) return;

        switch (key) {
            case ENTER:
                new Take<Keeper>().scheduleFor(keeper);
                break;
            case BACKSPACE:
                new Drop<Keeper>().scheduleFor(keeper);
                break;
            case S:
                new Shift<Keeper>().scheduleFor(keeper);
                break;
            case U:
                scheduleUseAction();
                break;
            case B:
                scheduleUseActionFromBackpack();
                break;
            default:
                break;
        }
    }

    private void scheduleUseAction() {
        if (keeper.getScene() == null) return;

        for (Actor actor : keeper.getScene().getActors()) {
            if (actor instanceof Usable && keeper.intersects(actor)) {
                new Use<>((Usable<?>) actor).scheduleForIntersectingWith(keeper);
                break;
            }
        }
    }

    private void scheduleUseActionFromBackpack()
    {
        if (keeper.getScene() == null) return;

        if (keeper.getBackpack().peek() instanceof Usable) {
            Usable<?> usableItem = (Usable<?>) keeper.getBackpack().peek();
            if (usableItem instanceof Usable<?>)
            {
                new Use<>((Usable<?>) usableItem).scheduleForIntersectingWith(keeper);
            }
//            for (Actor actor : keeper.getScene().getActors()) {
//                if (keeper.intersects(actor) && usableItem.getUsingActorClass().isInstance(actor)) {
//                    new Use<>((Usable<?>) actor).scheduleForIntersectingWith(keeper);
//                    break;
//                }
//            }
        }
    }
}
