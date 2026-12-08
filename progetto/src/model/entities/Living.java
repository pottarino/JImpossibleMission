package model.entities;

import model.GameObject;

/**
 * Living entity contract.
 * Every entity faces somewhere
 */
public abstract class Living extends GameObject {
	
	/**
	 * the vector where the entity is facing.
	 * @see Direction
	 */
	protected Direction facing;

	/**
	 * Constructor method
	 * @param x the x position
	 * @param y the y position
	 * @param facing the direction where it is facing
	 */
	public Living(int x, int y, Direction facing) {
		super(x, y);
		this.facing = facing;
	}
	
	/**
	 * Constructor method without facing parameter.
	 * facing is set to EAST by default
	 * @param x
	 * @param y
	 */
	public Living(int x, int y) {
		this(x, y, Direction.EAST);
	}
	
	/**
	 * facing Direction getter
	 * @return where the entity is facing
	 */
	public Direction getFacing() {
		return facing;
	}
	
	/** 
	 * Sets the new facing Direction
	 * @param facing the new facing Direction. Can't be NORTH or SOUTH 
	 */
	public void setFacing(Direction facing) {
		if(facing == Direction.EAST || facing == Direction.WEST)
		this.facing = facing;
	}


}
