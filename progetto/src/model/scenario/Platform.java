package model.scenario;

import model.collisions.BoundingBox;

/**
 * A concrete instance of a AbstractPlatform
 */
public class Platform extends AbstractPlatform{

	/**
	 * the side of a single platform block
	 */
	public static final int SINGLE_PLATFORM_SIDE = 48;
	
	/**
	 * Constructor method. it returns an instance of a platform
	 * @param x
	 * @param y
	 * @param width
	 * @param height
	 */
	public Platform(int x, int y, int width, int height) {
		super(x, y, width, height);
	}

	/**
	 * returns the static bounds of the platform 
	 */
	@Override
	public BoundingBox getBounds() {return bounds;}

}
