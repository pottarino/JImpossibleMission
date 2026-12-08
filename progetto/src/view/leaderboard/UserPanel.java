package view.leaderboard;

import view.supplementaries.Style;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.nio.file.Path;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.BorderFactory;
import controller.User;
import view.supplementaries.Utility;

/**
 * The user panel for a single user
 */
public class UserPanel extends JPanel {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * size of the panel
	 */
	private static final int SIZE = 128;
	/**
	 * the image sprite
	 */
	private Image img;

	/**
	 * constructor method
	 * @param u the user to display
	 * @param ranking the ranking of the user
	 */
	public UserPanel(User u, int ranking) {
		super();
		this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
		setOpaque(false);
		setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));

		Style.size(this, 500, 128);

		String medal = ranking <= 3 ? String.valueOf(ranking) : "default";
		Path path = Path.of("resources", "images", "leaderboard", medal + ".png");
		img = Utility.loadImageResized(path, SIZE, SIZE);

		add(new RankingPanel());
		add(new TextArea(u.getUsername(), 40, 250));
		add(new TextArea(String.valueOf(u.getTotalScore()), 30, 100));
	}

	/**
	 * paintComponent method
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(new Color(0, 0, 0, 150));
		g.fillRect(0, 0, getWidth(), getHeight());
	}

	/**
	 * the panel of the ranking
	 */
	public class RankingPanel extends JPanel {
		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;

		/**
		 * constructor method
		 */
		public RankingPanel() {
			Style.size(this, SIZE, SIZE);
			setOpaque(false);
		}

		/**
		 * paint component override
		 */
		@Override
		public void paintComponent(Graphics g) {
			super.paintComponent(g);
			if (img != null) {
				g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
			}
		}
	}

	/**
	 * The text area where to write
	 */
	public class TextArea extends JPanel {
		/**
		 * serialVersionUID
		 */
		private static final long serialVersionUID = 1L;

		/**
		 * constructor method
		 * @param text the text
		 * @param fontSize the size
		 * @param width the width of the area
		 */
		public TextArea(String text, int fontSize, int width) {
			super(new GridBagLayout());
			setOpaque(false);
			Style.size(this, width, 128);
			JLabel label = new JLabel(text);
			label.setBackground(new Color(0, 0, 0, 150));
			Style.font(label, fontSize, true);
			label.setForeground(Color.WHITE);

			GridBagConstraints gbc = new GridBagConstraints();
			gbc.anchor = GridBagConstraints.CENTER;
			add(label, gbc);
		}
	}
}
