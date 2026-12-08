package view.buttons;

import java.nio.file.Path;
import javax.swing.JButton;

import view.supplementaries.Style;
import view.supplementaries.Utility;
import controller.listeners.MenuButtonListener;

/**
 * button made for going back to menu
 */
public class GoToMenuButton extends JButton{

	/**
	 * 1st version
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * the constructor method
	 */
	public GoToMenuButton() {
		super();
		this.addActionListener(new MenuButtonListener());
		Style.iconButton(this, Utility.loadImage(Path.of("resources", "images", "miscellaneous", "home.png")), 64, "BACK TO MENU");
	}

}
