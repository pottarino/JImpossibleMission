package model.collisions;

/**
 * A Functional Interface
 * Collidable items have to return a BoundingBox which represents their bounds
 */
@FunctionalInterface
public interface Collidable {

	/**
	 * the SAM method
	 * @return the bounds for the Collidable item
	 */
	BoundingBox getBounds();

}
