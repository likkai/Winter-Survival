package game.capabilities;

import edu.monash.fit2099.engine.GameEntity;
import game.CoatingTypes;
import game.weapons.WeaponItem;

public interface Coatable {
    String coatedBy(CoatingTypes coating);
}
