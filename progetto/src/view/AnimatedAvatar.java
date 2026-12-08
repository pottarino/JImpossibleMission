package view;

import java.awt.Image;
import java.nio.file.Path;
import controller.Avatar;
import view.decorators.ComputerDecorator.ComputerTextures;
import view.supplementaries.Utility;

/**
 * Animates the avatars!
 */
public enum AnimatedAvatar {

	/** the animated X Æ A-12 */
	AVATAR1(Avatar.AVATAR1),
	/** the animated Pratt */
	AVATAR2(Avatar.AVATAR2),
	/** the animated Tadprince */
	AVATAR3(Avatar.AVATAR3),
	/** the animated Thron */
	AVATAR4(Avatar.AVATAR4);

	/**
	 * the avatar to animate
	 */
	public final Avatar avatar;
	/**
	 * root path for the textures of the avatars
	 */
	private static final Path ROOT_PATH = Path.of("resources", "images", "avatars");

	/**
	 * Constructor of the animated avatar
	 * @param avatar the avatar to animate
	 */
	private AnimatedAvatar(Avatar avatar) {
		this.avatar = avatar;
	}

	/**
	 * getter of the animation based off the Animation
	 * @param animation the animation
	 * @return the animation as a image array
	 */
	public Image[] getAnimation(AvatarAnimation animation) {
		return Utility.loadAnimation(ROOT_PATH.resolve(avatar.name).resolve(animation.toString()));
	}

	/**
	 * getter of the computer texture
	 * @return the computer texture of the avatar
	 */
	public Image getComputerTexture() {
		return ComputerTextures.of(avatar).getBackground();
	}

	/**
	 * returns the animated version of an avatar
	 * @param avatar the avatar
	 * @return the animated avatar
	 */
	public static AnimatedAvatar getAnimatedVersion(Avatar avatar) {
		return valueOf(avatar.name());
	}

	/**
	 * Avatars' animation enumeration
	 * FAJ = falling after jump
	 * TG = touching ground
	 * L,R = left, right
	 */
	public enum AvatarAnimation{
		IDLE, DIE, MOVE_RIGHT, JUMP_RIGHT, FAJR, TGR, DIE_RIGHT, MOVE_LEFT, JUMP_LEFT, FAJL, TGL, DIE_LEFT;

		/**
		 * returns the filename of the animation
		 * @return the name of the folder of the animation
		 */
		@Override
		public String toString() {
			return super.toString().toLowerCase();
		}

	}

}
