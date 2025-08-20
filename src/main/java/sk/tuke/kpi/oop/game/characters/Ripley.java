package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.GameApplication;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.graphics.Overlay;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.Keeper;
import sk.tuke.kpi.oop.game.Movable;
import sk.tuke.kpi.oop.game.actions.Move;
import sk.tuke.kpi.oop.game.items.Backpack;
import sk.tuke.kpi.oop.game.Direction;
import sk.tuke.kpi.oop.game.weapons.Firearm;
import sk.tuke.kpi.oop.game.weapons.Gun;

public class Ripley extends AbstractActor implements Movable, Keeper, Alive, Armed
{
//    public static final Topic<Ripley> RIPLEY_CONTACT = Topic.create("RipleyContact", Ripley.class);
    public static final Topic<Ripley> RIPLEY_DIED = Topic.create("RipleyDied", Ripley.class);
//    private int ammo;
    private Move<Ripley> moveAction;
    private final Backpack backpack;
    private final Animation deadAnimation = new Animation("sprites/player_die.png", 32, 32, 0.1f, Animation.PlayMode.ONCE);
    private final Health health;
    private Firearm weapon;
    private int speed;

    public Ripley()
    {
        super("Ellen");
        Animation animation = new Animation("sprites/player.png", 32, 32, 0.1f, Animation.PlayMode.LOOP_PINGPONG);
        setAnimation(animation);
        animation.pause();
//        this.ammo = 100;
        this.speed = 1;
        this.weapon = new Gun(100, 100);
        this.backpack = new Backpack("Ripley's backpack", 10);
        this.health = new Health(100, 100);
        this.health.onFatigued(() -> {
            die();
            if (getScene() != null) {
                getScene().cancelActions(this);
                getScene().getMessageBus().publish(RIPLEY_DIED, this);
            }
        });
    }

    public void showRipleyState() {
        int windowHeight = getScene().getGame().getWindowSetup().getHeight();
        int yTextPos = windowHeight - GameApplication.STATUS_LINE_OFFSET;
        Overlay overlay = getScene().getGame().getOverlay();
        overlay.drawText(" | Health: " + health.getValue(), 100, yTextPos);
        overlay.drawText(" | Ammo: " + weapon.getAmmo(), 250, yTextPos);

        // Display the backpack
        getScene().getGame().pushActorContainer(getBackpack());
    }

    public void die() {
        getAnimation().stop();
        setAnimation(deadAnimation);
        deadAnimation.play();
//        getScene().getMessageBus().publish(RIPLEY_DIED, this);
    }

    public Backpack getBackpack() {
        return this.backpack;
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public void startedMoving(Direction direction)
    {
        getAnimation().setRotation(direction.getAngle());
        getAnimation().play();
        if (moveAction == null || moveAction.isDone()) {
            moveAction = new Move<>(direction, Float.MAX_VALUE);
            moveAction.setActor(this);
            moveAction.scheduleFor(this);
        }
    }

    @Override
    public void stoppedMoving() {
        getAnimation().pause();
        if (moveAction != null && !moveAction.isDone()) {
            moveAction.stop();
        }
    }

    public Health getHealth() {
        return this.health;
    }
    public void setHealth(int energy) {
        this.health.restore();
    }

//    public int getAmmo() {
//        return this.ammo;
//    }
//    public void setAmmo(int ammo) {
//        this.ammo = ammo;
//    }

//    public int getPosX() {
//        return super.getPosX();
//    }
//    public int getPosY() {
//        return super.getPosY();
//    }

    @Override
    public Firearm getFirearm() {
        return this.weapon;
    }

    @Override
    public void setFirearm(Firearm weapon) {
        this.weapon = weapon;
    }
}
