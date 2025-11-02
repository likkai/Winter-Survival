package game.beacons;

import game.effects.BeaconHealEffect;

/**
 * <h1>BeaconA</h1>
 * Concrete BeaconA class to represent a real Beacon called BeaconA
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class BeaconA extends Beacon {

    /**
     * Constructor for BeaconA
     */
    public BeaconA() {
        super("BeaconA",new BeaconHealEffect());
    }
}
