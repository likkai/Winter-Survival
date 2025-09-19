package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import game.items.TeleDoor;
import game.items.TeleportCube;
import game.items.TeleportationCircle;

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

        List<String> map = Arrays.asList(
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................",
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
