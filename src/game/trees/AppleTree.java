package game.trees;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.items.fruits.Apple;

public class AppleTree extends Ground {
    private int turnCounter = 0;

    public AppleTree() {
        super('T', "Apple Tree");
    }

    @Override
    public void tick(Location location) {
        turnCounter++;
        if (turnCounter % 3 == 0) {
            dropApple(location);
        }
    }

    private void dropApple(Location treeLocation) {
        for (Exit exit : treeLocation.getExits()) {
            Location neighbour = exit.getDestination();
            if (neighbour.getItems().isEmpty()) {
                neighbour.addItem(new Apple());
                break;
            }
        }
    }
}
