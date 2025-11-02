
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.BeaconAction;
import game.animals.Bear;
import game.beacons.*;
import game.capabilities.Beaconable;
import game.effects.BeaconBlockEffect;
import game.effects.BeaconDamageBuffEffect;
import game.effects.BeaconHealEffect;
import game.fruits.Apple;
import game.fruits.Hazelnut;
import game.fruits.YewBerry;
import game.grounds.ForceField;
import game.grounds.Snow;
import game.players.Player;
import game.statuses.DamageBuffStatus;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * A class to represent the unit test for requirement 4 - Beacon
 * @author Lim Kian Bong
 * @version 1.0.0
 */
class Req4Test {

    /**
     * Test to see if allowableAction will return BeaconAction if there's no beaconable in inventory
     */
    @Test
    public void nullBeaconEffectTest()
    {
        Beacon beacon = new BeaconA();

        Actor actor = mock(Actor.class);
        Location location = mock(Location.class);

        when(location.getActor()).thenReturn(actor);
        when(actor.getItemInventoryAs(Beaconable.class)).thenReturn(List.of());

        ActionList actionList = beacon.allowableActions(actor,location,"");
        assertEquals(0, actionList.size());
    }

    /**
     * Test to see if BeaconAction using Apple correctly sets BeaconHealEffect into BeaconA
     */
    @Test
    public void normalBeaconHealEffectTest()
    {
        Beacon beacon = new BeaconA();
        Beaconable apple = new Apple();
        Action action = new BeaconAction(apple);

        Actor actor = mock(Actor.class);
        GameMap gameMap = mock(GameMap.class);
        Location location = mock(Location.class);
        when(gameMap.locationOf(actor)).thenReturn(location);
        when(location.getGroundAs(Beacon.class)).thenReturn(beacon);

        action.execute(actor, gameMap);

        assertEquals(beacon.getBeaconEffect(), Apple.getBeaconEffect());

    }

    /**
     *  Test to see if BeaconAction using YewBerry correctly sets BeaconBlockEffect into BeaconA
     */
    @Test
    public void normalBeaconBlockTest()
    {
        Beacon beacon = new BeaconA();
        Beaconable yewBerry = new YewBerry();
        Action action = new BeaconAction(yewBerry);

        Actor actor = mock(Actor.class);
        GameMap gameMap = mock(GameMap.class);
        Location location = mock(Location.class);
        when(gameMap.locationOf(actor)).thenReturn(location);
        when(location.getGroundAs(Beacon.class)).thenReturn(beacon);

        action.execute(actor, gameMap);

        assertEquals(beacon.getBeaconEffect(), YewBerry.getBeaconEffect());

    }

    /**
     * Test to see if BeaconAction using Hazelnut correctly sets BeaconDamageBuffEffect into BeaconA
     */
    @Test
    public void normalBeaconDamageBuffEffectTest()
    {
        Beacon beacon = new BeaconA();
        Beaconable hazelnut = new Hazelnut();
        Action action = new BeaconAction(hazelnut);

        Actor actor = mock(Actor.class);
        GameMap gameMap = mock(GameMap.class);
        Location location = mock(Location.class);
        when(gameMap.locationOf(actor)).thenReturn(location);
        when(location.getGroundAs(Beacon.class)).thenReturn(beacon);

        action.execute(actor, gameMap);

        assertEquals(beacon.getBeaconEffect(), Hazelnut.getBeaconEffect());
    }




    /**
     *  Test to see if DamageBuffStatus will be applied for player that is in Beacon radius which
     *  has BeaconDamageBuffEffect
     */
    @Test
    public void PlayerBeaconDamageBuffEffectTest()
    {
        Beacon beacon = new BeaconA();
        beacon.setBeaconEffect(new BeaconDamageBuffEffect());
        Player player = new Player("Explorer", 'ඞ', 100);

        Location location = mock(Location.class);
        when(location.getNearbyLocations(3)).thenReturn(List.of(location));
        when(location.containsAnActor()).thenReturn(true);
        when(location.getActor()).thenReturn(player);

        beacon.tick(location);
        assertTrue(player.hasStatus(DamageBuffStatus.class));

    }

    /**
     *     Test to see if DamageBuffStatus will be applied for non player that is in Beacon radius which
     *     has BeaconDamageBuffEffect
     */
    @Test
    public void NonPlayerBeaconDamageBuffEffectTest()
    {
        Beacon beacon = new BeaconA();
        beacon.setBeaconEffect(new BeaconDamageBuffEffect());
        Bear bear = new Bear("Bear",'B',200);

        Location location = mock(Location.class);
        when(location.getNearbyLocations(3)).thenReturn(List.of(location));
        when(location.containsAnActor()).thenReturn(true);
        when(location.getActor()).thenReturn(bear);

        beacon.tick(location);
        assertFalse(bear.hasStatus(DamageBuffStatus.class));

    }

    /**
     *  Test to see if DamageBuffStatus will be applied for player that is outside Beacon radius which
     *  has BeaconDamageBuffEffect
     */


