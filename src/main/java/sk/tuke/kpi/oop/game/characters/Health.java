package sk.tuke.kpi.oop.game.characters;

import sk.tuke.kpi.gamelib.framework.AbstractActor;

import java.util.ArrayList;
import java.util.List;

public class Health extends AbstractActor implements Alive {
    private int HP;
    private final int maxHealth;
    private List<FatigueEffect> fatigueEffects;
    private boolean fatigued;

    public Health(int HP, int maxHealth) {
        this.HP = HP;
        this.maxHealth = maxHealth;
        this.fatigueEffects = new ArrayList<>();
        this.fatigued = false;
    }
    public Health(int maxHealth) {
        this.HP = maxHealth;
        this.maxHealth = maxHealth;
    }

    public int getValue() {
        return HP;
    }

    public void refill(int amount) {
        if (HP + amount > maxHealth) {
            HP = maxHealth;
        } else {
            HP += amount;
        }
    }

    public void restore() {
        HP = maxHealth;
    }

    public void drain(int amount) {
        if (HP > 0) {
            HP -= amount;
            if (HP <= 0) {
                HP = 0;
                applyFatigueEffects();
            }
        }
    }

    public void exhaust()
    {
        HP = 0;
        applyFatigueEffects();
    }

    public void onFatigued(FatigueEffect effect) {
        fatigueEffects.add(effect);
    }

    private void applyFatigueEffects() {
        if (!fatigued) {
            fatigued = true;
            for (FatigueEffect effect : fatigueEffects) {
                effect.apply();
            }
        }
    }

    public int getMaxValue() {
        return maxHealth;
    }

    @FunctionalInterface
    public interface FatigueEffect {
        void apply();
    }

    public boolean isDead() {
        return HP == 0;
    }

    @Override
    public Health getHealth() {
        return this;
    }
}
