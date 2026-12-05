package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] collectibles;
	private int numCollectables;

	public NaiveInventory() {
		this.collectibles = new Collectible[INITIAL_CAPACITY];
		this.numCollectables = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (this.numCollectables >= this.collectibles.length) {
			Collectible[] newArr = new Collectible[this.collectibles.length * 2];
			for (int i = 0; i < this.collectibles.length; i++) newArr[i] = this.collectibles[i];
			this.collectibles = newArr;
		}
		this.collectibles[numCollectables++] = collectible;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0;
		for (int i = 0; i < this.numCollectables; i++) {
			totalWeight += this.collectibles[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return numCollectables;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collectibles;
	}
}
