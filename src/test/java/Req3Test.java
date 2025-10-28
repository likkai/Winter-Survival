import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.*;
import game.Abilities;
import game.animals.Bear;
import game.effects.AnimalTrapEffect;
import game.effects.BombTrapEffect;
import game.effects.SpringTrapEffect;
import game.grounds.Snow;
import game.players.Player;
import game.statuses.ImmobilizedStatus;
import game.traps.Trap;
import game.traps.TrapAbilities;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class Req3Test {
    @Test
    public void validBombTrap(){
        GameMap map = mock(GameMap.class);
        Location locationOfBombTrap = mock(Location.class);
        Location locationBesideBombTrap = mock(Location.class);
        Actor target = mock(Actor.class);
        Actor victim = mock(Actor.class);

        when(locationOfBombTrap.map()).thenReturn(map);
        when(locationOfBombTrap.getNearbyLocations(2)).thenReturn(List.of(locationBesideBombTrap));

        when(locationOfBombTrap.containsAnActor()).thenReturn(true);
        when(locationOfBombTrap.getActor()).thenReturn(target);

        when(locationBesideBombTrap.containsAnActor()).thenReturn(true);
        when(locationBesideBombTrap.getActor()).thenReturn(victim);

        BombTrapEffect effect = new BombTrapEffect();
        String result = effect.apply(target, locationOfBombTrap);

        verify(target).hurt(40);
        verify(victim).hurt(40);
        assertNotNull(result);
        assertTrue(result.contains("bomb"));
    }

    @Test
    public void validAnimalTrapForNonPlayer(){
        Actor animal = new Bear("TestBear", 'B', 200);
        Location locationOfAnimalTrap = mock(Location.class);

        AnimalTrapEffect effect = new AnimalTrapEffect();
        String result = effect.apply(animal, locationOfAnimalTrap);

        assertFalse(animal.hasAbility(Abilities.IS_PLAYER));
        assertTrue(animal.hasAbility(TrapAbilities.IMMOBILIZED));
        assertTrue(animal.hasStatus(ImmobilizedStatus.class));
        assertNotNull(result);
        assertTrue(result.contains("successfully"));
    }

    @Test
    public void validAnimalTrapForPlayer(){
        Actor player = new Player("TestPlayer",'p',100);
        Location locationOfAnimalTrap = mock(Location.class);

        AnimalTrapEffect effect = new AnimalTrapEffect();
        String result = effect.apply(player, locationOfAnimalTrap);

        assertTrue(player.hasAbility(Abilities.IS_PLAYER));
        assertFalse(player.hasAbility(TrapAbilities.IMMOBILIZED));
        assertFalse(player.hasStatus(ImmobilizedStatus.class));
        assertNotNull(result);
        assertTrue(result.contains("doesn't"));
    }

    @Test
    public void validSpringTrap() throws Exception {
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

        Trap springTrap = new Trap('S', "Spring trap", SpringTrapEffect::new) {};
        Location locationOfSpringTrap = testMap.at(3,3);
        locationOfSpringTrap.setGround(springTrap);

        Actor target = new Player("TestPlayer", 'p', 100);
        world.addPlayer(target, locationOfSpringTrap);

        SpringTrapEffect effect = new SpringTrapEffect();
        String result = effect.apply(target, locationOfSpringTrap);

        assertNotNull(result);
        assertTrue(result.contains("thrown"));
        Location newPlayerLocation = testMap.locationOf(target);
        assertFalse(newPlayerLocation.x() == 3 && newPlayerLocation.y() == 3);
    }
}