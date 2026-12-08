package view.panels;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Image;

import javax.swing.JPanel;
import controller.Avatar;
import view.AnimatedAvatar;
import view.AnimatedAvatar.AvatarAnimation;
import view.supplementaries.Style;

/**
 * The avatar viewer. shows an avatar's idle animation
 */
public class AvatarViewer extends JPanel{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * which idx of animation is being showed
	 */
	private int showing;

	/**
	 * the avatar who is being displayed
	 */
	protected AnimatedAvatar avatar;

	/**
	 * the current Image displayed
	 */
	private Image current;

	/**
	 * if the avatar is the selected one
	 */
	private boolean selected;

	/**
	 * the current animation as an image array
	 */
	protected Image[] animation;

	/**
	 * constructor method
	 * @param avatar the avatar to display
	 */
	public AvatarViewer(Avatar avatar) {
		setOpaque(false);
		showing = 0;
		this.avatar = AnimatedAvatar.getAnimatedVersion(avatar);
		animation = this.avatar.getAnimation(AvatarAnimation.IDLE);
		current = animation[showing];
	}

	/**
	 * returns which avatar is being displayed
	 * @return the displayed avatar
	 */
	public AnimatedAvatar getAvatar() {
		return avatar;
	}

	/**
	 * updates the sprite
	 */
	public void updateSprite() {
		showing = showing == animation.length - 1 ? 0 : showing + 1;
		current = animation[showing];
	}


	/**
	 * paint component override
	 */
	@Override
	public void paintComponent(Graphics g) {
		if(selected) {
			Graphics2D g2 = (Graphics2D) g.create();
			g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
			g2.setColor(new Color(255, 215, 90, 60));
			g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 24, 24);
			g2.setColor(Style.ACCENT);
			g2.setStroke(new BasicStroke(Math.max(2, getWidth() / 30f)));
			g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 24, 24);
			g2.dispose();
		}
		g.drawImage(current, 0, 0, getWidth(), getHeight(), this);
	}

	/**
	 * sets if the avatar is the selected one, the selected avatar is highlighted
	 * @param selected if it is selected
	 */
	public void setSelected(boolean selected) {
		this.selected = selected;
		repaint();
	}

	/**
	 * sets the avatar to another
	 * @param av the new avatar
	 */
	public void setAvatar(Avatar av){
		AnimatedAvatar aav = AnimatedAvatar.getAnimatedVersion(av);
		animation = aav.getAnimation(AvatarAnimation.IDLE);
		showing = 0;
		this.avatar = aav;
		current = animation[showing];
	}
}


