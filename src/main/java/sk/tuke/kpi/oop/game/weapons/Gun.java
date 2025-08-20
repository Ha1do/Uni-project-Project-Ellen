package sk.tuke.kpi.oop.game.weapons;

public class Gun extends Firearm {
    // gun
    public Gun(int ammo, int maxAmmo) {
        super(ammo, maxAmmo);
    }

    @Override
    protected Fireable createBullet() {
        return new Bullet();
    }
}
