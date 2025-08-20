package sk.tuke.kpi.oop.game.controllers;

import sk.tuke.kpi.gamelib.Input;
import sk.tuke.kpi.gamelib.KeyboardListener;
import sk.tuke.kpi.gamelib.framework.AbstractActor;
import sk.tuke.kpi.oop.game.actions.Fire;
import sk.tuke.kpi.oop.game.characters.Armed;

public class ShooterController extends AbstractActor implements KeyboardListener {
    private Armed armedActor;

    public ShooterController(Armed armedActor) {
        this.armedActor = armedActor;
    }

    @Override
    public void keyPressed(Input.Key key) {
        if (key == Input.Key.SPACE) {
            new Fire<Armed>().scheduleFor(armedActor);
        }
    }
}
