package view.buttons;

import java.nio.file.Path;
import javax.swing.JButton;

import view.supplementaries.Style;
import view.supplementaries.Utility;
import controller.listeners.GoBackListener;

/**
 * button made for going back to the last option used
 */
public class GoBackButton extends JButton{

	/**
	 * 1st version
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * the constructor
	 */
	public GoBackButton() {
		super();
		this.addActionListener(new GoBackListener());
		Style.iconButton(this, Utility.loadImage(Path.of("resources", "images", "miscellaneous", "back.png")), 64, "GO BACK");
	}

}
