package model.collisions;

/**
 * The BoundingBox class is a utility-class 
 * It is needed to calculate if two BoundingBox are intersecting
 * @author Francesco Signori
 */
public class BoundingBox {

	/**
	 * The form of the BoundingBox
	 */
	private Type type;
	/**
	 * The position of the BoundingBox and its lengths
	 */
	private int x, y, height, width;


	/**
	 * Constructor method
	 * @param x the x position
	 * @param y the y position
	 * @param width the width
	 * @param height the height
	 * @param type the form type
	 */
	public BoundingBox(int x, int y,  int width, int height, Type type) {
		this.x = x;
		this.y = y;
		this.height = height;
		this.width = width;
		this.type = type;
	}

	/**
	 * Constructor method that does not specify the form.
	 * Form is set as RECTANGLE by default
	 * @param x the x position
	 * @param y the y position
	 * @param width the width
	 * @param height the height
	 */
	public BoundingBox(int x, int y,  int width, int height) {
		this(x, y, width, height, Type.RECTANGLE);
	}

	/**
	 * The method that returns if two BoundingBox are intersecting or not
	 * @param r The other BoundingBox
	 * @return true if they are intersecting, else false
	 */
	public boolean intersects(BoundingBox r) {
	    if (this.type == Type.ROUND && r.type == Type.RECTANGLE) {
	        return circleIntersectsRect(this, r);
	    } else if (this.type == Type.RECTANGLE && r.type == Type.ROUND) {
	        return circleIntersectsRect(r, this);
	    } else {
	        // rectangle vs rectangle
	        return (this.x < r.x + r.width && r.x < this.x + this.width) &&
	               (this.y < r.y + r.height && r.y < this.y + this.height);
	    }
	}

	/**
	 * The method that returns if a BoundingBox is over another one
	 * @param r the other BoundingBox
	 * @param negTolerance negative tolerance
	 * @param tolerance the positive tolerance
	 * @return true if it is over, else false
	 */
	public boolean onTop(BoundingBox r, int negTolerance, int tolerance) {
	    int verticalGap;
	    boolean horizontallyOverlapping;
	    if(negTolerance > 0) {
	    	System.err.println("Negative Tolerance must be 0 or lower");
	    	return false;
	    }

	    if (this.type == Type.RECTANGLE && r.type == Type.RECTANGLE) {
	        horizontallyOverlapping = (this.x + this.width >= r.x) && (this.x <= r.x + r.width);
	        verticalGap = r.y - (this.y + this.height);

	    } else if (this.type == Type.ROUND && r.type == Type.RECTANGLE) {
	        int centerX = this.x + this.width / 2;
	        horizontallyOverlapping = (centerX >= r.x) && (centerX <= r.x + r.width);
	        verticalGap = r.y - (this.y + this.height);

	    } else if (this.type == Type.RECTANGLE && r.type == Type.ROUND) {
	        horizontallyOverlapping = (this.x + this.width >= r.x) && (this.x <= r.x + r.width);
	        int centerY = r.y + r.height / 2;
	        verticalGap = centerY - (this.y + this.height);

	    } else {
	        return false;
	    }

	    boolean closeEnoughVertically = verticalGap >= negTolerance && verticalGap <= tolerance;
	    return horizontallyOverlapping && closeEnoughVertically;
	}

	
	/**
	 * The method that returns if a BoundingBox is over another one, without any negative tolerance
	 * @param r the other boundingbox
	 * @param tolerance the positive tolerance
	 * @return true if it is over, else false
	 */
	public boolean onTop(BoundingBox r, int tolerance) {
		return onTop(r, 0, tolerance);
	}
	
	/**
	 * The method that returns if a BoundingBox is over another one, with a standard tolerance of -10, 10
	 * @param r the boundingbox
	 * @return true if it is over, else false
	 */
	public boolean onTop(BoundingBox r) {
		return onTop(r, -10, 10);
	}

	/**
	 * private helper that returns if a circle is intersecting a rectangle
	 * @param circle the circle BoundingBox
	 * @param rect the rectangle BoundingBox
	 * @return true if they are intersecting, else false
	 */
	private static boolean circleIntersectsRect(BoundingBox circle, BoundingBox rect) {
	    double circleCenterX = circle.x + circle.width / 2.0;
	    double circleCenterY = circle.y + circle.height / 2.0;
	    double radius = circle.width / 2.0;

	    double closestX = clamp(circleCenterX, rect.x, rect.x + rect.width);
	    double closestY = clamp(circleCenterY, rect.y, rect.y + rect.height);

	    double dx = circleCenterX - closestX;
	    double dy = circleCenterY - closestY;

	    return (dx * dx + dy * dy) <= (radius * radius);
	}
	
	/**
	 * checks if a boundingbox is completely over another one
	 * @param r the other boundingbox
	 * @param verticalTolerance the vertical tolerance
	 * @return true if it is over, else false
	 */
	public boolean completelyOnTop(BoundingBox r, int verticalTolerance) {
	    boolean horizontallyContained = this.x >= r.x && (this.x + this.width) <= (r.x + r.width);
	    boolean verticallyAbove = (this.y + this.height) <= (r.y + verticalTolerance);
	    return horizontallyContained && verticallyAbove;
	}

	/**
	 * checks if two bounding boxes are vertically aligned, with a tolerance
	 * @param a bounding box n.1
	 * @param b bounding box n.2
	 * @param tolerance the tolerance
	 * @return true if they are aligned
	 */
	public static boolean areVerticallyAligned(BoundingBox a, BoundingBox b, int tolerance) {
	    return a.getY() + a.getHeight() > b.getY() + tolerance &&
	           a.getY() < b.getY() + b.getHeight() - tolerance;
	}
	
	/**
	 * checks if two bounding boxes are vertically aligned, with a tolerance of 5
	 * @param a bounding box n.1
	 * @param b bounding box n.2
	 * @return true if they are aligned
	 */
	public static boolean areVerticallyAligned(BoundingBox a, BoundingBox b) {
		return areVerticallyAligned(a, b, 5);
	}
	
	/**
	 * checks if the bounding box is vertically aligned with another, with 5 of tolerance
	 * @param b the other bounding box
	 * @return true if they are aligned
	 */
	public boolean isVerticallyAlignedWith(BoundingBox b) {
		return areVerticallyAligned(this, b);
	}
	
	/**
	 * private helper method that clamps the value to a minimum and a maximum
	 * @param val the value to be clamped
	 * @param min the minimum
	 * @param max the maximum
	 * @return the clamped value
	 */
	private static double clamp(double val, double min, double max) {
	    return Math.max(min, Math.min(max, val));
	}
	
	/**
	 * to string method
	 */
	@Override
	public String toString() {
	    return "BoundingBox{" +
	           "type=" + type +
	           ", x=" + x +
	           ", y=" + y +
	           ", width=" + width +
	           ", height=" + height +
	           '}';
	}


	/**
	 * X getter
	 * @return x
	 */
	public int getX() {
		return x;
	}

	/**
	 * Y getter
	 * @return y
	 */
	public int getY() {
		return y;
	}
	
	/**
	 * height getter
	 * @return height
	 */
	public int getHeight() {
		return height;
	}
	
	/**
	 * width getter
	 * @return width
	 */
	public int getWidth() {
		return width;
	}


	/**
	 * Enumeration that decides which form the BoundingBox has
	 */
	public enum Type{ROUND, RECTANGLE;}
	
}
