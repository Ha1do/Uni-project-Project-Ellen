package sk.tuke.kpi.oop.game.scenarios;

import sk.tuke.kpi.gamelib.Scene;
import sk.tuke.kpi.gamelib.SceneListener;
import sk.tuke.kpi.gamelib.framework.Scenario;
import sk.tuke.kpi.oop.game.Teleport;

public class TrainingGameplay extends Scenario implements SceneListener
{
    @Override
    public void setupPlay(Scene scene)
    {
        Teleport B = new Teleport(null);
        Teleport A = new Teleport(B);
        B.setDestination(A);

        scene.addActor(A, 50, 50);
        scene.addActor(B, 50, 100);

    }
}
