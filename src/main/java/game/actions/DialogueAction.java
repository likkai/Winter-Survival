package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class DialogueAction extends Action {

    public final String dialogue;

    public DialogueAction(String dialogue) {
        this.dialogue = dialogue;
    }

    @Override
    public String execute(Actor actor, GameMap gameMap) {
        return actor + ": " + dialogue;
    }

    @Override
    public String menuDescription (Actor actor) {
        return "";
    }
}
