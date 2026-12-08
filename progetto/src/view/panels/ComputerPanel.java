package view.panels;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import java.nio.file.Path;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import controller.listeners.ComputerListeners;
import model.scenario.AbstractComputer;
import view.decorators.ComputerDecorator;
import view.supplementaries.Style;
import view.supplementaries.Utility;

/**
 * The panel of the computer, where the player can stop the enemies or reset the lifts
 */
public class ComputerPanel extends JPanel {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * images root path
	 */
	private static final Path IMAGE_ROOT_PATH = Path.of("resources", "images", "miscellaneous");

	/**
	 * the icons of the computer buttons
	 */
	private static final Image STOP_ICON = Utility.loadImage(IMAGE_ROOT_PATH.resolve("stopenemies.png")),
			EXIT_ICON = Utility.loadImage(IMAGE_ROOT_PATH.resolve("logoff.png")),
			LIFT_ICON = Utility.loadImage(IMAGE_ROOT_PATH.resolve("callLift.png"));

	/**
	 * the size of the icons of the buttons
	 */
	private static final int ICON_SIZE = 120;

	/**
	 * the background of the computer
	 */
	private Image background;

	/**
	 * the computer action listener
	 */
	private ComputerListeners cl;

	/**
	 * constructor method
	 * @param pc the computer to display
	 */
	public ComputerPanel(AbstractComputer pc) {

		if(pc instanceof ComputerDecorator decorator) background = decorator.getBackground();
		cl = new ComputerListeners(pc);

		this.setLayout(new GridBagLayout());

		JPanel menu = new JPanel(new GridLayout(1, 3, 40, 0)) {
			private static final long serialVersionUID = 1L;
			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(Style.PANEL);
				g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
				g2.dispose();
			}
		};
		menu.setOpaque(false);
		menu.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
		menu.add(createButton("RESET LIFTS", LIFT_ICON, cl.new Lifts()));
		menu.add(createButton("STUN ENEMIES", STOP_ICON, cl.new Stop()));
		menu.add(createButton("LOG OFF", EXIT_ICON, cl.new Exit()));
		this.add(menu);
	}

	/**
	 * creates a button with a big icon and its text below
	 * @param text the text of the button
	 * @param icon the icon of the button
	 * @param listener the listener
	 * @return the button
	 */
	private JButton createButton(String text, Image icon, ActionListener listener) {
		JButton button = new JButton();
		Style.iconButton(button, icon, ICON_SIZE, null);
		button.setText(text);
		button.addActionListener(listener);
		button.setVerticalTextPosition(SwingConstants.BOTTOM);
		button.setHorizontalTextPosition(SwingConstants.CENTER);
		Style.font(button, 24, true);
		button.setForeground(Style.TEXT);
		return button;
	}

	/**
	 * paint component override
	 */
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		Utility.drawCover(g, background, this);
	}

}
