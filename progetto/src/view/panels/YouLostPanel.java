package view.panels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Image;
import java.nio.file.Path;

import javax.swing.JPanel;
import view.buttons.GoToMenuButton;
import view.buttons.ResetAndLoseButton;
import view.supplementaries.Utility;

/**
 * the panel that is showed when you lose a game
 */
public class YouLostPanel extends JPanel{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * the color around the image when the window has different proportions
	 */
	private static final Color BACKGROUND = new Color(0x14141c);

	/**
	 * the image of the lost game
	 */
	private final Image image;

	/**
	 * constructor method
	 */
	public YouLostPanel() {
		setLayout(new BorderLayout());

		this.image = Utility.loadImage(Path.of("resources", "images", "miscellaneous", "resetLose.png"));

		JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		topPanel.setOpaque(false);

		JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		bottomPanel.setOpaque(false);
		bottomPanel.add(new ResetAndLoseButton());
		topPanel.add(new GoToMenuButton());
		add(bottomPanel, BorderLayout.SOUTH);
		add(topPanel, BorderLayout.NORTH);
	}

	/**
	 * the paint component override
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		g.setColor(BACKGROUND);
		g.fillRect(0, 0, getWidth(), getHeight());
		Utility.drawContain(g, image, this, 0, 0, getWidth(), getHeight());
	}


}
