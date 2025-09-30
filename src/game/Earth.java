package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import edu.monash.fit2099.engine.weapons.Weapon;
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
import game.players.Player;
import game.weapons.Axe;
import game.weapons.Bow;
import game.weapons.Torch;
import game.weapons.WeaponItem;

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

        GameMap gameMap = new GameMap("Forest", groundCreator, map);
        this.addGameMap(gameMap);

        GameMap plains = new GameMap("Plains", groundCreator, map);
        this.addGameMap(plains);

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

        gameMap.at(2, 1).addItem(new Axe());
        gameMap.at(0, 2).addItem(new Bow());
        gameMap.at(1, 2).addItem(new Torch());
    }
}
