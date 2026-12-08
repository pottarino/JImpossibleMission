package controller.listeners;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import view.leaderboard.LeaderboardPanel;

/**
 * Listener that switches the panels of the leaderboard
 */
public class PageSwitcherListener implements ActionListener {

	/**
	 * the leaderboard panel
	 */
	private LeaderboardPanel panel;

	/**
	 * constructor method
	 * @param panel the leaderboard panel whose pages are switched
	 */
	public PageSwitcherListener(LeaderboardPanel panel) {
		this.panel = panel;
	}

	/**
	 * action performed override
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		if("NEXT PAGE".equals(e.getActionCommand())) panel.nextPage();
		else panel.previousPage();
	}

}
