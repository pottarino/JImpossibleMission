package view.buttons;

import java.awt.GridLayout;

import javax.swing.JPanel;

/**
 * pre made panel that merges back and menu buttons
 * @see GoBackButton
 * @see GoToMenuButton
 */
public class BackAndMenuPanel extends JPanel{

	/**
	 * 1st version
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * constructor for the back and menu panel
	 */
	public BackAndMenuPanel(){
		super(new GridLayout(1,2));
		setOpaque(false);
		add(new GoToMenuButton());
		add(new GoBackButton());
	}

}
