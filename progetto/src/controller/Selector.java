package controller;

import java.util.Observable;

import model.Level;

/**
 * The level selector.
 * Singleton pattern class.
 */
@SuppressWarnings("deprecation")
public class Selector extends Observable{

	/**
	 * the selector instance
	 */
	private static Selector instance;

	/**
	 * private helper
	 */
	private Selector() {
	}

	/**
	 * instance getter
	 * @return the selector's instance
	 */
	public static Selector getInstance() {

		if (instance == null)
			instance = new Selector();
		return instance;
	}

	/**
	 * selects the level
	 * @param level the Level that has been selected
	 */
	public void select(Level level) {
		setChanged();
		notifyObservers(level);
	}

}
