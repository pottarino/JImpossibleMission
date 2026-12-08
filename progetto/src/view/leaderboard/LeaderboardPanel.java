package view.leaderboard;

import java.awt.CardLayout;
import java.awt.Graphics;
import java.awt.Image;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.JPanel;
import controller.Leaderboard;
import controller.User;
import view.supplementaries.Utility;

/**
 * Leaderboard panel
 */
public class LeaderboardPanel extends JPanel {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * how many users are shown in a page
	 */
	public static final int USERS_PER_PAGE = 5;

	/**
	 * the background of the leaderboard
	 */
	private static final Image BACKGROUND = Utility.loadImage(Path.of("resources", "images", "leaderboard", "background.png"));

	/**
	 * total pages number of the leaderboard panel
	 */
	private int pages;
	/**
	 * the showing page of the panel
	 */
	private int showing;
	/**
	 * the card layout
	 */
	private CardLayout cd;

	/**
	 * constructor method for the leaderboard panel
	 */
	public LeaderboardPanel() {
		cd = new CardLayout();
		this.setLayout(cd);
		reload();
	}

	/**
	 * creates again all the pages with the updated rankings
	 */
	public void reload() {
		removeAll();
		pages = 0;
		showing = 0;

		List<UserPanel> panels = new ArrayList<>();
		for (Map.Entry<Integer, List<User>> entry : Leaderboard.getInstance().getRankings().entrySet()) {
			for (User u : entry.getValue()) {
				panels.add(new UserPanel(u, entry.getKey()));
			}
		}

		for (int i = 0; i < panels.size(); i += USERS_PER_PAGE) {
			List<UserPanel> page = panels.subList(i, Math.min(i + USERS_PER_PAGE, panels.size()));
			add(new LeaderboardPage(this, page.toArray(new UserPanel[0])), String.valueOf(pages++));
		}

		if (pages == 0) {
			add(new LeaderboardPage(this), "0");
			pages = 1;
		}

		cd.show(this, "0");
		revalidate();
		repaint();
	}

	/**
	 * paint component override
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Utility.drawCover(g, BACKGROUND, this);
	}

	/**
	 * goes to the next page
	 */
	public void nextPage() {
		showing = pages - 1 == showing ? 0 : showing + 1;
		cd.show(this, showing + "");
	}

	/**
	 * goes to the previous page
	 */
	public void previousPage() {
		showing = showing == 0 ? pages - 1: showing - 1;
		cd.show(this, showing + "");
	}

}
