import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import game.Abilities;
import game.animals.Bear;
import game.effects.AnimalTrapEffect;
import game.effects.BombTrapEffect;
import game.effects.SpringTrapEffect;
import game.grounds.HazelnutTree;
import game.grounds.Snow;
import game.players.Player;
import game.statuses.ImmobilizedStatus;
import game.traps.Trap;
import game.traps.TrapAbilities;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * A class to represent the unit test for requirement 3
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
class Req3Test {

    /**
     * A method to test if the bomb trap is working correctly
     */
    @Test
    public void validBombTrap(){
        // Sets up the target, victim and the location of the trap
        GameMap map = mock(GameMap.class);
        Location locationOfBombTrap = mock(Location.class);
        Location locationBesideBombTrap = mock(Location.class);
        Actor target = mock(Actor.class);
        Actor victim = mock(Actor.class);

        when(locationOfBombTrap.map()).thenReturn(map);
        when(locationOfBombTrap.getNearbyLocations(2)).thenReturn(List.of(locationBesideBombTrap));

        // Adds the target on the trap
        when(locationOfBombTrap.containsAnActor()).thenReturn(true);
        when(locationOfBombTrap.getActor()).thenReturn(target);

        // Adds victims that are around the trap
        when(locationBesideBombTrap.containsAnActor()).thenReturn(true);
        when(locationBesideBombTrap.getActor()).thenReturn(victim);

        BombTrapEffect effect = new BombTrapEffect();
        String result = effect.apply(target, locationOfBombTrap);

        // Checks for the results
        verify(target).hurt(40);
        verify(victim).hurt(40);
        assertNotNull(result);
        assertTrue(result.contains("bomb"));
    }

    /**
     * A method to test if the bomb trap is working for invalid options
     */
    @Test
    public void invalidBombTrap(){
        // Sets up the map and the location of the trap
        GameMap map = mock(GameMap.class);
        Location locationOfBombTrap = mock(Location.class);

        when(locationOfBombTrap.map()).thenReturn(map);
        when(locationOfBombTrap.getNearbyLocations(2)).thenReturn(List.of());
        when(locationOfBombTrap.containsAnActor()).thenReturn(false);

        // Checks for the results
        BombTrapEffect effect = new BombTrapEffect();
        String result = effect.apply(null, locationOfBombTrap);
        assertNotNull(result);
        assertTrue(result.contains("Invalid"));
    }

    /**
     * A method to test if the animal trap is working correctly for non-player
     */
    @Test
    public void validAnimalTrapForNonPlayer(){
        // Sets up the target and the location of the trap
        Actor animal = new Bear("TestBear", 'B', 200);
        Location locationOfAnimalTrap = mock(Location.class);

        AnimalTrapEffect effect = new AnimalTrapEffect();
        String result = effect.apply(animal, locationOfAnimalTrap);

        // Checks for the results
        assertFalse(animal.hasAbility(Abilities.IS_PLAYER));
        assertTrue(animal.hasAbility(TrapAbilities.IMMOBILIZED));
        assertTrue(animal.hasStatus(ImmobilizedStatus.class));
        assertNotNull(result);
        assertTrue(result.contains("successfully"));
    }

    /**
     * A method to test if the animal trap is working correctly for player
     */
    @Test
    public void validAnimalTrapForPlayer(){
        // Sets up the target and the location of the trap
        Actor player = new Player("TestPlayer",'p',100);
        Location locationOfAnimalTrap = mock(Location.class);

        AnimalTrapEffect effect = new AnimalTrapEffect();
        String result = effect.apply(player, locationOfAnimalTrap);

        // Checks for the results
        assertTrue(player.hasAbility(Abilities.IS_PLAYER));
        assertFalse(player.hasAbility(TrapAbilities.IMMOBILIZED));
        assertFalse(player.hasStatus(ImmobilizedStatus.class));
        assertNotNull(result);
        assertTrue(result.contains("doesn't"));
    }

    /**
     * A method to test if the correctness of ImmobilizedStatus
     */
    @Test
    public void validImmobilizedStatus(){
        // Sets up the target and the location of the trap
        Actor animal = new Bear("TestBear", 'B', 200);
        Location locationOfAnimalTrap = mock(Location.class);

        when(locationOfAnimalTrap.containsAnActor()).thenReturn(true);
        when(locationOfAnimalTrap.getActor()).thenReturn(animal);

        // Add the immobilized status to the animal
        ImmobilizedStatus status = new ImmobilizedStatus();
        animal.enableAbility(TrapAbilities.IMMOBILIZED);
        animal.addStatus(status);

        // Check if the animal has the status before iterating it
        assertTrue(animal.hasAbility(TrapAbilities.IMMOBILIZED));
        assertTrue(animal.hasStatus(ImmobilizedStatus.class));

        for(int i = 0; i < 5; i++){
            status.tickStatus(animal, locationOfAnimalTrap);
        }

        // Checks for the final results
        assertFalse(animal.hasAbility(TrapAbilities.IMMOBILIZED));
        assertFalse(status.isStatusActive());
    }

