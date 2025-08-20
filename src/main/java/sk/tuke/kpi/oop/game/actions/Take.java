package sk.tuke.kpi.oop.game.actions;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.framework.actions.AbstractAction;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.items.Ammo;
import sk.tuke.kpi.oop.game.items.Collectible;
import sk.tuke.kpi.gamelib.graphics.Overlay;
import sk.tuke.kpi.oop.game.items.Energy;

public class Take<K extends Keeper> extends AbstractAction<K> {
    private boolean isDone;

    public Take() {
        this.isDone = false;
    }

    @Override
    public void execute(float deltaTime) {
        K keeper = getActor();
        if (keeper == null) {
            isDone = true;
            return;
        }

        Actor collectible = findCollectible(keeper);
        if (collectible != null) {
            handleCollectible(keeper, collectible);
        } else {
            Actor usable = findUsable(keeper);
            if (usable != null && keeper instanceof Ripley) {
                handleUsable((Ripley) keeper, usable);
            }
        }

        isDone = true;
    }

    private Actor findCollectible(K keeper) {
        return keeper.getScene().getActors().stream()
            .filter(actor -> actor instanceof Collectible && actor.intersects(keeper))
            .findFirst()
            .orElse(null);
    }

    private void handleCollectible(K keeper, Actor collectible) {
        try {
            keeper.getBackpack().add((Collectible) collectible);
            keeper.getScene().removeActor(collectible);
        } catch (IllegalStateException ex) {
            showOverlayMessage(keeper, ex.getMessage());
        }
    }

    private Actor findUsable(K keeper) {
        return keeper.getScene().getActors().stream()
            .filter(actor -> (actor instanceof Energy || actor instanceof Ammo) && actor.intersects(keeper))
            .findFirst()
            .orElse(null);
    }

    private void handleUsable(Ripley ripley, Actor usable) {
        if (usable instanceof Energy && ripley.getHealth().getValue() < 100) {
            ripley.getHealth().restore();
            ripley.getScene().removeActor(usable);
        } else if (usable instanceof Ammo && ripley.getFirearm().getAmmo() < 500) {
            ripley.getFirearm().reload(50);
            ripley.getScene().removeActor(usable);
        }
    }

    private void showOverlayMessage(K keeper, String message) {
        Overlay overlay = keeper.getScene().getGame().getOverlay();
        int windowHeight = keeper.getScene().getGame().getWindowSetup().getHeight();
        int yTextPos = windowHeight - 50; // Adjust the position as needed
        overlay.drawText(message, 100, yTextPos).showFor(2);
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
