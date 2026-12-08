package model.entities;

import java.util.Optional;

import model.Timer;

/**
 * Concrete AbstractRobot.
 * The Robot has preset speed, width, height
 * @author Francesco Signori
 */
public class Robot extends AbstractRobot{

	/**
	 * preset statistics
	 */
	public static final int ROBOT_SPEED = 1, ROBOT_WIDTH = 64, ROBOT_HEIGHT = 64;
	
	/**
	 * the offset where is the gun of the robot
	 */
	private static final int GUN_Y_OFFSET = 13, GUN_X_OFFSET = 2;
	
	/**
	 * variables that define the actual status of the Robot
	 */
	private boolean attacking, resting, rayFired;
	
	/**
	 * the last second (of the resting timer) when a still robot has turned around
	 */
	private int lastTurn;
	
	/**
	 * Internal timers for resting and attacking
	 * @see Timer
	 */
	private Timer restingTimer, attackingTimer;
	
	/**
	 * The instance of the ray (can be null if the robot is currently not attacking)
	 */
	private Ray ray;

	/**
	 * Constructor method. returns an instance of a Robot
	 * @param x
	 * @param y
	 * @param leftX
	 * @param rightX
	 * @param attackingTime
	 * @param restingTime
	 * @param facing
	 */
	public Robot(int x, int y, int leftX, int rightX, int attackingTime, int restingTime, Direction facing) {
		super(x, y, ROBOT_WIDTH, ROBOT_HEIGHT, leftX, rightX, attackingTime, restingTime, facing);
		restingTimer = new Timer();
		attackingTimer = new Timer();
		resting = true;
		attacking = false;
		rayFired = false;
	}


	/**
	 * makes the robot move based off his patrol movement pattern
	 */
	@Override
	public void move() {
		if(facing == Direction.EAST) {
			setPosition(x + ROBOT_SPEED, y);
			if(x + ROBOT_SPEED >= rightX) setFacing(Direction.WEST);
		}
		else {
			setPosition(x - ROBOT_SPEED, y);
			if(x - ROBOT_SPEED <= leftX) setFacing(Direction.EAST);
		}
	}


	/**
	 * returns the optional of the ray instance
	 */
	@Override
	public Optional<AbstractRay> getRay() {
		return Optional.ofNullable(ray);
	}

	/**
	 * if the robot is in attack mode and a ray hasn't been already fired, returns a ray
	 * @return the ray instance
	 */
	private Ray createRay() {
	    if (attacking && !rayFired) {
	        rayFired = true;
	        return new Ray(
	            getFacing() == Direction.EAST ?
	            		this.x + ROBOT_WIDTH + GUN_X_OFFSET:
	            		this.x - Ray.RAY_WIDTH,
	            this.y + ROBOT_HEIGHT / 2 - Ray.RAY_HEIGHT / 2 - GUN_Y_OFFSET,
	            getFacing()
	        );
	    } else {
	        return null;
	    }
	}

	/**
	 * Enables the attack mode for the robot
	 */
	public void enableAttackMode() {
		attacking = true;
		ray = createRay();
		setResting(false);
		attackingTimer.reset();
		lastTurn = 0;
	}
	
	/**
	 * enables the rest mode for the robot
	 */
	public void enableRestMode() {
		if(ray != null) ray.setValid(false);
		ray = null;
		attacking = false;
		rayFired = false;
		setResting(true);
		restingTimer.reset();
	}

	/**
	 * updates the robot mode based off the timers and the resting/attacking times
	 * @see Timer
	 */
	@Override
	public void updateRobot() {
		if(attackingTimer.getTime() >= attackingTime && attacking) {
			enableRestMode();
		} else if(restingTimer.getTime() >= restingTime && resting) {
			enableAttackMode();
		}
	}

	/**
	 * while resting, the robot moves.
	 * If the robot can't move, it turns around every two seconds
	 */
	@Override
	public void rest() {
		if(!isResting()) return;
		if(canMove) {
			move();
			return;
		}
		int time = restingTimer.getTime();
		if(time != lastTurn && time % 2 == 0) {
			lastTurn = time;
			setFacing(facing == Direction.EAST ? Direction.WEST : Direction.EAST);
		}
	}

	/**
	 * @return true if the Robot is resting, false otherwise
	 */
	public boolean isResting() {
		return resting;
	}
	
	/**
	 * sets the new resting mode
	 * @param resting the new resting value
	 */
	public void setResting(boolean resting) {
		this.resting = resting;
	}

}
