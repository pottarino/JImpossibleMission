package model.scenario;


import model.collisions.BoundingBox;


/**
 * The contract of an AbstractPlatform.
 */
public abstract class AbstractPlatform extends Scenario{

	/**
	 * As a collidable, a AbstractPlatform has its bounds;
	 * Since the bounds may be dynamic, they will not be specified
	 */
	protected BoundingBox bounds;
	
	/**
	 * Constructor method
	 * @param x the x position
	 * @param y the y position
	 * @param width the width
	 * @param height the height
	 */
	public AbstractPlatform(int x, int y, int width, int height) {
		super(x, y, width, height);
		bounds = new BoundingBox(x, y, width, height);
	}

	/**
	 * @return the width
	 */
	public int getWidth() {
		return width;
	}

	/**
	 * sets the width
	 * @param width the new width
	 */
	public void setWidth(int width) {
		this.width = width;
	}

	/**
	 * @return the height
	 */
	public int getHeight() {
		return height;
	}

	/**
	 * sets the height
	 * @param height
	 */
	public void setHeight(int height) {
		this.height = height;
	}


}
