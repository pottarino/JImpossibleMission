package controller.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controller.Levels;
import controller.Selector;
import model.Level;

/**
 * the listener for the level selector
 */
public class LevelSelectorButtonListener implements ActionListener {

	/**
	 * selects the level and navigates to the gameplay
	 * @see Selector
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		int n = Integer.parseInt(e.getActionCommand());
		Level lvl = Levels.values()[n - 1].getLevel();
		Selector.getInstance().select(lvl);
	}

}
