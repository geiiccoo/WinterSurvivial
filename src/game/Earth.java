package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.DefaultGroundCreator;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.items.Bedroll;
import game.items.Bottle;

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

        Player player = new Player("Explorer", 'ඞ', 100);
        player.addItemToInventory(new Bedroll());
        player.addItemToInventory(new Bottle());
        this.addPlayer(player, gameMap.at(1, 1));
    }
}
