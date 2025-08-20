package sk.tuke.kpi.oop.game.weapons;

public abstract class Firearm {
    private int ammo;
    private int maxAmmo;
//    private int fireRate;
//    private long lastTime;

    public Firearm(int ammo, int maxAmmo) {
        this.maxAmmo = maxAmmo;
        this.ammo = ammo;
    }
    public Firearm(int maxAmmo) {
        this.maxAmmo = maxAmmo;
        this.ammo = maxAmmo;
    }

    public int getAmmo() {
        return ammo;
    }

    public void reload(int newAmmo) {
        if (newAmmo + ammo > maxAmmo) {
            ammo = maxAmmo;
        } else {
            ammo += newAmmo;
        }
    }

    public Fireable fire() {
        if (ammo > 0) {
            ammo--;
            return createBullet();
        } else {
            return null;
        }
    }

    abstract protected Fireable createBullet();

}
