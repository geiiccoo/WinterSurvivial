package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Bear;
import game.actors.Deer;
import game.actors.Player;
import game.actors.Wolf;
import game.items.Bedroll;
import game.items.Bottle;
import game.trees.AppleTree;
import game.trees.HazelnutTree;
import game.trees.YewBerryTree;

import java.util.Arrays;
import java.util.List;

/**
 * Class representing the Earth world/level in the game.
 * @author Adrian Kristanto
 * Modified by:
 * @author Reico Kok Tong Shin
 */
public class Earth extends World {
    /**
     * Constructor for creating the Earth world.
     *
     * @param display   The display object for rendering the world
     */
    public Earth(Display display) {
        super(display);
    }

    /**
     * Constructs the game world by creating the map and placing the player.
     *
     * @throws Exception    if there's an error during world construction
     */
    public void constructWorld() throws Exception {
        DefaultGroundCreator groundCreator = new DefaultGroundCreator();
        groundCreator.registerGround('.', Snow::new);
        groundCreator.registerGround('T', AppleTree::new);
        groundCreator.registerGround('A', HazelnutTree::new);
        groundCreator.registerGround('Y', YewBerryTree::new);

        List<String> map = Arrays.asList(
                "........................................",
                "......T.................................",
                "...Y....................................",
                "........................................",
                "........................................",
                ".....A..................................",
                "........................................",
                "........................................",
                "........................................",
                "........................................"
        );

        GameMap gameMap = new GameMap("Forest", groundCreator, map);
        this.addGameMap(gameMap);
        gameMap.at(1,3).addActor(new Deer());
        gameMap.at(12,0).addActor(new Wolf());
        gameMap.at(10,3).addActor(new Bear());

        Player player = new Player("Explorer", 'ඞ', 100);
        player.addItemToInventory(new Bedroll());
        player.addItemToInventory(new Bottle());
        this.addPlayer(player, gameMap.at(1, 1));
    }
}
