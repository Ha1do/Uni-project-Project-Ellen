package sk.tuke.kpi.oop.game.scenarios;

import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Overlay;
import sk.tuke.kpi.oop.game.actions.Use;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.*;

public class FirstSteps implements SceneListener
{
    private Ripley ellen;
    private Scene scene;

    public FirstSteps(Scene scene) {
        this.scene = scene;
        sceneInitialized(this.scene);
    }

    @Override
    public void sceneInitialized(Scene scene) {
        ellen = new Ripley();
        scene.addActor(ellen, 0, 0);

        MovableController controller = new MovableController(ellen);
        Input input = scene.getInput();
        input.registerListener(controller);

        Energy energy = new Energy();
        scene.addActor(energy, 100, 100);

        Ammo ammo = new Ammo();
        scene.addActor(ammo, 200, 100);

        // Add items to Ripley's backpack
        Hammer hammer = new Hammer();
        Wrench wrench = new Wrench();
        FireExtinguisher extinguisher = new FireExtinguisher();

        ellen.getBackpack().add(hammer);
        ellen.getBackpack().add(wrench);
        ellen.getBackpack().add(extinguisher);

        new Loop<>(
            new Invoke<>(() -> sceneUpdating(scene))
        ).scheduleFor(ellen);
        ellen.getBackpack().shift();

        KeeperController keeperController = new KeeperController(ellen);
        input.registerListener(keeperController);
    }

    @Override
    public void sceneUpdating(Scene scene) {
        int windowHeight = scene.getGame().getWindowSetup().getHeight();
        int yTextPos = windowHeight - GameApplication.STATUS_LINE_OFFSET;
        Overlay overlay = scene.getGame().getOverlay();
        overlay.drawText("Energy: " + ellen.getHealth().getValue(), 100, yTextPos);
        overlay.drawText("Ammo: " + ellen.getFirearm().getAmmo(), 250, yTextPos);

        // Display the backpack
        scene.getGame().pushActorContainer(ellen.getBackpack());

//        for (Actor actor : scene.getActors()) { // Energy
//            if (actor instanceof Energy && ellen.intersects(actor)) {
////                new Use((Energy) actor).scheduleFor(ellen);
//            }
//        }
        for (Actor actor : scene.getActors()) { // Ammo
            if (actor instanceof Ammo && ellen.intersects(actor)) {
                new Use<>((Ammo) actor).scheduleFor(ellen);
            }
        }
    }
}
