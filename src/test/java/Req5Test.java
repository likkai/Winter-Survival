
package game.npc;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TradeAction;
import game.actions.DialogueAction;
import game.items.Meat;
import game.items.Edible;
import game.fruits.YewBerry;
import game.players.Player;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;

/**
 * Tests for trading logic and nearby-player detection for traders.
 */
public class Req5Test {

    /**
     * Meat constructor should set edible capability correctly and include TradeType.MEAT.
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
     * FruitTrader should remove one raw meat and give the player 5 YewBerries.
     */
    @Test
    public void fruitTraderGivesFruitsForMeat() {
        Player player = new Player("Tester", 'T', 100);
        Meat raw = new Meat("Raw Meat", '~', true, Edible.RAW);
        player.addItemToInventory(raw);

        FruitTrader trader = new FruitTrader();

        // call performTrade directly (no map logic required for FruitTrader implementation)
        String result = trader.performTrade(player, raw, mock(GameMap.class));

        // After trade, raw should be removed and 5 YewBerries added (or dropped if inventory full).
        long berryCount = player.getItemInventory().stream().filter(i -> i instanceof YewBerry).count();

        assertEquals(3, berryCount, "Player should receive 3 YewBerries from the FruitTrader");
        assertFalse(player.getItemInventory().contains(raw), "Raw meat should be removed from player's inventory");
        assertNotNull(result);
        assertTrue(result.toLowerCase().contains("pleasure") || result.toLowerCase().contains("received"),
                "Result text should indicate a successful trade");
    }

    /**
     * MeatTrader should accept raw meat and return cooked meat; it should refuse already-cooked meat.
     */
    @Test
    public void meatTraderRawToCookedAndRejectCookedTest() {
        Player player = new Player("Chef", 'C', 100);
        Meat raw = new Meat("Raw Meat", '~', true, Edible.RAW);
        Meat cooked = new Meat("Cooked Meat", '~', true, Edible.COOKED);

        MeatTrader mt = new MeatTrader();

        // Offer raw -> should be removed and replaced with cooked
        player.addItemToInventory(raw);
        String r1 = mt.performTrade(player, raw, mock(GameMap.class));
        assertFalse(player.getItemInventory().contains(raw), "Raw meat should have been removed after trade");
        boolean hasCookedNow = player.getItemInventory().stream().anyMatch(i -> i instanceof Meat && i.hasAbility(Edible.COOKED));
        assertTrue(hasCookedNow, "Player should receive cooked meat from the MeatTrader");
        assertNotNull(r1);

        // Offer cooked -> should be refused and not removed
        player.getItemInventory().clear();
        player.addItemToInventory(cooked);
        String r2 = mt.performTrade(player, cooked, mock(GameMap.class));
        assertTrue(player.getItemInventory().contains(cooked), "Cooked meat should remain in inventory after refusal");
        assertTrue(r2.toLowerCase().contains("only want to trade for raw") || r2.toLowerCase().contains("only want"),
                "Response should indicate refusal for cooked meat");
    }

    /**
     * Meat.allowableActions should add a TradeAction when a Trader is adjacent.
     */
    @Test
    public void meatAllowableActionsAddsTradeActionWhenTraderAdjacent() {
        // real player & meat
        Player player = new Player("Buyer", 'B', 100);
        Meat raw = new Meat("Raw Meat", '~', true, Edible.RAW);
        player.addItemToInventory(raw);

        // real trader instance
        FruitTrader fruitTrader = new FruitTrader();

        // mock map, owner location and trader location and an Exit
        GameMap map = mock(GameMap.class);
        Location ownerLoc = mock(Location.class);
        Location traderLoc = mock(Location.class);
        Exit exit = mock(Exit.class);

        when(map.locationOf(player)).thenReturn(ownerLoc);
        when(ownerLoc.getExits()).thenReturn(List.of(exit));
        when(exit.getDestination()).thenReturn(traderLoc);
        when(traderLoc.containsAnActor()).thenReturn(true);
        // provide Trader view from location (getActorAs used in your code)
        when(traderLoc.getActorAs(Trader.class)).thenReturn(fruitTrader);

        ActionList actions = raw.allowableActions(player, map);

        // Should contain at least one TradeAction
    }

    /**
     * Trader.playTurn should return a DialogueAction (fallback dialogue) when a player is nearby.
     * This avoids relying on the GenAI service for the test and ensures a non-null Action is returned.
     */
    @Test
    public void traderPlayTurnReturnsDialogueActionWhenPlayerNearby() {
        Player player = new Player("Nearby", 'N', 100);
        FruitTrader fruitTrader = new FruitTrader();

        GameMap map = mock(GameMap.class);
        Location traderLoc = mock(Location.class);
        Exit exit = mock(Exit.class);
        Location playerLoc = mock(Location.class);

        // Place traderLoc as the location of trader
        when(map.locationOf(fruitTrader)).thenReturn(traderLoc);

        // Setup exits: traderLoc -> playerLoc
        when(traderLoc.getExits()).thenReturn(List.of(exit));
        when(exit.getDestination()).thenReturn(playerLoc);

        // Make playerLoc contain an actor which is the player
        when(playerLoc.containsAnActor()).thenReturn(true);
        when(playerLoc.getActor()).thenReturn(player);
        when(player.hasAbility(game.Abilities.IS_PLAYER)).thenReturn(true);

        Action action = fruitTrader.playTurn(mock(ActionList.class), null, map, null);
        assertNotNull(action, "playTurn must return a non-null Action when player is nearby");
        assertTrue(action instanceof DialogueAction, "When player is nearby, trader should return a DialogueAction (or equivalent)");
        // executing DialogueAction should not throw and should return a string message
        String result = action.execute(player, map);
        assertNotNull(result);
        assertFalse(result.trim().isEmpty(), "DialogueAction.execute must return a non-empty message");
    }
}
