package sk.tuke.kpi.oop.game.scenarios;

import sk.tuke.kpi.gamelib.*;
import sk.tuke.kpi.oop.game.behaviours.Observing;
import sk.tuke.kpi.oop.game.behaviours.RandomlyMoving;
import sk.tuke.kpi.oop.game.characters.*;
import sk.tuke.kpi.oop.game.controllers.KeeperController;
import sk.tuke.kpi.oop.game.controllers.MovableController;
import sk.tuke.kpi.oop.game.controllers.ShooterController;
import sk.tuke.kpi.oop.game.items.*;
import sk.tuke.kpi.oop.game.openables.Door;
import sk.tuke.kpi.oop.game.openables.LockedDoor;
import sk.tuke.kpi.oop.game.weapons.Gun;


public class EscapeRoom implements SceneListener {


    @Override
    public void sceneInitialized(Scene scene)
    {
        scene.getGame().getInput().onKeyPressed(Input.Key.ESCAPE, scene.getGame()::stop);

        Ripley ellen = scene.getFirstActorByType(Ripley.class);
//        Alien alien = scene.getFirstActorByType(Alien.class);
        Input input = scene.getInput();
        MovableController movableController = new MovableController(ellen);
        KeeperController keeperController = new KeeperController(ellen);
        ShooterController shooterController = new ShooterController(ellen);

        Hammer hammer = new Hammer();
        FireExtinguisher fireExtinguisher = new FireExtinguisher();
        ellen.getBackpack().add(hammer);
        ellen.getBackpack().add(fireExtinguisher);

        Gun gun = new Gun(100, 100);
        ellen.setFirearm(gun);

        Disposable movableControllerDisposable = input.registerListener(movableController);
        Disposable keeperControllerDisposable = input.registerListener(keeperController);
        Disposable shootDisposable = input.registerListener(shooterController);

        scene.follow(ellen);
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
                case "ammo":
                    return new Ammo();
                case "alien":
                    return new Alien(null);
                case "running":
                    return new Alien(new RandomlyMoving<>());
                case "waiting1":
                    return new Alien(new Observing<>(
                        Door.DOOR_OPENED,
                        door -> "front door".equals(((Door) door).getName()),
                        new RandomlyMoving<>()
                    ));
                case "waiting2":
                    return new Alien(new Observing<>(
                        Door.DOOR_OPENED,
                        door -> "back door".equals(((Door) door).getName()),
                        new RandomlyMoving<>()
                    ));
                case "alien mother":
                    return new MotherAlien(null);
                case "door":
                    return new LockedDoor(Door.Orientation.VERTICAL); // Default to vertical
                case "horizontal door":
                    return new LockedDoor(Door.Orientation.HORIZONTAL);
                case "exit door":
                    return new Door("exit", Door.Orientation.VERTICAL);
                default:
                    return null;
            }
        }
    }
}
