package model.scenario;

import model.collisions.Interactable;

/**
 * Computer contract.
 */
public abstract class AbstractComputer extends Scenario implements Interactable{
	
	/**
	 * constructor method
	 * @param x the x where the computer is
	 * @param y the y where the computer is
	 * @param width the computer width
	 * @param height the computer height
	 */
	public AbstractComputer(int x, int y, int width, int height) {
		super(x, y, width,height);
	}

	/**
	 * this method must stop the enemies from updating for some seconds
	 */
	public abstract void stopEnemies();
	
	/**
	 * this method must reset the lifts to their original position
	 */
	public abstract void resetLifts();
	
	/**
	 * this method must close the computer
	 */
	public abstract void exit();

	
}
