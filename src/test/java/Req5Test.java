import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.items.Meat;
import game.items.Edible;
import game.fruits.YewBerry;
import game.npc.FruitTrader;
import game.npc.MeatTrader;
import game.npc.TradeType;
import game.players.Player;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;

/**
 * A class to represent the unit test for requirement 5 - Trader
 * @author Ethan Yeng Ke Zhong
 * @version 1.0.0
 */
public class Req5Test {

    /**
     * Meat Constructor should have the correct ability when initialised
     */
    @Test
    public void meatFlagsTest() {
        Meat raw = new Meat("Raw Meat", '~', true, Edible.RAW);
        Meat cooked = new Meat("Cooked Meat", '~', true, Edible.COOKED);

        assertTrue(raw.hasAbility(Edible.RAW), "Raw meat must have RAW ability");
        assertFalse(raw.hasAbility(Edible.COOKED), "Raw meat must not have COOKED ability");

        assertTrue(cooked.hasAbility(Edible.COOKED), "Cooked meat must have COOKED ability");
        assertFalse(cooked.hasAbility(Edible.RAW), "Cooked meat must not have RAW ability");

        assertTrue(raw.hasAbility(TradeType.MEAT), "Meat must be tagged as TradeType.MEAT");
        assertTrue(cooked.hasAbility(TradeType.MEAT), "Cooked meat must also be TradeType.MEAT");
    }

    /**
     * FruitTrader should remove one raw meat from player inventory and give the player 3 YewBerries
     * or however many set beforehand.
     */
    @Test
    public void fruitTraderGivesFruitsForMeat() {
        Player player = new Player("Tester", 'T', 100);
        Meat raw = new Meat("Raw Meat", '~', true, Edible.RAW);
        player.addItemToInventory(raw);

        FruitTrader trader = new FruitTrader();
        String result = trader.performTrade(player, raw, mock(GameMap.class));

        // after trade, raw meat should be removed and 3 YewBerries added
        int berryCount = 0;
        for (Item item : player.getItemInventory()) {
            if (item.getClass().getSimpleName().equals("YewBerry")) {
                berryCount++;
            }
        }

        // one more check
        assertEquals(3, berryCount, "Player should receive 3 YewBerries from the FruitTrader");
        assertFalse(player.getItemInventory().contains(raw), "Raw meat should be removed from player's inventory");
        assertNotNull(result);
        assertTrue(result.toLowerCase().contains("pleasure") || result.toLowerCase().contains("received"),
                "Result text should indicate a successful trade");
    }

    /**
     * MeatTrader should only accept raw meat and return cooked meat/steak and should refuse already-cooked meat/steak.
     */
    @Test
    public void meatTraderRawToCookedAndRejectCookedTest() {
        Player player = new Player("Chef", 'C', 100);
        Meat raw = new Meat("Raw Meat", '~', true, Edible.RAW);
        Meat cooked = new Meat("Cooked Meat", '~', true, Edible.COOKED);
        MeatTrader mt = new MeatTrader();

        // raw meat removed and cooked meat added
        player.addItemToInventory(raw);
        String r1 = mt.performTrade(player, raw, mock(GameMap.class));
        assertFalse(player.getItemInventory().contains(raw), "Raw meat should have been removed after trade");
        boolean hasCookedNow = player.getItemInventory().stream().anyMatch(i -> i.hasAbility(Edible.COOKED));
        assertTrue(hasCookedNow, "Player should receive cooked meat from the MeatTrader");
        assertNotNull(r1);

        // clear inventory
        for (Item item : List.copyOf(player.getItemInventory())) {
            player.removeItemFromInventory(item);
        }

        // check if trader takes cooked meat
        player.addItemToInventory(cooked);
        String r2 = mt.performTrade(player, cooked, mock(GameMap.class));
        assertTrue(player.getItemInventory().contains(cooked), "Cooked meat should remain in inventory after refusal");
        assertTrue(r2.toLowerCase().contains("only want to trade for raw") || r2.toLowerCase().contains("only want"),
                "Response should indicate refusal for cooked meat");
    }

    /**
     * Ensure TradeAction shows up in MenuList when Player is Near Trader
     */
    @Test
    public void meatAllowableActionsAddsTradeActionWhenTraderAdjacent() {
        // real player & meat & trader for IO issues
        Player player = new Player("Buyer", 'B', 100);
        Meat raw = new Meat("Raw Meat", '~', true, Edible.RAW);
        player.addItemToInventory(raw);
        FruitTrader fruitTrader = new FruitTrader();

        // mock GameMap but use real Location instances that hold a reference to that map
        GameMap map = mock(GameMap.class);

        // create real Locations tied to the mocked map to get exits
        Location ownerLoc = new Location(map, 2, 2);
        Location traderLoc = new Location(map, 2, 3);
        Exit exit = mock(Exit.class);
        when(exit.getDestination()).thenReturn(traderLoc);

        // temporary copy for reference
        Location ownerLocSpy = spy(ownerLoc);
        doReturn(List.of(exit)).when(ownerLocSpy).getExits();
        when(map.locationOf(player)).thenReturn(ownerLocSpy);

        // now set up the GameMap so that the trader location appears to contain an actor
        when(map.isAnActorAt(traderLoc)).thenReturn(true);
        when(map.getActorAt(traderLoc)).thenReturn(fruitTrader);

        ActionList actions = raw.allowableActions(player, map);

        boolean hasTrade = false;
        for (Action a : actions) {
            if (a != null && a.getClass().getSimpleName().equals("TradeAction")) {
                hasTrade = true;
                break;
            }
        }

        assertTrue(hasTrade, "allowableActions from Meat class must include a TradeAction when a Trader is adjacent");
    }

    /**
     * playTurn method in Trader should return failsafe dialogue without
     * relying on GeminiAPI just in case it has error
     */
    @Test
    public void traderPlayTurnReturnsDialogueActionWhenPlayerNearby() {
        Player player = new Player("Nearby", 'N', 100);
        FruitTrader fruitTrader = new FruitTrader();

        GameMap map = mock(GameMap.class);
        Location traderLoc = mock(Location.class);
        Exit exit = mock(Exit.class);
        Location playerLoc = mock(Location.class);

        // trader location
        when(map.locationOf(fruitTrader)).thenReturn(traderLoc);

        // set up exits
        when(traderLoc.getExits()).thenReturn(List.of(exit));
        when(exit.getDestination()).thenReturn(playerLoc);

        // player Location
        when(playerLoc.containsAnActor()).thenReturn(true);
        when(playerLoc.getActor()).thenReturn(player);
        player.enableAbility(game.Abilities.IS_PLAYER);

        Action action = fruitTrader.playTurn(mock(ActionList.class), null, map, null);
        assertNotNull(action, "playTurn must return a non-null Action when player is nearby");
        assertEquals("DialogueAction",  action.getClass().getSimpleName(),  "Trader should return DialogueAction when Actor is near");
        String result = action.execute(player, map);
        assertNotNull(result);
        assertFalse(result.trim().isEmpty(), "execute method in DialogueAction must return a non-empty message");
    }
}
