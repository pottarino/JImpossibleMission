package model.scenario;

import model.entities.Direction;

/**
 * Liftable platform contract.
 * Every liftable platform has a direction where it is lifting.
 */
public abstract class AbstractLift extends AbstractPlatform {
	
	/**
	 * the vector where the lift is lifting
	 */
	protected Direction direction = Direction.SOUTH;

	/**
	 * Constructor method. returns a AbstractLift instance
	 * @param x
	 * @param y
	 * @param width
	 * @param height
	 */
	public AbstractLift(int x, int y, int width, int height) {
		super(x, y, width, height);
	}
	
	/**
	 * direction getter
	 * @return
	 */
	public Direction getDirection() {
		return direction;
	}
	
	/**
	 * a AbstractLift must be called to lift towards a vector
	 * @param d the direction where it has to lift
	 */
	public abstract void lift(Direction d);
	
	/**
	 * this must reset the lift to his original position
	 */
	public abstract void resettingLift();
	
	/**
	 * sets if the lift has to go back to default level
	 */
	public abstract void backToDefault();
	
	/**
	 * A AbstractLift must lift while in a certain status
	 */
	public abstract void lift();
	

	/**
	 * returns if the lift is lifting
	 * @return if he is
	 */
	public abstract boolean isLifting();
	
	/**
	 * returns if the lift was lifting last frame
	 * @return if he was
	 */
	public abstract boolean wasLifting();
	
	/**
	 * this must check if the lift is valid
	 */
	public abstract boolean isStillValid();
	
}
