package game.trees;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.items.fruits.Hazelnut;

public class HazelnutTree extends Ground {
    private int turnCounter = 0;

    public HazelnutTree() {
        super('A', "Hazelnut Tree");
    }

    @Override
    public void tick(Location location) {
        turnCounter++;
        if (turnCounter % 10 == 0) {
            dropHazelnut(location);
        }
    }

    private void dropHazelnut(Location treeLocation) {
        for (Exit exit : treeLocation.getExits()) {
            Location neighbour = exit.getDestination();
            if (neighbour.getItems().isEmpty()) {
                neighbour.addItem(new Hazelnut());
                break;
            }
        }
    }
}
