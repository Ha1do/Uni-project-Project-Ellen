package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.actions.Invoke;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.framework.Player;
import sk.tuke.kpi.gamelib.framework.actions.Loop;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Helicopter extends AbstractActor {

    public Helicopter() {
        Animation heliAnimation = new Animation("sprites/heli.png", 64, 64, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(heliAnimation);
    }

    public void searchAndDestroy() {
        Scene scene = getScene();
        if (scene == null) return;

        Player player = (Player) scene.getFirstActorByName("Player");
        if (player == null) return;

        new Loop<>(new Invoke<>(() -> moveToPlayer(player))).scheduleFor(this);
    }

    private void moveToPlayer(Player player)
    {
        int stepY;
        int stepX;
        if (player.getPosX() > this.getPosX()) {
            stepX = 1;
        } else {
            stepX = -1;
        }

        if (player.getPosY() > this.getPosY()) {
            stepY = 1;
        } else {
            stepY = -1;
        }

        this.setPosition(this.getPosX() + stepX,this.getPosY() + stepY);

        if (intersects(player)) {
            player.setEnergy(player.getEnergy() - 1);
        }
    }
}
