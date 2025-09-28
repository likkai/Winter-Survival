package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import game.items.TeleDoor;
import game.items.TeleportCube;
import game.items.TeleportationCircle;
import game.animals.Bear;
import game.animals.Deer;
import game.animals.Wolf;
import game.grounds.HazelnutTree;
import game.grounds.Snow;
import game.grounds.WildAppleTree;
import game.grounds.YewBerryTree;
import game.maps.IdentifiedMap;
import game.maps.MapIdentity;
import game.players.Player;
import game.positions.Tundra;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Earth extends World {
    public Earth(Display display) {
        super(display);
    }

    public void constructWorld() throws Exception {
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);
        groundCreator.registerGround('T', WildAppleTree::new);
        groundCreator.registerGround('A', HazelnutTree::new);
        groundCreator.registerGround('Y', YewBerryTree::new);
        groundCreator.registerGround('_', () -> new Tundra("Tundra"));

        List<String> map = Arrays.asList(
                "........................................",
                "........................................",
                "......TA................................",
                "......TA................................",
                "......Y.......T......A........A.........",
                "................T.......................",
                "..................Y...........Y.........",
                "........................................",
                "........................................",
                "........................................"
        );

        GameMap gameMap = new IdentifiedMap("Forest", groundCreator, map, MapIdentity.FOREST);
        this.addGameMap(gameMap);

        Tundra forestTundra = new Tundra("Tundra");
        forestTundra.setIdentity(MapIdentity.FOREST);
        gameMap.at(35, 1).setGround(forestTundra);

        GameMap plains = new IdentifiedMap("Plains", groundCreator, map, MapIdentity.PLAINS);
        this.addGameMap(plains);

        Tundra plainsTundra = new Tundra("Tundra");
        plainsTundra.setIdentity(MapIdentity.PLAINS);
        plains.at(25, 6).setGround(plainsTundra);

        Player player = new Player("Explorer", 'ඞ', 100);
        this.addPlayer(player, gameMap.at(1, 1));

        Actor deer = new Deer("Deer",'d',50);
        gameMap.at(6, 8).addActor(deer);
        Actor bear = new Bear("Bear",'B',200);
        gameMap.at(5, 8).addActor(bear);
        Actor wolf = new Wolf("Wolf",'e',100);
        gameMap.at(6, 9).addActor(wolf);
        Actor bear2 = new Bear("Kuma",'B',200);
        gameMap.at(10, 2).addActor(bear2);
        Actor deer2 = new Deer("Deery",'d',50);
        gameMap.at(1, 3).addActor(deer2);


        player.addItemToInventory(new TeleportCube("Teleport Cube",plains.at(0, 0)));

        List<Location> locations1 = new ArrayList<>();
        locations1.add(plains.at(0, 0));
        locations1.add(gameMap.at(0, 0));

        Item teleDoor1 = new TeleDoor("Tele-Door",locations1);
        gameMap.at(0, 1).addItem(teleDoor1);

        Item teleDoor2 = new TeleDoor("Tele-Door",locations1);
        plains.at(1, 0).addItem(teleDoor2);

        Item teleCircle1 = new TeleportationCircle("Teleportation Circle",locations1);
        gameMap.at(0, 1).addItem(teleCircle1);

        Item teleCircle2 = new TeleportationCircle("Teleportation Circle",locations1);
        plains.at(1, 0).addItem(teleCircle2);
    }
}
