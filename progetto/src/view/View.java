package view;

import java.util.ArrayList;
import model.GameObject;
import model.Model;
import model.Model.InstanceNotCreatedException;
import view.decorators.BouncingBallDecorator;
import view.decorators.PlayerAnimator;
import view.decorators.RobotDecorator;
import view.panels.MainPanel;


/**
 * The View is a static final class that manages the view of the game
 */
public final class View {

	static {
		System.setProperty("awt.useSystemAAFontSettings", "on");
	}

	/**
	 * enables console debug info for the view
	 */
	public static final boolean DEBUG = false;

	/**
	 * The main Frame
	 */
	private static final Frame f = new Frame();

	/**
	 * The main Panel
	 */
	private static final MainPanel mp = MainPanel.getInstance();

	/**
	 * private constructor
	 */
	private View() {}

	/**
	 * enables the frame's view
	 */
	public static void enableView() {
		f.add(mp);
		f.setVisible(true);
	}

	/**
	 * updates the draw of the panels
	 */
	public static void update() {
		mp.repaint();
		updateAnimations();
		mp.getGamingPanel().update(null, null);
	}

	/**
	 * updates the animation of every decorator in the game!
	 */
	public static void updateAnimations() {
		PlayerAnimator.getInstance().updateSprite();
		try {
			for(GameObject item : new ArrayList<>(Model.getInstance().getLevel().getItems())) {
				if(item instanceof RobotDecorator robot) robot.updateAnimation();
				else if(item instanceof BouncingBallDecorator ball) ball.updateAnimation();
			}
		} catch (InstanceNotCreatedException e) {
			e.printStackTrace();
		}
	}

}
