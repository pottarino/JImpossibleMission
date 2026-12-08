package model.scenario;

import java.util.Arrays;
import java.util.Objects;

import model.collisions.BoundingBox;
import model.entities.Direction;
import model.entities.Player;

/**
 * A concrete class of a AbstractLift.
 * Here a lift has a list of Y levels where he can land
 */
public class Lift extends AbstractLift{

	/**
	 * lifting speed for the lifts
	 */
	public static final int LIFTING_SPEED = 4;
	
	/**
	 * general info
	 */
	public static final int SINGLE_LIFT_WIDTH = 48, SINGLE_LIFT_HEIGHT = 16;
	
	/**
	 * index of the levels y where he was at the start
	 */
	private int startLevelIndex;
	
	/**
	 * general conditions
	 */
	private boolean resetting, wasLiftingLastFrame;
	
	/**
	 * Every lift has an array of levels (the y value of the height of the levels)
	 */
	private int[] levelsY;
	
	/**
	 * the current level (the index of the current level) and the max level (index)
	 */
	private int actualLevelIndex, maxLevelIndex;
	
	/**
	 * the target level. if targetLevel != level, the lift is lifting
	 */
	private int targetLevelIndex;
	
	/**
	 * current status of the lift
	 */
	private boolean lifting;
	

	/**
	 * Constructor method. returns a Lift instance placed in x with length(levels) levels
	 * @param x the x position
	 * @param width the width
	 * @param height the height
	 * @param startLevelIndex the starting level index
	 * @param levelsY the list of the y of all the levels 
	 */
	public Lift(int x, int width, int height, int startLevelIndex, int...levelsY) {
		super(x, levelsY[startLevelIndex], width, height);
		this.startLevelIndex = startLevelIndex;
		actualLevelIndex = startLevelIndex;
		this.levelsY = levelsY;
		maxLevelIndex = levelsY.length - 1;
	}

	/**
	 * makes the lift reach the target level
	 */
	@Override
	public void lift() {
		wasLiftingLastFrame = lifting;
		if(resetting) return; // the reset is handled by resettingLift()
		if(direction == Direction.NORTH && !Player.getInstance().canMoveUp() ||  direction == Direction.SOUTH && !Player.getInstance().canMoveDown()) return;
		
		if(lifting) {
			setPosition(x, y += LIFTING_SPEED * direction.VECTOR);
			if ((direction == Direction.NORTH && y <= levelsY[targetLevelIndex]) || //check if the lifting has ended
				(direction == Direction.SOUTH && y >= levelsY[targetLevelIndex])){
			    y = levelsY[targetLevelIndex];
			    lifting = false;
			    actualLevelIndex = targetLevelIndex;
			}
		}
	}
	
	/**
	 * makes the lifts reset to their default y position
	 */
	public void resettingLift() {
		if(lifting && resetting) {
			setPosition(x, y += LIFTING_SPEED * direction.VECTOR);
			if ((direction == Direction.NORTH && y <= levelsY[targetLevelIndex]) || //check if the lifting has ended
				(direction == Direction.SOUTH && y >= levelsY[targetLevelIndex])){
			    y = levelsY[targetLevelIndex];
			    lifting = false;
			    resetting = false;
			    actualLevelIndex = targetLevelIndex;
			}
		}
	}

	/**
	 * sets the lifting vector if the targetLevel is valid
	 * @see Direction
	 */
	@Override
	public synchronized void lift(Direction d) {
		if(valid(d) && !lifting) {
			this.direction = d;
			lifting = true;
			setTargetLevel(actualLevelIndex + d.VECTOR);
		}
		// will be lifting until reached next Level height
	}
	
	/**
	 * returns the dynamic BoundingBox of the 
	 */
	@Override
	public BoundingBox getBounds() {
		bounds = new BoundingBox(x, y, width, height); 
		return bounds;
	}

	/**
	 * sets the targetLevel
	 * @param targetLevel
	 */
	private void setTargetLevel(int targetLevel) {
	    this.targetLevelIndex = Math.max(0, Math.min(targetLevel, levelsY.length - 1));
	}

	/**
	 * Checks if the vector is valid or not
	 * @param vector
	 * @return if the vector is valid or not
	 */
	private boolean valid(Direction d) {
	    if (d == Direction.NORTH) {
	        return actualLevelIndex > 0 && Player.getInstance().canMoveUp();
	    } else if (d == Direction.SOUTH) {
	        return actualLevelIndex < maxLevelIndex && Player.getInstance().canMoveDown();
	    }
	    return false;
	}

	
	/**
	 * returns if the lift is or was lifting last frame
	 */
	public boolean isLifting() {
		return lifting || wasLiftingLastFrame;
	}
	
	/**
	 * returns if the lift was lifting last frame
	 */
	public boolean wasLifting() {
		return wasLiftingLastFrame;
	}

	/**
	 * hashcode
	 */
	@Override
	public int hashCode() {
		final int prime = 31;
		final int prime2 = 7;
		int result = 1;
		result = prime * result + Arrays.hashCode(levelsY);
		result = prime2 * result + Objects.hash(actualLevelIndex, lifting, maxLevelIndex, targetLevelIndex);
		return result;
	}

	/**
	 * equals
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Lift other = (Lift) obj;
		return actualLevelIndex == other.actualLevelIndex && Arrays.equals(levelsY, other.levelsY)
				&& lifting == other.lifting && maxLevelIndex == other.maxLevelIndex
				&& targetLevelIndex == other.targetLevelIndex;
	}

	/**
	 * starts the lift's reset
	 */
	@Override
	public void backToDefault() {
	    int startY = levelsY[startLevelIndex];
	    if (y == startY) {
	        // already there: stop any lifting towards another level
	        lifting = false;
	        actualLevelIndex = startLevelIndex;
	        return;
	    }
	    resetting = true;
	    // the y grows downwards: if the start level is lower on the screen the lift has to go SOUTH
	    Direction target = (startY > y) ? Direction.SOUTH : Direction.NORTH;

	    setTargetLevel(startLevelIndex);

	    this.direction = target;
	    this.lifting = true;
	}

	/**
	 * checks if the lift is still valid with the player
	 */
	@Override
	public boolean isStillValid() {
	    if (!lifting) {
	        return false;
	    }
	    if (direction == Direction.NORTH) {
	        return Player.getInstance().canMoveUp();
	    } else if (direction == Direction.SOUTH) {
	        return Player.getInstance().canMoveDown();
	    }
	    return false;
	}





}
