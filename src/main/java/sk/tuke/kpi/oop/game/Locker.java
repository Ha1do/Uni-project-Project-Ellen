package sk.tuke.kpi.oop.game;

import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.gamelib.graphics.Animation;

public class Locker extends AbstractActor {

//    private boolean locked;
//    private boolean open;
//    private String name;

    public Locker() {
        Animation lockerAnimation = new Animation("sprites/locker.png", 16, 16);
        setAnimation(lockerAnimation);
//        this.name = name;
//        this.locked = true;
//        this.open = false;
    }

//    public void lock() {
//        this.locked = true;
//    }
//
//    public void unlock() {
//        this.locked = false;
//    }
//
//    public boolean isLocked() {
//        return this.locked;
//    }
//
//    public void open() {
//        if (!this.locked) {
//            this.open = true;
//        }
//    }
//
//    public void close() {
//        this.open = false;
//    }
//
//    public boolean isOpen() {
//        return this.open;
//    }
//
//    public String getName() {
//        return this.name;
//    }
//
//    public void setName(String name) {
//        this.name = name;s
//    }
}
