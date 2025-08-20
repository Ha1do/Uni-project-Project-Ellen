package sk.tuke.kpi.oop.game.items;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sk.tuke.kpi.gamelib.ActorContainer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Backpack implements ActorContainer<Collectible> {

    private int capacity;
    private List<Collectible> content;
    private String name;
    private int size;

    public Backpack(String name, int capacity)
    {
        this.capacity = capacity;
        this.name = name;
        this.size = 0;
        this.content = new ArrayList<>();
    }

    @Override
    public @NotNull List<Collectible> getContent() {
        return new ArrayList<>(this.content);
    }

    @Override
    public int getCapacity() {
        return this.capacity;
    }

    @Override
    public int getSize() {
        return this.size;
    }

    @Override
    public @NotNull String getName() {
        return this.name;
    }



    @Override
    public void add(@NotNull Collectible actor) {
        if (this.size >= this.capacity) {
            throw new IllegalStateException(this.name + " is full");
        }
        this.content.add(actor);
        this.size++;
    }

    @Override
    public void remove(@NotNull Collectible actor) {
        if (this.content.remove(actor)) {
            this.size--;
        }
    }

    @Override
    public @Nullable Collectible peek() {
        if (this.content.isEmpty()) {
            return null;
        }
        return this.content.get(this.content.size() - 1);
    }

    @Override
    public void shift() {
        if (!this.content.isEmpty()) {
            Collections.rotate(this.content, 1);
        }
    }

    @Override
    public @NotNull Iterator<Collectible> iterator() {
        return this.content.iterator();
    }
}
