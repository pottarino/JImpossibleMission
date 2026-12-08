package model;

import java.util.Observable;

/**
 * "One class to rule them all"
 * This class rules how a GameObject is built.
 * @author Francesco Signori
 */
@SuppressWarnings("deprecation")
public abstract class GameObject extends Observable{
	
	/**
	 * Every GameObject must have a position
	 */
	protected int x, y; //position

	
	/**
	 * Constructor method
	 * @param x the starting x coordinate
	 * @param y the starting y coordinate
	 */
	public GameObject(int x, int y) {
		this.x = x;
		this.y = y;
	}

	/**
	 * Every GameObject has to move with this command
	 * It notifies observer that he has moved
	 * It also denies to a GameObject to move outside the level borders x
	 * @see Level
	 * @param x the new x position
	 * @param y the new y position
	 */
	public void setPosition(int x, int y) {
		this.y = y;
		this.x = Math.max(0, Math.min(x, Level.BORDERS.getWidth()));
		setChanged(); // the GameObject has moved
		notifyObservers(); // notify observers to repaint
	}

	/**
	 * Y position getter
	 * @return y position
	 */
	public int getY() {return y;} //getters

	/**
	 * X position getter
	 * @return x position
	 */
	public int getX() {return x;} //getters

}
