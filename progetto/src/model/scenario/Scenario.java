package model.scenario;

import model.GameObject;
import model.collisions.Collidable;

/**
 * Contract of a scenario item
 */
public abstract class Scenario extends GameObject implements Collidable{
	
	/**
	 * scenario item size
	 */
	protected int width, height;

	/**
	 * constructor method
	 * @param x the x position
	 * @param y the y position
	 * @param width the width
	 * @param height the height
	 */
	public Scenario(int x, int y, int width, int height) {
		super(x, y);
		this.width = width;
		this.height = height;
	}

}