    @Test
    public void PlayerOutsideRadiusBeaconDamageBuffEffectTest()
    {
        Beacon beacon = new BeaconA();
        beacon.setBeaconEffect(new BeaconDamageBuffEffect());
        Player player = new Player("Explorer", 'ඞ', 100);
        Location location = mock(Location.class);
        when(location.getNearbyLocations(3)).thenReturn(List.of());
        beacon.tick(location);
        assertFalse(player.hasStatus(DamageBuffStatus.class));

    }


    /**
     *Test to see if healing will be applied for non player that is in Beacon radius which
     *has BeaconHealEffect
     */
    @Test
    public void NonPlayerBeaconHealEffectTest()
    {
        Beacon beacon = new BeaconA();
        beacon.setBeaconEffect(new BeaconHealEffect());
        Bear bear = new Bear("Bear",'B',200);
        bear.hurt(5);
        Location location = mock(Location.class);
        when(location.getActor()).thenReturn(bear);
        when(location.getNearbyLocations(anyInt())).thenReturn(List.of(location));
        when(location.containsAnActor()).thenReturn(true);

        beacon.tick(location);
        assertEquals(195, bear.getAttribute(BaseAttributes.HEALTH));

    }



    /**
     *  Test to see if healing will be applied for player that is in Beacon radius which
     *  has BeaconHealEffect
     */
    @Test
    public void PlayerBeaconHealEffectTest()
    {
        Beacon beacon = new BeaconA();
        beacon.setBeaconEffect(new BeaconHealEffect());
        Player player = new Player("Explorer", 'ඞ', 100);
        player.hurt(10);
        Location location = mock(Location.class);
        when(location.getActor()).thenReturn(player);
        when(location.getNearbyLocations(5)).thenReturn(List.of());
        when(location.containsAnActor()).thenReturn(true);

        beacon.tick(location);
        assertEquals(95, player.getAttribute(BaseAttributes.HEALTH));
    }



    /**
     *     Test to see if healing will be applied for player that is outside Beacon radius which
     *     has BeaconHealEffect
     */
    @Test
    public void PlayerOutsideRadiusBeaconHealEffectTest() {
        Beacon beacon = new BeaconA();
        beacon.setBeaconEffect(new BeaconHealEffect());
        Player player = new Player("Explorer", 'ඞ', 100);
        player.hurt(10);
        Location location = mock(Location.class);
        when(location.containsAnActor()).thenReturn(false);
        beacon.tick(location);
        assertEquals(90, player.getAttribute(BaseAttributes.HEALTH));
    }

    /**
     * Test to see if forcefield change to Snow after 3 turns
     */
    @Test
    public void ForceFieldTest()
    {
        Ground forceField = new ForceField(false);
        GameMap map = mock(GameMap.class);
        Location location = new Location(map,1,1);
        location.setGround(forceField);
        assertEquals(forceField, location.getGround());
        forceField.tick(location);
        assertEquals(forceField, location.getGround());
        forceField.tick(location);
        forceField.tick(location);
        forceField.tick(location);
        assertEquals(Snow.class, location.getGround().getClass());

    }

    /**
     * Test to see if forcefield is created for beacon with BeaconBlockEffect
     */
    @Test
    public void BeaconBlockEffectTest() throws Exception {

        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);
        groundCreator.registerGround('&', BeaconA::new);
        List<String> map = Arrays.asList(
                ".......",
                ".......",
                ".......",
                "...&...",
                ".......",
                ".......",
                "......."
        );
        GameMap gameMap = new GameMap("Plains", groundCreator, map);

        Location location = gameMap.at(3,3);
        assertEquals(BeaconA.class, location.getGround().getClass());

        Beacon beacon = location.getGroundAs(Beacon.class);
        beacon.setBeaconEffect(new BeaconBlockEffect());
        beacon.tick(location);

        List<Location> outermostRadius = new ArrayList<>();
        List<Location> innermostRadius = new ArrayList<>();
        int currentX = location.x();
        int currentY = location.y();

        int minX = Math.max(location.map().getXRange().min(), currentX - 3);
        int maxX = Math.min(location.map().getXRange().max(), currentX + 3);
        int minY = Math.max(location.map().getYRange().min(), currentY - 3);
        int maxY = Math.min(location.map().getYRange().max(), currentY + 3);

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                Location loc = location.map().at(x, y);
                if (x == minX || x == maxX || y == minY || y == maxY) {
                    outermostRadius.add(loc);
                } else {
                    if (x != currentX || y != currentY) {
                        innermostRadius.add(loc);
                    }
                }
            }
        }
        for (Location outermostLocation : outermostRadius) {
            assertEquals(ForceField.class, outermostLocation.getGround().getClass());
        }
        for (Location innermostLocation : innermostRadius) {
            assertEquals(Snow.class, innermostLocation.getGround().getClass());
        }
        assertEquals(BeaconA.class, location.getGround().getClass());
    }
}
