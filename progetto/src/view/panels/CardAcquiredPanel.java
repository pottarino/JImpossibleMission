package view.panels;

import view.supplementaries.Utility;
import view.supplementaries.Style;
import java.awt.AlphaComposite;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import controller.User;

/**
 * The panel which shows the acquired card
 */
public class CardAcquiredPanel extends JPanel {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The constructor method
	 * @param card the image of the card
	 * @param number the number of the card
	 */
	public CardAcquiredPanel(Image card, int number) {
		Style.size(this, 512, 256);
		setOpaque(false);
		setLayout(new BorderLayout());
		setBackground(new Color(255, 255, 255, 180));

		JLabel titleLabel = new JLabel("CARD ACQUIRED!", SwingConstants.CENTER);
		Style.font(titleLabel, 34, true);
		titleLabel.setForeground(Color.BLACK);
		titleLabel.setOpaque(false);
		add(titleLabel, BorderLayout.NORTH);

		JPanel centerPanel = new JPanel(new BorderLayout());
		centerPanel.setOpaque(false);

		JLabel imageLabel = new JLabel(new ImageIcon(Utility.resizeImage(card, Style.scaled(160), Style.scaled(160))));
		imageLabel.setOpaque(false);
		imageLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
		centerPanel.add(imageLabel, BorderLayout.WEST);

		JLabel numberLabel = new JLabel("N. " + (number + 1) + "/" + User.TOTAL_CARDS, SwingConstants.LEFT);
		Style.font(numberLabel, 32, true);
		numberLabel.setForeground(Color.BLACK);
		numberLabel.setOpaque(false);
		numberLabel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 20));
		centerPanel.add(numberLabel, BorderLayout.CENTER);

		add(centerPanel, BorderLayout.CENTER);
	}

	/**
	 * paint component override
	 */
	@Override
	public void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setComposite(AlphaComposite.SrcOver.derive(0.8f));
		g2.setColor(Color.WHITE);
		g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
		g2.dispose();
		super.paintComponent(g);
	}



}
