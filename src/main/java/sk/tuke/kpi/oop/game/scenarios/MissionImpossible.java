package sk.tuke.kpi.oop.game.scenarios;

import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.gamelib.actions.ActionSequence;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.actions.Wait;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.oop.game.Locker;
import sk.tuke.kpi.oop.game.Ventilator;
import sk.tuke.kpi.oop.game.characters.Ripley;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.items.*;
import sk.tuke.kpi.oop.game.openables.Door;
import sk.tuke.kpi.oop.game.openables.LockedDoor;

public class MissionImpossible implements SceneListener {

    private Disposable movableControllerDisposable;
    private Disposable keeperControllerDisposable;
    private Disposable energyReductionDisposable;

    @Override
    public void sceneInitialized(Scene scene)
    {
        scene.getGame().getInput().onKeyPressed(Input.Key.ESCAPE, scene.getGame()::stop);

        Ripley ellen = scene.getFirstActorByType(Ripley.class);
        Input input = scene.getInput();
        MovableController movableController = new MovableController(ellen);
        KeeperController keeperController = new KeeperController(ellen);

        Hammer hammer = new Hammer();
        FireExtinguisher fireExtinguisher = new FireExtinguisher();
        ellen.getBackpack().add(hammer);
        ellen.getBackpack().add(fireExtinguisher);

        movableControllerDisposable = input.registerListener(movableController);
        keeperControllerDisposable = input.registerListener(keeperController);

        scene.follow(ellen);
//        Energy energy = scene.getFirstActorByType(Energy.class);
        LockedDoor door = scene.getFirstActorByType(LockedDoor.class);
        Backpack backpack = ellen.getBackpack();
        Ventilator ventilator = scene.getFirstActorByType(Ventilator.class);
        Locker locker = scene.getFirstActorByType(Locker.class);

//        door.setMap(scene);
        door.close();

        subscribeToDoorOpened(scene, ellen);
        subscribeToRipleyDie(scene, ellen, input, movableController);
        subscribeToVentilatorRepaired(scene, ventilator);
    }

    private void subscribeToDoorOpened(Scene scene, Ripley ellen) {
        scene.getMessageBus().subscribe(Door.DOOR_OPENED, door -> {
            if (ellen != null) {
                scene.scheduleAction(new Invoke<>(() -> {
                     energyReductionDisposable = scene.scheduleAction(new Loop<>(new ActionSequence<>(
                        new Wait<>(1),
                        new Invoke<>(() -> {
                            if (ellen.getHealth().getValue() > 0) {
                                ellen.getHealth().drain(1);
                                if (ellen.getHealth().getValue() == 0) {
                                    ellen.die();
                                    scene.getMessageBus().publish(Ripley.RIPLEY_DIED, ellen);
                                }
                            }
                        })
                    )));
                }));
            }
        });
    }

    private void subscribeToRipleyDie(Scene scene, Ripley ellen, Input input, MovableController movableController) {
        scene.getMessageBus().subscribe(Ripley.RIPLEY_DIED, ripley -> {
            if (movableControllerDisposable != null) {
                movableControllerDisposable.dispose();
            }
            if (keeperControllerDisposable != null) {
                keeperControllerDisposable.dispose();
            }
        });
    }

    private void subscribeToVentilatorRepaired(Scene scene, Ventilator ventilatorInstance) {
        scene.getMessageBus().subscribe(Ventilator.VENTILATOR_REPAIRED, ventilator -> {
            ventilatorInstance.repair();
            if (energyReductionDisposable != null) {
                energyReductionDisposable.dispose();
            }
        });
    }

    @Override
    public void sceneUpdating(Scene scene) {
        Ripley ellen = scene.getFirstActorByType(Ripley.class);
        if (ellen != null) {
            ellen.showRipleyState();
        }
    }

    public static class Factory implements ActorFactory {
        @Override
        public Actor create(String type, String name) {
            switch (name) {
                case "ellen":
                    return new Ripley();
                case "energy":
                    return new Energy();
                case "door":
                    return new LockedDoor(Door.Orientation.VERTICAL); // Default to vertical
                case "horizontal door":
                    return new LockedDoor(Door.Orientation.HORIZONTAL);
                case "access card":
                    return new AccessCard();
                case "ventilator":
                    return new Ventilator();
                case "locker":
                    return new Locker();
                default:
                    return null;
            }
        }
    }
}
