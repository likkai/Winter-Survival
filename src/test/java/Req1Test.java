import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.*;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * A class to represent the unit test for requirement 1
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
class Req1Test {

    /**
     * A method to test valid constructor arguments of all the classes in requirement 1
     */
    @Test
    public void validConstructorArguments(){
        boolean caughtException = false;
        Plant plant = mock(Plant.class);
        Tree tree = mock(Tree.class);
        Sapling sapling = mock(Sapling.class);
        Sprout sprout = mock(Sprout.class);
        try {
            new WildAppleSprout(2, 1, 100, plant);
            new WildAppleSapling(1, 0, 0, tree);
            new YewBerrySapling(999999999, 99999999, 0.000000000000000000001, sapling);
            new YewBerrySapling(999999999, 99999999, 99.99999999999999999999999999999999999999999999999999999999999, sprout);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertFalse(caughtException);
    }

    /**
     * A method to test invalid constructor arguments of all the classes in requirement 1
     */
    @Test
    public void invalidConstructorArguments(){
        boolean caughtException = false;
        Plant plant = mock(Plant.class);

        // Invalid turns to grow
        try {
            new WildAppleSprout(0, 1, 100, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;
        try {
            new WildAppleSapling(0, 0, 0, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;

        // Invalid turns to drop fruit
        try {
            new WildAppleSprout(2, -1, 100, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;
        try {
            new WildAppleSapling(1, -1, 0, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;

        // Invalid turns to drop fruit
        try {
            new WildAppleSprout(2, -1, 100, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;
        try {
            new WildAppleSapling(1, -1, 0, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;

        // Invalid grow chances
        try {
            new WildAppleSprout(2, 1, -1, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;
        try {
            new WildAppleSprout(2, 1, -0.0000000000000000000000000000000001, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;
        try {
            new WildAppleSprout(2, 1, 101, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;
        try {
            new WildAppleSprout(2, 1, 100.00000000000001, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;

        try {
            new WildAppleSapling(1, 0, -1, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;
        try {
            new WildAppleSapling(1, 0, -0.0000000000000000000000000000000001, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;
        try {
            new WildAppleSapling(1, 0, 101, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;
        try {
            new WildAppleSapling(1, 0, 100.00000000000001, plant);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
    }

    /**
     * A method to test valid ages for plants in requirement 1
     */
    @Test
    public void validPlantAge(){
        boolean caughtException = false;
        Plant plant = mock(Plant.class);
        Sprout wildAppleSprout = new WildAppleSprout(2, 1, 100, plant);
        Sapling wildAppleSapling = new WildAppleSapling(1, 0, 0, plant);

        // Set age test
        try {
            wildAppleSprout.setAge(0);
            wildAppleSprout.setAge(99999999);
            wildAppleSapling.setAge(0);
            wildAppleSapling.setAge(99999999);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertFalse(caughtException);

        // Increment age test
        try {
            wildAppleSprout.incrementAge(1);
            wildAppleSprout.incrementAge(99999999);
            wildAppleSapling.incrementAge(1);
            wildAppleSapling.incrementAge(99999999);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertFalse(caughtException);
    }

    /**
     * A method to test invalid ages for plants in requirement 1
     */
    @Test
    public void invalidPlantAge(){
        boolean caughtException = false;
        Plant plant = mock(Plant.class);
        Sprout wildAppleSprout = new WildAppleSprout(2, 1, 100, plant);
        Sapling wildAppleSapling = new WildAppleSapling(1, 0, 0, plant);
        // Set Age test
        try {
            wildAppleSprout.setAge(-1);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;
        try {
            wildAppleSapling.setAge(-1);
        }  catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;

        // Increment Age test
        try {
            wildAppleSprout.incrementAge(0);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);
        caughtException = false;

        try {
            wildAppleSapling.incrementAge(0);
        } catch (IllegalArgumentException e) {
            caughtException = true;
        }
        assertTrue(caughtException);

    }

    /**
     * A method to test the behaviours for the tick method for all plants in requirement 1
     */
    @Test
    public void tickBehavior() {
        Tree tree = mock(Tree.class);
        Location location = mock(Location.class);


        List<Exit> exits = new ArrayList<>();
        Exit exit = mock(Exit.class);
        exits.add(exit);
        when(location.getExits()).thenReturn(exits);
        when(exit.getDestination()).thenReturn(location);
        Sprout wildAppleSprout = new WildAppleSprout(2,1,100,tree);
        Sapling wildAppleSapling = new WildAppleSapling(5,2,100,tree);
        Sapling yewBerrySapling = new YewBerrySapling(3,0,100,tree);


        for (int i=1; i<2;i++) {

            wildAppleSprout.tick(location);
            assertFalse(wildAppleSprout.canGrow());
            assertTrue(wildAppleSprout.isFruitBearable() && wildAppleSprout.canDropFruit());

        }

        wildAppleSprout.tick(location);
        assertTrue(wildAppleSprout.canGrow());

        for (int i=1; i<5;i++) {

            wildAppleSapling.tick(location);

            assertFalse(wildAppleSapling.canGrow());
            if (i%2==0){
                assertTrue(wildAppleSapling.isFruitBearable() && wildAppleSapling.canDropFruit());
            } else {
                assertFalse(wildAppleSapling.isFruitBearable() && wildAppleSapling.canDropFruit());
            }

        }

        wildAppleSapling.tick(location);
        assertTrue(wildAppleSapling.canGrow());

        for (int i=1; i<3;i++) {

            yewBerrySapling.tick(location);
            assertFalse(yewBerrySapling.canGrow());
            assertFalse(yewBerrySapling.isFruitBearable() && yewBerrySapling.canDropFruit());

        }

        yewBerrySapling.tick(location);
        assertTrue(yewBerrySapling.canGrow());
    }
}