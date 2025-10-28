import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.effects.AnimalTrapEffect;
import game.effects.BombTrapEffect;
import game.effects.SpringTrapEffect;
import game.effects.TrapEffect;
import game.statuses.ImmobilizedStatus;
import game.traps.Trap;
import game.traps.TrapAbilities;
import org.junit.jupiter.api.Test;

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
    }

    @Test
    public void validAnimalTrapForNonPlayer(){
        Actor animal = mock(Actor.class);
        Location locationOfAnimalTrap = mock(Location.class);

        when(animal.getItemInventoryAs(any())).thenReturn(List.of());
        when(animal.getItemInventory()).thenReturn(List.of());

        when(animal.hasAbility(Abilities.IS_PLAYER)).thenReturn(false);

        AnimalTrapEffect effect = new AnimalTrapEffect();
        String result = effect.apply(animal, locationOfAnimalTrap);

        verify(animal).enableAbility(TrapAbilities.IMMOBILIZED);
        verify(animal).addStatus(any(ImmobilizedStatus.class));
        assertNotNull(result);
    }

    @Test
    public void validAnimalTrapForPlayer(){
        Actor player = mock(Actor.class);
        Location locationOfAnimalTrap = mock(Location.class);

        when(player.getItemInventoryAs(any())).thenReturn(List.of());
        when(player.getItemInventory()).thenReturn(List.of());

        when(player.hasAbility(Abilities.IS_PLAYER)).thenReturn(true);

        AnimalTrapEffect effect = new AnimalTrapEffect();
        String result = effect.apply(player, locationOfAnimalTrap);

        verify(player,never()).enableAbility(TrapAbilities.IMMOBILIZED);
        verify(player,never()).addStatus(any(ImmobilizedStatus.class));
        assertNotNull(result);
    }

    @Test
    public void validSpringTrap(){
        GameMap map = mock(GameMap.class);
        Location locationOfBomb = mock(Location.class);
        Location locationBesideBomb = mock(Location.class);
        Actor target = mock(Actor.class);
        Actor victim = mock(Actor.class);

        when(locationOfBomb.map()).thenReturn(map);
        when(locationOfBomb.getNearbyLocations(2)).thenReturn(List.of(locationBesideBomb));

        when(locationOfBomb.containsAnActor()).thenReturn(true);
        when(locationOfBomb.getActor()).thenReturn(target);

        when(locationBesideBomb.containsAnActor()).thenReturn(true);
        when(locationBesideBomb.getActor()).thenReturn(victim);

        BombTrapEffect effect = new BombTrapEffect();

        String result = effect.apply(target, locationOfBomb);

        verify(target).hurt(40);
        verify(victim).hurt(40);
        assertNotNull(result);
    }


}