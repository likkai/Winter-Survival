package game.maps;

import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.GroundCreator;

import java.util.List;

/**
 * A GameMap with an identity.
 * This class extends the GameMap class and adds a MapIdentity attribute.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class IdentifiedMap extends GameMap implements HasIdentity {

    private final MapIdentity identity;

    /**
     * Constructor that creates a map from a sequence of ASCII strings.
     *
     * @param name Name of the map, e.g. Limgrave
     * @param groundCreator Factory to create Ground objects
     * @param lines List of Strings representing rows of the map
     * @param identity The identity of the map
     */
    public IdentifiedMap(String name, GroundCreator groundCreator, List<String> lines, MapIdentity identity) throws GameEngineException {
        super(name, groundCreator, lines);
        this.identity = identity;
    }

    /**
     * Get the identity of the map.
     * @return The identity of the map
     */
    @Override
    public MapIdentity getIdentity() {
        return identity;
    }
}
