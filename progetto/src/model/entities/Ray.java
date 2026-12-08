package model.entities;

import model.collisions.Collidable;

/**
 * A concrete class of Ray
 * @author Francesco Signori
 */
public class Ray extends AbstractRay implements Collidable{

	/**
	 * Ray pre-set values
	 */
	public static final int RAY_WIDTH = 100, RAY_HEIGHT = 5;
	
	/**
	 * the boolean valid value
	 */
	private boolean valid;

	/**
	 * Constructor method. returns a valid instance of a ray
	 * @param x the x position of the left side of the ray
	 * @param y the y position
	 * @param facing the direction where the ray is fired
	 */
	public Ray(int x, int y, Direction facing) {
		super(x, y, RAY_WIDTH, RAY_HEIGHT);
		this.facing = facing;
		valid = true;
	}

	/**
	 * changes the valid value
	 * @param valid (or not)
	 */
	public void setValid(boolean valid) {this.valid = valid;}

	/**
	 * @return if it is valid (or not)
	 */
	@Override
	public boolean valid() {return valid;}

	/**
	 * @return if it is not valid (or not)
	 */
	@Override
	public boolean invalid() {return !valid;}


}
