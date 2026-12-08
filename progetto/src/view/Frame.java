package view;

import java.awt.Rectangle;
import java.nio.file.Path;
import javax.swing.JFrame;
import javax.swing.WindowConstants;
import controller.JImpossibleMission;
import view.supplementaries.Utility;

/**
 * The custom instance of JFrame
 */
public class Frame extends JFrame {

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The icon path
	 */
	private static final Path ICON_PATH = Path.of("resources","images", "miscellaneous", "icon.png");

	/**
	 * The Constructor method. Returns a Frame instance
	 */
	public Frame() {
		super("JImpossible Mission");
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		this.setBounds(new Rectangle(JImpossibleMission.FRAME_WIDTH, JImpossibleMission.FRAME_HEIGHT));
		this.setIconImage(Utility.loadImageResized(ICON_PATH, 128, 128));
	}

}
