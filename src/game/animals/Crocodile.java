package game.animals;

import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import game.CommonAttributes;
import game.behaviours.AttackBehaviour;
import game.weapons.Jaws;

/**
 * Crocodile class which represents a crocodile animal.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Crocodile extends Animal {

    /**
     * The initial warmth level of the crocodile
     */
    private static final int INITIAL_WARMTH = 55;

    public Crocodile(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        setIntrinsicWeapon(new Jaws());
        this.addBehaviour(AttackBehaviour.getPriority(), new AttackBehaviour());
        this.addNewStatistic(CommonAttributes.WARMTH_LEVEL, new BaseActorAttribute(INITIAL_WARMTH));
    }
}
