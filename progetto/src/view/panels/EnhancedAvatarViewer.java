package view.panels;

import java.awt.Image;
import java.util.Arrays;

import controller.Avatar;
import view.AnimatedAvatar.AvatarAnimation;

/**
 * The enhanced version of the avatar viewer, shows all the animations of the avatar
 */
public class EnhancedAvatarViewer extends AvatarViewer{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * the constructor method
	 * @param avatar the avatar to display
	 */
	public EnhancedAvatarViewer(Avatar avatar) {
		super(avatar);
		animation = allAnimations();
	}

	/**
	 * constructor method by powering up an avatar viewer
	 * @param av the avatar viewer whose avatar is displayed
	 */
	public EnhancedAvatarViewer(AvatarViewer av) {
		this(av.getAvatar().avatar);
	}

	/**
	 * changes the avatar that is being displayed
	 * @param avatar the new avatar
	 */
	@Override
	public void setAvatar(Avatar avatar) {
		super.setAvatar(avatar);
		animation = allAnimations();
	}

	/**
	 * private helper that puts all the animations of the avatar one after the other
	 * @return the frames of all the animations
	 */
	private Image[] allAnimations() {
		return Arrays.stream(AvatarAnimation.values())
				.flatMap(an -> Arrays.stream(avatar.getAnimation(an)))
				.toArray(Image[]::new);
	}

}
