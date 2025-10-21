package game.grounds;

/**
 * <h1>Tree</h1>
 * Tree class to represent a tree
 * @author Lim Kian Bong
 * @author Lee Zhe Qi
 * @version 1.0.0
 * */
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
