package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] inventoryCollectibles;
	private int collectibleNumber = 0;

	public NaiveInventory() {
		inventoryCollectibles = new Collectible[INITIAL_CAPACITY];
	}

	@Override
	public void collect(Collectible collectible) {
		if(inventoryCollectibles.length == collectibleNumber){
			Collectible[] newInventoryCollectibles = new Collectible[inventoryCollectibles.length * 2];
			for(int i = 0;i < collectibleNumber;i++) newInventoryCollectibles[i] = inventoryCollectibles[i];
			inventoryCollectibles = newInventoryCollectibles;	
		}
		inventoryCollectibles[collectibleNumber++] = collectible;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.f;
		for(int i = 0;i < collectibleNumber;i++){
			totalWeight += inventoryCollectibles[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return collectibleNumber;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return inventoryCollectibles;
	}
}
