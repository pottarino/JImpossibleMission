package model.entities;

/**
 * Ray contract.
 * Every ray should know if it is still valid or not
 * For consistency, valid() should return the opposite of invalid()
 * @author Francesco Signori
 */
public abstract class AbstractRay extends Enemy{

	/**
	 * the constructor
	 * @param x the x position
	 * @param y the y position
	 * @param width the width
	 * @param height the height
	 */
	public AbstractRay(int x, int y, int width, int height) {
		super(x, y, width, height);
	}

	/**
	 * @return true if the Ray is valid, else false
	 */
	public abstract boolean valid();
	/**
	 * @return true if the ray is not valid, else false
	 */
	public abstract boolean invalid();

}
