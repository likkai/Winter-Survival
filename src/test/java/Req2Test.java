import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.CommonAttributes;
import game.animals.*;
import game.fruits.Apple;
import game.fruits.YewBerry;
import game.grounds.ResponsiveYewBerryTree;
import game.grounds.Spawners;
import game.grounds.Swamps;
import game.statuses.PoisonStatus;
import game.weapons.Jaws;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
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

        // addActor should be called when animal is added to the map
        // No error should be thrown under normal condition
        try {
            verify(spawnerLocation).addActor(any());
        } catch (Exception e) {
            fail("addActor throws exception: " + e.getMessage());
        }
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
            verify(spawnerLocation, never()).addActor(any());
        } catch (Exception e) {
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

        // Verify that no apple is added and no errors when there are no exits
        deer.onSpawn(spawnerLocation);
    }

    /**
     * Test what would happen to the surrounding when a bear is spawned in a spawner.
     * This test focuses on checking whether fruits will spawn when the chance exceeds the threshold.
     */
    @Test
    public void testBearSpawnEffectWithFruit() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Exit exit1 = mock(Exit.class);
        Exit exit2 = mock(Exit.class);
        Exit exit3 = mock(Exit.class);
        Location exitLocation1 = mock(Location.class);
        Location exitLocation2 = mock(Location.class);
        Location exitLocation3 = mock(Location.class);
        Random random = mock(Random.class, withSettings().withoutAnnotations());

        when(spawnerLocation.getExits()).thenReturn(List.of(exit1, exit2, exit3));
        when(exit1.getDestination()).thenReturn(exitLocation1);
        when(exit2.getDestination()).thenReturn(exitLocation2);
        when(exit3.getDestination()).thenReturn(exitLocation3);

        // Return a low value to simulate high chance of spawning yewberries
        when(random.nextInt(100)).thenReturn(0);

        // Create a real Bear for calling its onSpawn method
        Bear bear = new Bear("Testing Bear", 'B', 200);
        bear.setRandom(random);

        // Verify that addItem is called appropriately based on random chance
        bear.onSpawn(spawnerLocation);
        verify(exitLocation1).addItem(argThat(item -> item instanceof YewBerry));
        verify(exitLocation2).addItem(argThat(item -> item instanceof YewBerry));
        verify(exitLocation3).addItem(argThat(item -> item instanceof YewBerry));
    }

    /**
     * Test what would happen to the surrounding when a bear is spawned in a spawner.
     * This test focuses on checking nothing will spawn when the chance is lower than the threshold.
     */
    @Test
    public void testBearSpawnEffectNoFruit() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Exit exit1 = mock(Exit.class);
        Exit exit2 = mock(Exit.class);
        Exit exit3 = mock(Exit.class);
        Location exitLocation1 = mock(Location.class);
        Location exitLocation2 = mock(Location.class);
        Location exitLocation3 = mock(Location.class);
        Random random = mock(Random.class, withSettings().withoutAnnotations());

        when(spawnerLocation.getExits()).thenReturn(List.of(exit1, exit2, exit3));
        when(exit1.getDestination()).thenReturn(exitLocation1);
        when(exit2.getDestination()).thenReturn(exitLocation2);
        when(exit3.getDestination()).thenReturn(exitLocation3);

        // Return a high value to simulate low chance of spawning yewberries
        when(random.nextInt(100)).thenReturn(100);

        // Create a real Bear for calling its onSpawn method
        Bear bear = new Bear("Testing Bear", 'B', 200);
        bear.setRandom(random);
        bear.onSpawn(spawnerLocation);

        // Verify that addItem is called appropriately based on random chance
        verify(exitLocation1, never()).addItem(argThat(item -> item instanceof YewBerry));
        verify(exitLocation2, never()).addItem(argThat(item -> item instanceof YewBerry));
        verify(exitLocation3, never()).addItem(argThat(item -> item instanceof YewBerry));
    }

    /**
     * Test what would happen to the surrounding when a bear is spawned in a spawner.
     * This test focuses on when there is no exit.
     */
    @Test
    public void testBearSpawnEffectNoExit() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Random random = mock(Random.class, withSettings().withoutAnnotations());

        when(spawnerLocation.getExits()).thenReturn(List.of());

        // Return a low value to simulate high chance of spawning yewberries
        when(random.nextInt(100)).thenReturn(0);

        // Create a real Bear for calling its onSpawn method
        Bear bear = new Bear("Testing Bear", 'B', 200);
        bear.setRandom(random);

        // Verify that no yewberries are added and no errors when there are no exits
        bear.onSpawn(spawnerLocation);
    }

    /**
     * Test what would happen to the surrounding when a wolf is spawned in a spawner.
     * This test focuses on when there are multiple exits and only one exit has the tree spawned.
     */
    @Test
    public void testWolfSpawnEffectNormal() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Exit exit1 = mock(Exit.class);
        Exit exit2 = mock(Exit.class);
        Location exitLocation1 = mock(Location.class);
        Location exitLocation2 = mock(Location.class);
        Ground ground1 = mock(Ground.class);
        Ground ground2 = mock(Ground.class);

        when(spawnerLocation.getExits()).thenReturn(List.of(exit1, exit2));
        when(exit1.getDestination()).thenReturn(exitLocation1);
        when(exit2.getDestination()).thenReturn(exitLocation2);
        when(exitLocation1.canActorEnter(any())).thenReturn(true);
        when(exitLocation2.canActorEnter(any())).thenReturn(true);
        when(exitLocation1.getGround()).thenReturn(ground1);
        when(exitLocation2.getGround()).thenReturn(ground2);
        when(ground1.hasAbility(Abilities.CANNOT_BE_GROWN_ON)).thenReturn(false);
        when(ground2.hasAbility(Abilities.CANNOT_BE_GROWN_ON)).thenReturn(false);

        // Create a real Wolf for calling its onSpawn method
        Wolf wolf = new Wolf("Testing Wolf", 'e', 100);
        wolf.onSpawn(spawnerLocation);

        // Verify that only one Responsive Yew Berry Tree is added to one of the exits
        int treeCount = 0;
        for (Location location : List.of(exitLocation1, exitLocation2)) {
            try {
                verify(location).setGround(argThat(ground -> ground instanceof ResponsiveYewBerryTree));
                treeCount++;
            } catch (AssertionError ignored) {
            }
        }
        assertEquals(1, treeCount, "Exactly one ResponsiveYewBerryTree should be added to one of the exits.");
    }

    /**
     * Test what would happen to the surrounding when a wolf is spawned in a spawner.
     * This test focuses on when there is no exit.
     */
    @Test
    public void testWolfSpawnEffectNoExit() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);

        when(spawnerLocation.getExits()).thenReturn(List.of());

        // Create a real Wolf for calling its onSpawn method
        Wolf wolf = new Wolf("Testing Wolf", 'e', 100);

        // Verify that no trees are added and no errors when there are no exits
        wolf.onSpawn(spawnerLocation);
    }

    /**
     * Test what would happen to the surrounding when a wolf is spawned in a spawner.
     * This test focuses on when there are multiple exits but those exits cannot be grown on.
     */
    @Test
    public void testWolfSpawnEffectInvalidGround() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Exit exit1 = mock(Exit.class);
        Exit exit2 = mock(Exit.class);
        Location exitLocation1 = mock(Location.class);
        Location exitLocation2 = mock(Location.class);
        Ground ground1 = mock(Ground.class);
        Ground ground2 = mock(Ground.class);

        when(spawnerLocation.getExits()).thenReturn(List.of(exit1, exit2));
        when(exit1.getDestination()).thenReturn(exitLocation1);
        when(exit2.getDestination()).thenReturn(exitLocation2);
        when(exitLocation1.getGround()).thenReturn(ground1);
        when(exitLocation2.getGround()).thenReturn(ground2);
        when(ground1.hasAbility(Abilities.CANNOT_BE_GROWN_ON)).thenReturn(true);
        when(ground2.hasAbility(Abilities.CANNOT_BE_GROWN_ON)).thenReturn(true);

        // Remain true because the main focus of this test is to check on the CANNOT_BE_GROWN_ON ability
        when(exitLocation1.canActorEnter(any())).thenReturn(true);
        when(exitLocation2.canActorEnter(any())).thenReturn(true);

        // Create a real Wolf for calling its onSpawn method
        Wolf wolf = new Wolf("Testing Wolf", 'e', 100);
        wolf.onSpawn(spawnerLocation);

        // Verify that no Responsive Yew Berry Tree is added to any of the exits
        for (Location location : List.of(exitLocation1, exitLocation2)) {
            verify(location, never()).setGround(argThat(ground -> ground instanceof ResponsiveYewBerryTree));
        }
    }

    /**
     * Test what would happen to the surrounding when a crocodile is spawned in a spawner.
     * This test focuses on when there is no actor nearby.
     */
    @Test
    public void testCrocodileSpawnEffectNoActor() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Exit exit = mock(Exit.class);
        Location exitLocation = mock(Location.class);
        Actor actor = mock(Actor.class);

        when(spawnerLocation.getExits()).thenReturn(List.of(exit));
        when(exit.getDestination()).thenReturn(exitLocation);
        when(exitLocation.getActor()).thenReturn(null);

        // Create a real Crocodile for calling its onSpawn method
        Crocodile crocodile = new Crocodile("Testing Crocodile", '<', 300);
        crocodile.onSpawn(spawnerLocation);

        // Verify that no poison status is added since there is no actor nearby
        verify(actor, never()).addStatus(any());
    }

    /**
     * Test what would happen to the surrounding when a crocodile is spawned in a spawner.
     * This test focuses on when there is an actor nearby.
     */
    @Test
    public void testCrocodileSpawnEffectOneActor() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Exit exit = mock(Exit.class);
        Location exitLocation = mock(Location.class);
        Actor actor = mock(Actor.class);

        when(spawnerLocation.getExits()).thenReturn(List.of(exit));
        when(exit.getDestination()).thenReturn(exitLocation);
        when(exitLocation.getActor()).thenReturn(actor);

        // Create a real Crocodile for calling its onSpawn method
        Crocodile crocodile = new Crocodile("Testing Crocodile", '<', 300);
        crocodile.onSpawn(spawnerLocation);

        // Verify that poison status is added to the nearby actor
        verify(actor).addStatus(argThat(status -> status instanceof PoisonStatus));
    }

    /**
     * Test what would happen to the surrounding when a crocodile is spawned in a spawner.
     * This test focuses on when there are many actors nearby.
     */
    @Test
    public void testCrocodileSpawnEffectManyActors() {
        // Create mocks for required classes
        Location spawnerLocation = mock(Location.class);
        Exit exit1 = mock(Exit.class);
        Exit exit2 = mock(Exit.class);
        Exit exit3 = mock(Exit.class);
        Location exitLocation1 = mock(Location.class);
        Location exitLocation2 = mock(Location.class);
        Location exitLocation3 = mock(Location.class);
        Actor actor1 = mock(Actor.class);
        Actor actor2 = mock(Actor.class);
        Actor actor3 = mock(Actor.class);

        when(spawnerLocation.getExits()).thenReturn(List.of(exit1, exit2, exit3));
        when(exit1.getDestination()).thenReturn(exitLocation1);
        when(exit2.getDestination()).thenReturn(exitLocation2);
        when(exit3.getDestination()).thenReturn(exitLocation3);
        when(exitLocation1.getActor()).thenReturn(actor1);
        when(exitLocation2.getActor()).thenReturn(actor2);
        when(exitLocation3.getActor()).thenReturn(actor3);

        // Create a real Crocodile for calling its onSpawn method
        Crocodile crocodile = new Crocodile("Testing Crocodile", '<', 300);
        crocodile.onSpawn(spawnerLocation);

        // Verify that poison status is added to all nearby actors
        verify(actor1).addStatus(argThat(status -> status instanceof PoisonStatus));
        verify(actor2).addStatus(argThat(status -> status instanceof PoisonStatus));
        verify(actor3).addStatus(argThat(status -> status instanceof PoisonStatus));
    }

    /**
     * Test the initialisation and dead of a crocodile.
     */
    @Test
    public void testCrocodileInit() {
        // Create mocks for required classes
        Action action = mock(Action.class);
        ActionList actionList = mock(ActionList.class);
        GameMap gameMap = mock(GameMap.class);
        Display display = mock(Display.class);

        // Use spy instead of mock here to test real methods
        Crocodile crocodile = spy(new Crocodile("Testing Crocodile", '<', 300));

        // Test the basic attributes of the crocodile
        assertEquals(300, crocodile.getAttribute(BaseAttributes.HEALTH));
        assertEquals(55, crocodile.getAttribute(CommonAttributes.WARMTH_LEVEL));
        assertInstanceOf(Jaws.class, crocodile.getIntrinsicWeapon());

        // Test what would happen if the crocodile is unconscious
        crocodile.hurt(Integer.MAX_VALUE);
        crocodile.playTurn(actionList, action, gameMap, display);
        verify(crocodile).unconscious(gameMap);
    }
}
