package game.trees;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.items.fruits.YewBerry;

public class YewBerryTree extends Ground {
    private int turnCounter = 0;

    public YewBerryTree() {
        super('Y', "Yew Berry Tree");
    }

    @Override
    public void tick(Location location) {
        turnCounter++;
        if (turnCounter % 5 == 0) {
            dropYewBerry(location);
        }
    }

    private void dropYewBerry(Location treeLocation) {
        for (Exit exit : treeLocation.getExits()) {
            Location neighbour = exit.getDestination();
            if (neighbour.getItems().isEmpty()) {
                neighbour.addItem(new YewBerry());
                break;
            }
        }
    }
}