    /**
     * A method to test if the spring trap is working correctly
     */
    @Test
    public void validSpringTrap() throws Exception {
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);
        List<String> map = Arrays.asList(
                ".....",
                ".....",
                ".....",
                ".....",
                "....."
        );
        GameMap testMap = new GameMap("TestMap", groundCreator, map);
        World world = new World(new Display()) {};
        world.addGameMap(testMap);

        Trap springTrap = new Trap('S', "Spring trap", SpringTrapEffect::new) {};
        Location locationOfSpringTrap = testMap.at(3,3);
        locationOfSpringTrap.setGround(springTrap);

        Actor target = new Player("TestPlayer", 'p', 100);
        world.addPlayer(target, locationOfSpringTrap);

        SpringTrapEffect effect = new SpringTrapEffect();
        String result = effect.apply(target, locationOfSpringTrap);

        // Checks for the results
        assertNotNull(result);
        assertTrue(result.contains("thrown"));
        Location newPlayerLocation = testMap.locationOf(target);
        assertFalse(newPlayerLocation.x() == 3 && newPlayerLocation.y() == 3);
    }

    /**
     * A method to test if the spring trap is working when there are no exits
     */
    @Test
    public void noExitSpringTrap() {
        Location locationOfSpringTrap = mock(Location.class);
        when(locationOfSpringTrap.getExits()).thenReturn(List.of());
        Actor target = new Player("TestPlayer", 'p', 100);

        SpringTrapEffect effect = new SpringTrapEffect();
        String result = effect.apply(target, locationOfSpringTrap);

        // Checks for the results
        assertNotNull(result);
        assertTrue(result.contains("no way to go"));
    }

    /**
     * A method to test if the spring trap is working when all the location beside the
     * trap is blocked
     */
    @Test
    public void blockedSpringTrap() throws Exception {
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.',Snow::new);
        List<String> map = Arrays.asList(
                ".....",
                ".....",
                ".....",
                ".....",
                "....."
        );
        GameMap testMap = new GameMap("TestMap", groundCreator, map);
        World world = new World(new Display()) {};
        world.addGameMap(testMap);

        // Setting up the trees to block
        testMap.at(2,2).setGround(new HazelnutTree());
        testMap.at(2,3).setGround(new HazelnutTree());
        testMap.at(2,4).setGround(new HazelnutTree());
        testMap.at(3,2).setGround(new HazelnutTree());
        testMap.at(3,4).setGround(new HazelnutTree());
        testMap.at(4,2).setGround(new HazelnutTree());
        testMap.at(4,3).setGround(new HazelnutTree());
        testMap.at(4,4).setGround(new HazelnutTree());

        // Setting up the trap
        Trap springTrap = new Trap('S', "Spring trap", SpringTrapEffect::new) {};
        Location locationOfSpringTrap = testMap.at(3,3);
        locationOfSpringTrap.setGround(springTrap);

        // Setting up the target to step on the trap
        Actor target = new Player("TestPlayer", 'p', 100);
        world.addPlayer(target, locationOfSpringTrap);

        SpringTrapEffect effect = new SpringTrapEffect();
        String result = effect.apply(target, locationOfSpringTrap);

        // Checks for the results
        assertNotNull(result);
        assertTrue(result.contains("no way to go"));
        Location newPlayerLocation = testMap.locationOf(target);
        assertTrue(newPlayerLocation.x() == 3 && newPlayerLocation.y() == 3);
    }

    /**
     * A method to test if the trap is removed after triggering it
     */
    @Test
    public void validTrapRemoval(){
        GameMap map = mock(GameMap.class);
        Location locationOfBombTrap = mock(Location.class);
        Actor target = mock(Actor.class);

        // Adds the target on the trap
        when(locationOfBombTrap.map()).thenReturn(map);
        when(locationOfBombTrap.containsAnActor()).thenReturn(true);
        when(locationOfBombTrap.getActor()).thenReturn(target);

        Trap bombTrap = new Trap('B', "Bomb trap", BombTrapEffect::new) {};
        String result = bombTrap.trapped(target, locationOfBombTrap);

        // Checks for the results
        assertNotNull(result);
        assertTrue(result.contains("bomb"));
        verify(locationOfBombTrap).setGround(any(Snow.class));
    }
}
