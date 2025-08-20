package sk.tuke.kpi.oop.game.openables;

import org.jetbrains.annotations.NotNull;
import sk.tuke.kpi.gamelib.Actor;
import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;
import sk.tuke.kpi.gamelib.map.MapTile;
import sk.tuke.kpi.gamelib.messages.Topic;
import sk.tuke.kpi.oop.game.items.Usable;

import java.util.logging.Logger;

public class Door extends AbstractActor implements Openable, Usable<Actor> {
    private static final Logger logger = Logger.getLogger(Door.class.getName());
    private boolean open;
    private boolean locked;
    private final Animation doorAnimation;
    private Scene scene;

    public static final Topic<Door> DOOR_OPENED = Topic.create("door opened", Door.class);
    public static final Topic<Door> DOOR_CLOSED = Topic.create("door closed", Door.class);

    public enum Orientation {
        HORIZONTAL, VERTICAL
    }


    public Door(Orientation orientation) {
        this("door", orientation);
    }
    public Door(String name,Orientation orientation) {
        super(name);
        this.open = false;
        this.locked = true;
        if (orientation == Orientation.VERTICAL) {
            this.doorAnimation = new Animation("sprites/vdoor.png", 16, 32, 0.1f, Animation.PlayMode.ONCE_REVERSED);
        } else {
            this.doorAnimation = new Animation("sprites/hdoor.png", 32, 16, 0.1f, Animation.PlayMode.ONCE_REVERSED);
        }
        setAnimation(doorAnimation);
    }

    @Override
    public Class<Actor> getUsingActorClass() {
        return Actor.class;
    }

    @Override
    public void open() {
        if (!this.open) {
            this.doorAnimation.setPlayMode(Animation.PlayMode.ONCE);
            this.doorAnimation.play();
            setTiles(MapTile.Type.CLEAR);
            this.open = true;
            logger.info("Publishing DOOR_OPENED message");
            this.scene.getMessageBus().publish(DOOR_OPENED, this);
        }
    }

    @Override
    public void close() {
        if (this.open) {
            this.doorAnimation.setPlayMode(Animation.PlayMode.ONCE_REVERSED);
            this.doorAnimation.play();
            setTiles(MapTile.Type.WALL);
            this.open = false;
            logger.info("Publishing DOOR_CLOSED message");
            this.scene.getMessageBus().publish(DOOR_CLOSED, this);
        }
    }

    public void unlock() {
        if (this.locked) {
            this.locked = false;
        }
    }

    public void lock() {
        if (!this.locked) {
            this.locked = true;
        }
    }

    public boolean isLocked() {
        return this.locked;
    }

    @Override
    public boolean isOpen() {
        return this.open;
    }

    @Override
    public void useWith(Actor actor) {
        if (this.open) {
            close();
        } else {
            open();
        }
    }

    @Override
    public void addedToScene(@NotNull Scene scene) {
        super.addedToScene(scene);
        setMap(scene);
    }

    public void setMap(@NotNull Scene scene)
    {
        this.scene = scene;
//        SceneMap map = scene.getMap();
    }

    private void setTiles(MapTile.Type type) {
        int posX = this.getPosX() / 16;
        int posY = this.getPosY() / 16;
        scene.getMap().getTile(posX, posY).setType(type);



//        int x = getPosX() / map.getTileWidth();
//        int y = getPosY() / map.getTileHeight();
//        if (orientation == Orientation.VERTICAL) {
//            map.getTile(x, y).setType(type);
//            map.getTile(x, y + 1).setType(type);
//        } else {
//            map.getTile(x, y).setType(type);
//            map.getTile(x + 1, y).setType(type);
//        }
    }

}
