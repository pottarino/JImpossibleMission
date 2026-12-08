package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.collisions.BoundingBox;
import model.scenario.AbstractComputer;
import model.scenario.AbstractExitDoor;

/**
 * This is a level.
 * every level has a list of GameObject.
 * the borders must be selected based off the player's screen
 * @author Francesco Signori
 * @see GameObject
 */
public class Level{

	
	/**
	 * Borders for the level
	 */
	public static final int X_BORDER = 1400, Y_BORDER = 900;
	
	/**
	 * The list of GameObjects present in the level
	 */
	private List<GameObject> items;
	
	/**
	 * The number of the level
	 */
	private int n;
	
	/**
	 * BoundingBox of the borders
	 * @see BoundingBox
	 */
	public static final BoundingBox BORDERS = new BoundingBox(0, 0, X_BORDER, Y_BORDER);

	
	/**
	 * The exit door, important for passing the level
	 */
	private AbstractExitDoor exitDoor;
	
	/**
	 * The computers' array
	 */
	private AbstractComputer[] computers;
	
	/**
	 * Constructor method. Every level has a:
	 * list of GameObject (created by the GameObject array)
	 * exit door
	 * @param d the exit door of the level
	 * @param g variable number of GameObject(s)
	 * @param computers the computers'array
	 */
	public Level(int n, AbstractExitDoor d, AbstractComputer[] computers, GameObject...g) {
		this(n, d, computers, new ArrayList<>(Arrays.asList(g)));
		}

	/**
	 * Constructor method. Every level has a:
	 * list of GameObject
	 * exit door
	 * @param d the exit door of the level
	 * @param g a GameObject list
	 */
	public Level(int n, AbstractExitDoor d, AbstractComputer[] computers, List<GameObject> g) {
		this.setN(n);
		this.computers = computers;
		items = g;
		exitDoor = d;
	}
	
	/**
	 * Returns the GameObject list of the level
	 * @return items the GameObject list
	 */
	public List<GameObject> getItems() {return items;}
	
	/**
	 * Removes an item from the level
	 * @param g The GameObject to remove
	 */
	public void removeItem(GameObject item) {items.remove(item);}

	/**
	 * Adds an item to the level
	 * @param g the GameObject to add
	 */
	public void addItem(GameObject item) {items.add(item);}
	
	
	/**
	 * checks if the level has been completed
	 * @return if the level has been completed
	 */
	public boolean completed() {
		return getExitDoor().hasBeenInteracted();
	}
	
	/**
	 * exit door getter
	 * @return the level's door
	 */
	public AbstractExitDoor getExitDoor() {
		return exitDoor;
	}

	/**
	 * exit door setter
	 * @param exitDoor the exit door
	 */
	public void setExitDoor(AbstractExitDoor exitDoor) {
		this.exitDoor = exitDoor;
	}
	
	/**
	 * level number getter
	 * @return the number of the level
	 */
	public int getN() {
		return n;
	}

	/**
	 * level number setter
	 * @param n the new number
	 */
	public void setN(int n) {
		this.n = n;
	}

	/**
	 * computers getter
	 * @return the computers'array
	 */
	public AbstractComputer[] getComputers() {
		return computers;
	}

	/**
	 * computers setter
	 * @param computers the computers'array
	 */
	public void setComputers(AbstractComputer[] computers) {
		this.computers = computers;
	}

}
