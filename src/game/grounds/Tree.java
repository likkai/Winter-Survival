package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;

public abstract class Tree extends Ground {

    /**
     * Constructor.
     *
     * @param displayChar character to display for this type of terrain
     * @param name The name of this tree
     */
    public Tree(char displayChar, String name) {
        super(displayChar, name);
    }

    @Override
    public boolean blocksThrownObjects() {
        return true;
    }

}
