package model.entities;


/**
 * The Direction. Every Direction has an integer value that represents the vector
 */
public enum Direction {
	
		WEST(-1), EAST(1), NORTH(-1), SOUTH(1);
	
		/**
		 * vector field, useful for math
		 */
		public final int VECTOR;
		
		/**
		 * private constructor
		 * @param direction the vector
		 */
		private Direction(int direction) {this.VECTOR = direction;}
		
}
