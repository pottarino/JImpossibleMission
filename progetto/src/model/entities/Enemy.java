package model.entities;
import model.collisions.BoundingBox;
import model.collisions.Collidable;

/**
 * Enemy contract.
 * Every enemy, as it is a Collidable entity, has a width and an height
 */
public abstract class Enemy extends Living implements Collidable{

	/**
	 * width and height fields
	 */
	protected int width, height;

	
	/**
	 * Constructor method
	 * @param x the x position
	 * @param y the y position
	 * @param width the width
	 * @param height the height
	 */
	public Enemy(int x, int y, int width, int height) {
		super(x, y);
		this.width = width;
		this.height = height;
	}

	/**
	 * Since all enemies are collidable, the method getBounds has to be implemented
	 * Almost every enemy has the same BoundingBox type
	 * @see Collidable, BoundingBox
	 */
	@Override
	public BoundingBox getBounds() {
		return new BoundingBox(x, y, width, height);
	}


}
