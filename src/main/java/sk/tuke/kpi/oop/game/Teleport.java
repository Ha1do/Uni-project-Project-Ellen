package sk.tuke.kpi.oop.game;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.actions.Invoke;

import java.util.Objects;

public class Teleport extends AbstractActor {
    private Teleport destination;
    private boolean playerJustTeleported;
//    int x = 0;

    public Teleport(Teleport destination) {
        this.destination = destination;
        this.playerJustTeleported = false;
        setAnimation(new Animation("sprites/lift.png"));
    }

    public Teleport getDestination() {
        return destination;
    }

    public void setDestination(Teleport destination) {
        if (destination != this) {
            this.destination = destination;
        }
    }

    private boolean inTeleportZone (Player player)
    {
        int playerCenterX = player.getPosX() + player.getWidth() / 2;
        int playerCenterY = player.getPosY() + player.getHeight() / 2;
        return playerCenterX >= getPosX() && playerCenterX <= getPosX() + getWidth() &&
            playerCenterY >= getPosY() && playerCenterY <= getPosY() + getHeight();
    }

    public void teleportPlayer(Player player) {
//        System.out.println("called " + x++);
//        if (destination == null || playerJustTeleported) return;

        // Check if the player's center is within the teleport's bounds
//        if (!inTeleportZone(player)) return;

        int destinationCenterX = this.getPosX() + this.getWidth() / 2;
        int destinationCenterY = this.getPosY() + this.getHeight() / 2;


        player.setPosition(
            destinationCenterX - player.getWidth() / 2,
            destinationCenterY - player.getHeight() / 2
        );
        this.playerJustTeleported = true;
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        new Loop<>(
            new Invoke<>(() -> {
                Actor actor = Objects.requireNonNull(getScene()).getFirstActorByType(Player.class);
                if (actor != null && intersects(actor)) {
                    if (!playerJustTeleported && inTeleportZone((Player) actor) && destination != null) {
                        this.destination.teleportPlayer((Player) actor);
                    }
                } else {
                    playerJustTeleported = false;
                }
            })
        ).scheduleFor(this);
    }
}
