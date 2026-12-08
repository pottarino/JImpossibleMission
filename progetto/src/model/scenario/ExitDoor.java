package model.scenario;

/**
 * concrete exit door
 */
public class ExitDoor extends AbstractExitDoor{
	
	/**
	 * size
	 */
	public static final int SIZE = 128;
	
	/**
	 * constructor method
	 * @param x the x position
	 * @param y the y position
	 * @param width the width
	 * @param height the height
	 */
	public ExitDoor(int x, int y, int width, int height) {
		super(x, y - height, width, height);
	}

	/**
	 * interacts with the door
	 */
	@Override
	public void interact() {
		interacted = true;
	}

}
