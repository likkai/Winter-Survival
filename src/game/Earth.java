package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.animals.Bear;
import game.animals.Deer;
import game.animals.Wolf;
import game.grounds.HazelnutTree;
import game.grounds.Snow;
import game.grounds.WildAppleTree;
import game.grounds.YewBerryTree;
import game.players.Player;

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


    }
}
