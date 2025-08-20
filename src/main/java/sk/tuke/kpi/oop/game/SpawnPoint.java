package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.Disposable;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.characters.Alien;

public class SpawnPoint extends AbstractActor {
    private int maxAliens;
    private int spawnedAliens;
    private boolean active;
    private Disposable spawnLoop;

    public SpawnPoint(int maxAliens) {
        this(maxAliens, true);
    }

    public SpawnPoint(int maxAliens, boolean active) {
        this.maxAliens = maxAliens;
        this.spawnedAliens = 0;
        this.active = active;
        Animation spawnAnimation = new Animation("sprites/spawn.png", 32, 32);
        setAnimation(spawnAnimation);
    }

    public int getMaxAliens() {
        return maxAliens;
    }

    @Override
    public void addedToScene(Scene scene) {
        super.addedToScene(scene);
        if (active) {
            spawnLoop = new Loop<>(new Invoke<>(this::checkRipleyProximity)).scheduleFor(this);
        }
    }

    private void checkRipleyProximity() {
        Scene scene = getScene();
        if (scene == null) return;

        Ripley ripley = scene.getFirstActorByType(Ripley.class);
        if (ripley == null) return;

        int distance = (int) Math.sqrt(Math.pow(ripley.getPosX() - getPosX(), 2) + Math.pow(ripley.getPosY() - getPosY(), 2));
        if (distance <= 50 && spawnedAliens < maxAliens) {
            spawnAlien();
        }
    }

    private void spawnAlien() {
        Scene scene = getScene();
        if (scene == null) return;

        Alien alien = new Alien(null);
        scene.addActor(alien, getPosX(), getPosY());
        spawnedAliens++;
        new Wait<>(3).scheduleFor(this);  // Pause spawning for 3 seconds
    }

    public void deactivate() {
        if (spawnLoop != null) {
            spawnLoop.dispose();
        }
        active = false;
    }
}
