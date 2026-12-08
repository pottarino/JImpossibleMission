package view.leaderboard;

import view.supplementaries.Style;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.nio.file.Path;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import view.buttons.GoBackButton;
import view.buttons.GoToMenuButton;
import controller.listeners.PageSwitcherListener;
import view.supplementaries.Utility;

/**
 * a single Leaderboard Page
 */
public class LeaderboardPage extends JPanel {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * constructor method
	 * @param leaderboardPanel the leaderboard main panel
	 * @param panels the panels to add to the page
	 */
	public LeaderboardPage(LeaderboardPanel leaderboardPanel, UserPanel... panels) {
		JPanel mainPage = new JPanel();
		mainPage.setLayout(new BoxLayout(mainPage, BoxLayout.Y_AXIS));
		mainPage.setOpaque(false);

		Dimension slotSize = new Dimension(500, 128);

		for (int i = 0; i < LeaderboardPanel.USERS_PER_PAGE; i++) {
			if (i < panels.length && panels[i] != null) {
				mainPage.add(panels[i]);
			} else {
				JPanel empty = new EmptyPage();
				Style.size(empty, slotSize.width, slotSize.height);
				mainPage.add(empty);
			}
		}

		this.setLayout(new BorderLayout());
		this.setOpaque(false);
		this.add(mainPage, BorderLayout.CENTER);

		JPanel bottomPanel = new JPanel();
		bottomPanel.setLayout(new GridLayout(1, 4));
		bottomPanel.setOpaque(false);
		PageSwitcherListener al = new PageSwitcherListener(leaderboardPanel);
		bottomPanel.add(new GoToMenuButton());
		bottomPanel.add(pageButton("PREV PAGE", "previous.png", "PREVIOUS PAGE", al));
		bottomPanel.add(pageButton("NEXT PAGE", "next.png", "NEXT PAGE", al));
		bottomPanel.add(new GoBackButton());
		this.add(bottomPanel, BorderLayout.SOUTH);
	}

	/**
	 * private helper that creates a button for switching page
	 * @param command the action command of the button
	 * @param icon the name of the icon image
	 * @param tooltip the text shown when the mouse is over the button
	 * @param listener the page switcher listener
	 * @return the button
	 */
	private JButton pageButton(String command, String icon, String tooltip, PageSwitcherListener listener) {
		JButton button = new JButton();
		button.setActionCommand(command);
		button.addActionListener(listener);
		Style.iconButton(button, Utility.loadImage(Path.of("resources", "images", "miscellaneous", icon)), 64, tooltip);
		return button;
	}

	/**
	 * the empty page to show if no users are present
	 */
	public class EmptyPage extends JPanel {
		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;

		/**
		 * constructor method
		 */
		public EmptyPage() {
			setOpaque(false);
		}
	}
}
