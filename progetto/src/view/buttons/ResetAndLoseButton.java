package view.buttons;

import view.supplementaries.Style;
import java.awt.event.ActionListener;
import java.nio.file.Path;

import javax.swing.JButton;

import controller.JImpossibleMission;
import view.supplementaries.Utility;

/**
 * button made to reset and add a lose to the user who has lost a game
 */
public class ResetAndLoseButton extends JButton{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * constructor
	 */
	public ResetAndLoseButton() {
		addActionListener((ActionListener) e -> JImpossibleMission.reset());
		Style.icon(this, Utility.loadImage(Path.of("resources","images","miscellaneous","reset.png")));
		this.setOpaque(false);
	}

}
