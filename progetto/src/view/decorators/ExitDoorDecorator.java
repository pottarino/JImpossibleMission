package view.decorators;

import java.awt.Image;

import model.scenario.AbstractExitDoor;
import model.scenario.ExitDoor;
import view.supplementaries.Drawable;
import view.supplementaries.Utility;

/**
 * exit door decorator
 */
public class ExitDoorDecorator extends AbstractExitDoor implements Drawable{

	/**
	 * the door
	 */
	private ExitDoor ed;

	/**
	 * the texture
	 */
	private Image sprite;


	/**
	 * constructor method
	 * @param ed the door to decorate
	 * @param texture the texture
	 */
	public ExitDoorDecorator(ExitDoor ed, Image texture) {
		super(ed.getX(), ed.getY(), ed.getWidth(), ed.getHeight());
		this.sprite = Utility.resizeImage(texture, 3.6);
		this.ed = ed;
	}

	/**
	 * @see ExitDoor
	 */
	@Override
	public void interact() {
		ed.interact();
		this.interacted = ed.hasBeenInteracted();
	}

	/**
	 * sprite getter
	 */
	@Override
	public Image getImage() {
		return sprite;
	}



}
