package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

public class ChainBomb extends TimeBomb {
    private static final float RADIUS = 50;

    public ChainBomb(float time) {
        super(time);
    }

    @Override
    public void detonate() {
        super.detonate();
        activateNearbyBombs();
    }

    private void activateNearbyBombs() {
        Scene scene = getScene();
        if (scene == null) return;

        Ellipse2D.Float explosionArea = new Ellipse2D.Float(
            getPosX() - RADIUS, getPosY() - RADIUS, 2 * RADIUS + 1, 2 * RADIUS + 1 //
        );

        for (Actor actor : scene.getActors()) {
            if (actor instanceof ChainBomb && !((ChainBomb) actor).isActivated()) {
                Rectangle2D.Float actorBounds = new Rectangle2D.Float(
                    actor.getPosX(), actor.getPosY(), actor.getWidth(), actor.getHeight()
                );

                if (explosionArea.intersects(actorBounds)) {
                    ((ChainBomb) actor).activate();
                }
            }
        }
    }
}
