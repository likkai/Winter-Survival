package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import game.animals.Crocodile;
import game.beacons.BeaconA;
import game.dragons.Alatreon;
import game.dragons.Velkhana;
import game.effects.AnimalTrapEffect;
import game.effects.BombTrapEffect;
import game.effects.SpringTrapEffect;
import game.fruits.Apple;
import game.fruits.YewBerry;
import game.grounds.*;
import game.npc.FruitTrader;
import game.npc.MeatTrader;
import game.npc.WeaponTrader;
import game.teleportitems.TeleDoor;
import game.teleportitems.TeleportCube;
import game.teleportitems.TeleportationCircle;
import game.animals.Bear;
import game.animals.Deer;
import game.animals.Wolf;
import game.players.Player;
import game.traps.Trap;
import game.weapons.Axe;
import game.weapons.Bow;
import game.weapons.Torch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Earth extends World {
    public Earth(Display display) {
        super(display);
    }

    public void constructWorld() throws Exception {
        DefaultGroundCreator forestGroundCreator = new DefaultGroundCreator();
        forestGroundCreator.registerGround('&', BeaconA::new);
        forestGroundCreator.registerGround('.', Snow::new);
        forestGroundCreator.registerGround('T', WildAppleTree::new);
        forestGroundCreator.registerGround('A', HazelnutTree::new);
        forestGroundCreator.registerGround('Y', () -> new YewBerryTree('Y', "Yew Berry Tree"));
        forestGroundCreator.registerGround('_', () -> new Tundra("Tundra"));
        forestGroundCreator.registerGround('C', () -> new Caves("Caves"));
        forestGroundCreator.registerGround('w', () -> new Meadows("Meadows"));
        forestGroundCreator.registerGround('~', () -> new Swamps("Swamps"));
        forestGroundCreator.registerGround(',', () -> new WildAppleSprout(3,0,100,new WildAppleSapling(5,2,100,new WildAppleTree())));
        forestGroundCreator.registerGround('b', () -> new YewBerrySapling(3,0,50,new YewBerryTree('Y', "Yew Berry Tree")));

        DefaultGroundCreator plainsGroundCreator = new DefaultGroundCreator();
        plainsGroundCreator.registerGround('&', BeaconA::new);
        plainsGroundCreator.registerGround('.', Snow::new);
        plainsGroundCreator.registerGround('T', WildAppleTree::new);
        plainsGroundCreator.registerGround('A', HazelnutTree::new);
        plainsGroundCreator.registerGround('Y', () -> new YewBerryTree('Y', "Yew Berry Tree"));
        plainsGroundCreator.registerGround('_', () -> new Tundra("Tundra"));
        plainsGroundCreator.registerGround('C', () -> new Caves("Caves"));
        plainsGroundCreator.registerGround('w', () -> new Meadows("Meadows"));
        plainsGroundCreator.registerGround('~', () -> new Swamps("Swamps"));
        plainsGroundCreator.registerGround(',', () -> new WildAppleSprout(3,1,100,new WildAppleTree()));
        plainsGroundCreator.registerGround('b', () -> new YewBerrySapling(3,2,50,new YewBerryTree('Y', "Yew Berry Tree")));

        List<String> map = Arrays.asList(
                "........................................",
                "..,.....................................",
                "......TA................................",
                "..b...TA................................",
                "......Y.......T......A........A.........",
                "................T.......................",
                "..................Y...........Y.........",
                ".........&..............................",
                "...&....................................",
                "........................................"
        );

        // Setup Forest map
        GameMap gameMap = new GameMap("Forest", forestGroundCreator, map);
        this.addGameMap(gameMap);

        Spawners forestTundra = new Tundra("Forest Tundra");
        Spawners forestCaves = new Caves("Forest Caves");
        Spawners forestMeadows = new Meadows("Forest Meadows");
        Spawners forestSwamps = new Swamps("Forest Swamps");

        forestTundra.addPool(List.of(
                () -> new Bear("Tundra Bear (Forest) " + GlobalCounter.getNext(), 'B', 200)
        ));
        forestCaves.addPool(List.of(
                () -> new Bear("Cave Bear (Forest) " + GlobalCounter.getNext(), 'B', 200),
                () -> new Wolf("Cave Wolf (Forest) " + GlobalCounter.getNext(), 'e', 100),
                () -> new Deer("Cave Deer (Forest) " + GlobalCounter.getNext(), 'd', 50)
        ));
        forestMeadows.addPool(List.of(
                () -> new Deer("Meadows Deer (Forest) " + GlobalCounter.getNext(), 'd', 50),
                () -> new Crocodile("Meadows Crocodile (Forest) " + GlobalCounter.getNext(), '<', 300)
        ));
        forestSwamps.addPool(List.of(
                () -> new Deer("Swamp Deer (Forest) " + GlobalCounter.getNext(), 'd', 50),
                () -> new Crocodile("Swamp Crocodile (Forest) " + GlobalCounter.getNext(), '<', 300)
        ));

        gameMap.at(35, 1).setGround(forestTundra);
        gameMap.at(21, 9).setGround(forestCaves);
        gameMap.at(10, 5).setGround(forestMeadows);
        gameMap.at(5, 6).setGround(forestSwamps);

        // Setup Plains map
        GameMap plains = new GameMap("Plains", plainsGroundCreator, map);
        this.addGameMap(plains);

        Spawners plainsTundra = new Tundra("Plains Tundra");
        Spawners plainsCaves = new Caves("Plains Caves");
        Spawners plainsMeadows = new Meadows("Plains Meadows");
        Spawners plainsSwamps = new Swamps("Plains Swamps");

        plainsTundra.addPool(List.of(
                () -> new Wolf("Tundra Wolf (Plains) " + GlobalCounter.getNext(), 'e', 100),
                () -> new Crocodile("Tundra Crocodile (Plains) " + GlobalCounter.getNext(), '<', 300)
        ));
        plainsCaves.addPool(List.of(
                () -> new Bear("Cave Bear (Plains) " + GlobalCounter.getNext(), 'B', 200),
                () -> new Wolf("Cave Wolf (Plains) " + GlobalCounter.getNext(), 'e', 100)
        ));
        plainsMeadows.addPool(List.of(
                () -> new Bear("Meadows Bear (Plains) " + GlobalCounter.getNext(), 'B', 200),
                () -> new Deer("Meadows Deer (Plains) " + GlobalCounter.getNext(), 'd', 50)
        ));
        plainsSwamps.addPool(List.of(
                () -> new Crocodile("Swamp Crocodile (Plains) " + GlobalCounter.getNext(), '<', 300)
        ));

        plains.at(25, 6).setGround(plainsTundra);
        plains.at(8, 2).setGround(plainsCaves);
        plains.at(13, 5).setGround(plainsMeadows);
        plains.at(4, 7).setGround(plainsSwamps);

        Player player = new Player("Explorer", 'ඞ', 100);
        //1,1
        //8,7
        this.addPlayer(player, gameMap.at(1,1));
        player.addItemToInventory(new YewBerry());
        player.addItemToInventory(new Apple());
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
        gameMap.at(3,3).addActor(new Alatreon("Alatreon",'E',100));
        plains.at(3,3).addActor(new Velkhana("Velkhana",'V',150));
        List<Location> oneLocation = new ArrayList<>();
        oneLocation.add(plains.at(0, 0));
        player.addItemToInventory(new TeleportCube("Teleport Cube",oneLocation));

        Trap bombTrap = new Trap('z', "Bomb trap", BombTrapEffect::new) {};
        gameMap.at(5,4).setGround(bombTrap);
        Trap animalTrap = new Trap('s', "Animal trap", AnimalTrapEffect::new) {};
        gameMap.at(2,7).setGround(animalTrap);
        Trap springTrap = new Trap('S', "Spring trap", SpringTrapEffect::new) {};
        gameMap.at(6,8).setGround(springTrap);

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

        gameMap.at(7,0).addActor(new WeaponTrader());
        gameMap.at(8,0).addActor(new FruitTrader());
        gameMap.at(9,0).addActor(new MeatTrader());
    }
}
