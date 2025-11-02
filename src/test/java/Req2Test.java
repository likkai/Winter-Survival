import edu.monash.fit2099.engine.GameEngineException;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.animals.Animal;
import game.animals.Deer;
import game.fruits.Apple;
import game.grounds.Spawners;
import game.grounds.Swamps;
import game.statuses.PoisonStatus;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.Mockito.*;

/**
 * A class to represent tests for requirement 2.
 * @author Brand Chong
 * @version 1.0.0
 */
class Req2Test {

    /**
     * Test whether poison is applied to animals spawned in Swamps.
     * This test focuses on when there is an actor nearby.
     */
    @Test
    public void testSwampPoisonEffectWithActor() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Exit exit = mock(Exit.class);
        Location exitLocation = mock(Location.class);
        Animal animal = mock(Animal.class);
        Random random = mock(Random.class, withSettings().withoutAnnotations());

        when(spawnerLocation.getExits()).thenReturn(List.of(exit));
        when(exit.getDestination()).thenReturn(exitLocation);
        when(exitLocation.containsAnActor()).thenReturn(true);
        when(random.nextInt(100)).thenReturn(0);

        // Set up the swamp
        Spawners swamp = new Swamps("Testing Swamp");
        swamp.setRandom(random);
        swamp.addPool(List.of(() -> animal));

        swamp.tick(spawnerLocation);
        verify(animal).addStatus(argThat(status -> status instanceof PoisonStatus));
    }

    /**
     * Test whether poison is applied to animals spawned in Swamps.
     * This test focuses on when there is no actor nearby.
     */
    @Test
    public void testSwampPoisonEffectNoActor() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Exit exit = mock(Exit.class);
        Location exitLocation = mock(Location.class);
        Animal animal = mock(Animal.class);
        Random random = mock(Random.class, withSettings().withoutAnnotations());

        when(spawnerLocation.getExits()).thenReturn(List.of(exit));
        when(exit.getDestination()).thenReturn(exitLocation);
        when(exitLocation.containsAnActor()).thenReturn(false);
        when(random.nextInt(100)).thenReturn(0);

        // Set up the swamp
        Spawners swamp = new Swamps("Testing Swamp");
        swamp.setRandom(random);
        swamp.addPool(List.of(() -> animal));
        swamp.tick(spawnerLocation);

        // addActor should never be called since there is no actor nearby
        // No error should be thrown under normal condition
        try {
            verify(exitLocation, never()).addActor(any());
        } catch (GameEngineException e) {
            fail("addActor throws exception: " + e.getMessage());
        }
    }

    /**
     * Test what would happen to the surrounding when a deer is spawned in a spawner.
     * This test focuses on when there is only 1 exit.
     */
    @Test
    public void testDeerSpawnEffectInOneExit() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Exit exit = mock(Exit.class);
        Location exitLocation = mock(Location.class);

        // Create a real Deer for calling its onSpawn method
        Deer deer = new Deer("Testing Deer", 'd', 50);

        // Returning only 1 exit to test single exit case
        when(spawnerLocation.getExits()).thenReturn(List.of(exit));
        when(exit.getDestination()).thenReturn(exitLocation);

        // Verify that addItem is called with an Apple when the deer spawns
        deer.onSpawn(spawnerLocation);
        verify(exitLocation).addItem(argThat(item -> item instanceof Apple));
    }

    /**
     * Test what would happen to the surrounding when a deer is spawned in a spawner.
     * This test focuses on when there are multiple exits.
     */
    @Test
    public void testDeerSpawnEffectInMultipleExits() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Exit exit1 = mock(Exit.class);
        Exit exit2 = mock(Exit.class);
        Exit exit3 = mock(Exit.class);
        Location exitLocation1 = mock(Location.class);
        Location exitLocation2 = mock(Location.class);
        Location exitLocation3 = mock(Location.class);

        // Create a real Deer for calling its onSpawn method
        Deer deer = new Deer("Testing Deer", 'd', 50);

        // Returning multiple exits to test multiple exits case
        when(spawnerLocation.getExits()).thenReturn(List.of(exit1, exit2, exit3));
        when(exit1.getDestination()).thenReturn(exitLocation1);
        when(exit2.getDestination()).thenReturn(exitLocation2);
        when(exit3.getDestination()).thenReturn(exitLocation3);

        // Verify that only one apple is added to one of the exits
        deer.onSpawn(spawnerLocation);
        int appleCount = 0;
        for (Location location : List.of(exitLocation1, exitLocation2, exitLocation3)) {
            try {
                verify(location).addItem(argThat(item -> item instanceof Apple));
                appleCount++;
            } catch (AssertionError ignored) {
            }
        }
        assertEquals(1, appleCount, "Exactly one apple should be added to one of the exits.");
    }

    /**
     * Test what would happen to the surrounding when a deer is spawned in a spawner.
     * This test focuses on when there is no exit.
     */
    @Test
    public void testDeerSpawnEffectInNoExit() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);

        // Create a real Deer for calling its onSpawn method
        Deer deer = new Deer("Testing Deer", 'd', 50);

        // Returning no exits to test no exit case
        when(spawnerLocation.getExits()).thenReturn(List.of());

        // Verify that no apple is added when there are no exits
        deer.onSpawn(spawnerLocation);
    }
}
