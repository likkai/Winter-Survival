package game.grounds;


public abstract class Tree extends Plant {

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
