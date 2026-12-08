package model.scenario;

import model.Model;
import model.Model.InstanceNotCreatedException;
import model.collisions.BoundingBox;

/**
 * A concrete version of a computer
 */
public class Computer extends AbstractComputer{
	
	/**
	 * preset computer width and height
	 */
	public static final int COMPUTER_WIDTH = 32, COMPUTER_HEIGHT = 32;
	
	/**
	 * constructor method
	 * @param x the x where the computer is placed
	 * @param y the y where the computer is placed
	 */
	public Computer(int x, int y) {
		super(x - COMPUTER_WIDTH, y - COMPUTER_HEIGHT, COMPUTER_WIDTH, COMPUTER_HEIGHT);
	}
	
	/**
	 * position setter for the computer
	 */
	public void setPosition(int x, int y) {
		this.x = x;
		this.y = y;
	}

	/**
	 * empty method
	 */
	@Override
	public void interact() {
		// nothing here, just imagine it boots
	}

	/**
	 * empty method
	 */
	@Override
	public void exit() {
		// nothing here, just imagine it logs off
	}
	
	/**
	 * command that stops the enemies
	 */
	@Override
	public void stopEnemies() {
		try {
			Model.getInstance().stopEnemies();
		} catch (InstanceNotCreatedException e) {
			e.printStackTrace();
		}
	}

	/**
	 * command that makes the lift go to their original position
	 */
	@Override
	public void resetLifts() {
		try {
			Model.getInstance().makeLiftsGoBack();
		} catch (InstanceNotCreatedException e) {
			e.printStackTrace();
		}
	}

	/**
	 * as an interactable item, this returns the bounding box
	 * @return the bounding box of the computer
	 */
	@Override
	public BoundingBox getBounds() {
		return new BoundingBox(x, y, width, height);
	}
	
	


}
