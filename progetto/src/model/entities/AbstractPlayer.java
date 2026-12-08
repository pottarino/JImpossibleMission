package model.entities;

/**
 * player contract
 */
public abstract class AbstractPlayer extends Living {

	/**
	 * constructor method
	 * @param x the x position of the player
	 * @param y the y position of the player
	 */
	public AbstractPlayer(int x, int y) {
		super(x, y);
	}

	/**
	 * this makes move the player left
	 */
	public abstract void moveLeft();
	
	/**
	 * this makes move the player right
	 */
	public abstract void moveRight();
	
	/**
	 * this makes the player stop moving
	 */
	public abstract void stopMoving();
	
	/**
	 * this makes the player jump
	 */
	public abstract void jump();
	
	/**
	 * this makes the player die
	 */
	public abstract void reset();
	
	/**
	 * this makes the player fall
	 */
	public abstract void fall();
	
}
