package view.buttons;

import view.supplementaries.Style;
import java.awt.event.ActionListener;
import java.nio.file.Path;

import javax.swing.JButton;

import controller.JImpossibleMission;
import view.supplementaries.Utility;

/**
 * Resets the game and wins!
 */
public class ResetAndWinButton extends JButton{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * constructor
	 */
	public ResetAndWinButton() {
		addActionListener((ActionListener) e -> JImpossibleMission.resetIfWon());
		Style.icon(this, Utility.loadImage(Path.of("resources","images","miscellaneous","reset.png")));
		this.setOpaque(false);
	}

}
