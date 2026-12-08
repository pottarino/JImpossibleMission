package model.entities;

import java.util.Optional;

/**
 * AbstractRobot contract.
 * Every AbstractRobot has a patrol movement design
 * Every AbstractRobot should have a move and a rest method
 * They also need a getRay method that can return an attacking Ray when the Robot can attack
 * @see Ray
 */
public abstract class AbstractRobot extends Enemy {

	/**
	 * Patrol movement limits
	 */
	protected int leftX, rightX;
	
	/**
	 * If leftX and rightX are the same, the robot can't move
	 */
	protected boolean canMove;
	
	/**
	 * Every robot should have an attacking time and a rest time
	 */
	protected int attackingTime, restingTime;
	/**
	 * Constructor method. Returns a AbstractRobot instance
	 * @param x
	 * @param y
	 * @param width
	 * @param height
	 * @param leftX
	 * @param rightX
	 * @param attackingTime
	 * @param restingTime
	 * @param facing
	 */
	public AbstractRobot(int x, int y, int width, int height,
			int leftX, int rightX, int attackingTime, int restingTime, Direction facing) {
		super(x, y, width, height);
		this.leftX = leftX;
		this.rightX = rightX;
		canMove = leftX != rightX;
		this.attackingTime = attackingTime;
		this.restingTime = restingTime;
		this.facing = facing;
	}
	
	/**
	 * This method should make the AbstractRobot move
	 */
	public abstract void move();
	
	/**
	 * This method should make the AbstractRobot rest
	 */
	public abstract void rest();
	
	/**
	 * Under some conditions, the AbstractRobot could return an instance of Ray
	 * @return an optional containing a Ray
	 */
	public abstract Optional<AbstractRay> getRay();
	
	/**
	 * Every AbstractRobot should have an updateRobot method, to update its internal logic
	 */
	public abstract void updateRobot();

	/**
	 * @return leftX
	 */
	public int getLeftX() {
		return leftX;
	}
	
	/**
	 * @return rightX
	 */
	public int getRightX() {
		return rightX;
	}
	
	/**
	 * @return the attacking time of the AbstractRobot
	 */
	public int getAttackingTime() {
		return attackingTime;
	}
	
	/**
	 * @return the restingTime of the AbstractRobot
	 */
	public int getRestingTime() {
		return restingTime;
	}
	
	/**
	 * getter for the canMove variable
	 */
	public boolean canMove() {
		return canMove;
	}

}
