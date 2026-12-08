package view.decorators;

import java.awt.Image;
import java.nio.file.Path;

import controller.Avatar;
import controller.JImpossibleMission;
import controller.Navigator;
import controller.Options;
import controller.GameRunner;
import model.collisions.BoundingBox;
import model.scenario.AbstractComputer;
import model.scenario.Computer;
import view.supplementaries.Drawable;
import view.supplementaries.Utility;

/**
 * decorator pattern class for the computer!
 */
public class ComputerDecorator extends AbstractComputer implements Drawable{

	/**
	 * the instance to be decorated
	 */
	private AbstractComputer computer;

	/**
	 * the texture of the computer
	 */
	private Image texture;

	/**
	 * the texture of the computer background
	 */
	private Image background;

	/**
	 * constructor method, the textures depend on the avatar of the user
	 * @param c the computer to decorate
	 */
	public ComputerDecorator(AbstractComputer c) {
		super(c.getX(), c.getY(), Computer.COMPUTER_WIDTH, Computer.COMPUTER_HEIGHT);
		ComputerTextures textures = ComputerTextures.of(JImpossibleMission.getUser().get().getAvatar());
		texture = textures.picture;
		background = textures.background;
		computer = c;
	}

	/**
	 * boots up the computer
	 */
	@Override
	public void interact() {
		GameRunner.getInstance().pause();
		Navigator.getInstance().navigate(Options.COMPUTER);
	}

	/**
	 * @see Computer
	 */
	@Override
	public void stopEnemies() {
		computer.stopEnemies();
		exit();
	}

	/**
	 * @see Computer
	 */
	@Override
	public void resetLifts() {
		computer.resetLifts();
		exit();
	}

	/**
	 * closes the computer
	 */
	@Override
	public void exit() {
		Navigator.getInstance().navigate(Options.GAME);
		GameRunner.getInstance().resume();
	}

	/**
	 * @see Computer
	 */
	@Override
	public BoundingBox getBounds() {
		return computer.getBounds();
	}

	/**
	 * returns the texture of the computer
	 * @return the texture
	 */
	@Override
	public Image getImage() {
		return texture;
	}

	/**
	 * returns the background of the computer
	 * @return the computer background
	 */
	public Image getBackground() {
		return background;
	}

	/**
	 * the various textures of the computers, one per avatar
	 */
	public static enum ComputerTextures{
		/** the computer of X Æ A-12 */
		SPACE,
		/** the computer of Thron */
		SCARY,
		/** the computer of Tadprince */
		FROGLIKE,
		/** the computer of Pratt */
		MOUSE;

		/**
		 * the picture of the computer
		 */
		private Image picture;

		/**
		 * the background of the computer
		 */
		private Image background;

		/**
		 * constructor method, loads the textures named as the constant
		 */
		private ComputerTextures() {
			Path root = Path.of("resources", "images", "computers");
			picture = Utility.loadImage(root.resolve(name().toLowerCase() + ".png"));
			background = Utility.loadImage(root.resolve(name().toLowerCase() + "Bg.png"));
		}

		/**
		 * returns the textures of the computers of an avatar
		 * @param avatar the avatar
		 * @return the computer textures of the avatar
		 */
		public static ComputerTextures of(Avatar avatar) {
			return switch(avatar) {
			case AVATAR1 -> SPACE;
			case AVATAR2 -> MOUSE;
			case AVATAR3 -> FROGLIKE;
			case AVATAR4 -> SCARY;
			};
		}

		/**
		 * background getter
		 * @return the background image
		 */
		public Image getBackground() {
			return background;
		}
	}


}
