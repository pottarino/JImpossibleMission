package view.panels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.nio.file.Path;
import java.awt.FlowLayout;
import javax.swing.JPanel;
import view.buttons.GoBackButton;
import view.buttons.GoToMenuButton;
import view.buttons.ResetAndWinButton;
import view.supplementaries.Utility;

/**
 * The panel for when you have won!
 */
public class YouWonPanel extends JPanel {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * the color around the image when the window has different proportions
	 */
	private static final Color BACKGROUND = new Color(0x141034);

	/**
	 * the image of the crown
	 */
	private Image image;

	/**
	 * background image
	 */
	private Image background;

	/**
	 * constructor method
	 */
	public YouWonPanel() {
		this.image = Utility.loadImage(Path.of("resources", "images", "cards", "crown_card.png"));
		background = Utility.loadImage(Path.of("resources", "images", "miscellaneous", "resetWin.png"));
		setLayout(new BorderLayout());

		JPanel topPanel = new JPanel(new BorderLayout());
		topPanel.setOpaque(false);

		JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		leftPanel.setOpaque(false);
		leftPanel.add(new GoToMenuButton());

		JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		rightPanel.setOpaque(false);
		rightPanel.add(new GoBackButton());

		JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		bottomPanel.setOpaque(false);
		bottomPanel.add(new ResetAndWinButton());
		topPanel.add(leftPanel, BorderLayout.WEST);
		topPanel.add(rightPanel, BorderLayout.EAST);
		add(bottomPanel, BorderLayout.SOUTH);
		add(topPanel, BorderLayout.NORTH);
	}

	/**
	 * paint component override
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(BACKGROUND);
		g.fillRect(0, 0, getWidth(), getHeight());
		Utility.drawContain(g, background, this, 0, 0, getWidth(), getHeight());
		int side = Math.min(getWidth(), getHeight()) / 3;
		Utility.drawContain(g, image, this, (getWidth() - side) / 2, (getHeight() - side) / 2, side, side);
	}

}
