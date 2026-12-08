package view.panels;

import java.awt.CardLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.nio.file.Path;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JPanel;
import controller.JImpossibleMission;
import controller.Navigator;
import controller.Options;
import controller.Selector;
import controller.GameRunner;
import model.Level;
import model.scenario.AbstractComputer;
import view.View;
import view.leaderboard.LeaderboardPanel;
import view.supplementaries.AudioManager;
import view.supplementaries.Style;

/**
 * the main panel of the game!
 * singleton pattern here!!!
 */
@SuppressWarnings("deprecation")
public class MainPanel extends JPanel implements Observer{

	/**
	 * serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * the main panel single instance
	 */
	private static MainPanel instance;

	/**
	 * general audio paths
	 */
	private static final Path OST_PATH = Path.of("resources", "audio", "game", "ost.wav"),
			WIN_PATH = Path.of("resources", "audio", "game", "win.wav");

	/**
	 * the gaming panel instance
	 */
	private GamingPanel gp;

	/**
	 * the leaderboard panel instance
	 */
	private LeaderboardPanel lp;

	/**
	 * the level selector panel instance
	 */
	private LevelSelectorPanel lsp;

	/**
	 * the load user panel instance
	 */
	private LoadUserPanel lup;

	/**
	 * the starting panel instance
	 */
	private StartingPanel strp;

	/**
	 * the new game panel instance
	 */
	private NewGamePanel ngp;

	/**
	 * the settings panel instance
	 */
	private SettingsPanel stgp;

	/**
	 * the name of the current showing page
	 */
	private String current;

	/**
	 * if the victory music is playing instead of the soundtrack
	 */
	private boolean winMusic;

	/**
	 * the card layout
	 */
	private static CardLayout cd;

	/**
	 * the computer panel instance
	 */
	private ComputerPanel pc;


	/**
	 * private constructor of the main panel
	 */
	private MainPanel() {
		if(View.DEBUG) System.out.println("Creating Main panel...");
		cd = new CardLayout();
		current = "START";
		Navigator.getInstance().addObserver(this);
		Selector.getInstance().addObserver(this);
		this.setLayout(cd);
		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				Style.updateScale(getWidth(), getHeight());
				Style.rescale(MainPanel.this);
			}
		});
		lp = new LeaderboardPanel();
		lup = new LoadUserPanel();
		strp = new StartingPanel();
		stgp = new SettingsPanel();
		ngp = new NewGamePanel();
		this.add(lp, "LEADERBOARD");
		this.add(lup, "LOAD USER");
		this.add(strp, "START");
		this.add(stgp, "SETTINGS");
		this.add(ngp, "NEW GAME");
		this.add(new YouWonPanel(), "WINNER");
		this.add(new YouLostPanel(), "LOSS");
		cd.show(this, "START");
		AudioManager.getInstance().loop(OST_PATH);
		if(View.DEBUG) System.out.println("Finished!");
	}

	/**
	 * instance getter of the mainpanel
	 * @return the main panel instance
	 */
	public static synchronized MainPanel getInstance() {
		if(instance == null) instance = new MainPanel();
		return instance;
	}

	/**
	 * revalidates the main panel's panels
	 */
	public void revalidatePanels() {
		if(View.DEBUG) System.out.println("Revalidating MainPanel");
		if(JImpossibleMission.getUser().isPresent() && lsp == null) {
			lsp = LevelSelectorPanel.getInstance(JImpossibleMission.getUser().get());
			this.add(lsp, "SELECT");
		}
		if(lup != null) lup.reupdate();
		if(lsp != null) lsp.validateButtons();
		if(gp != null) this.add(gp, "GAME");
		if(pc != null) this.add(pc, "COMPUTER");
		cd.show(this, current);
		Style.rescale(this);
	}

	/**
	 * updates the panel
	 */
	@Override
	public void update(Observable o, Object arg) {
		if(GameRunner.DEBUG) System.out.println("Switch from " + current);
		revalidatePanels();

		if(arg instanceof Options option) {
			current = option.getName();
			if(winMusic && option != Options.WINNER) {
				winMusic = false;
				AudioManager.getInstance().stop(WIN_PATH);
				AudioManager.getInstance().loop(OST_PATH);
			}
			switch(option) {
			case GAME -> GameRunner.getInstance().resume();
			case LEADERBOARD -> lp.reload();
			case WINNER -> {
				GameRunner.getInstance().pause();
				if(!winMusic) {
					winMusic = true;
					AudioManager.getInstance().stop(OST_PATH);
					AudioManager.getInstance().loop(WIN_PATH);
				}
			}
			default -> {}
			}
		}
		else if(arg instanceof Level lvl) {
			if(gp != null) {
				gp.dispose();
				remove(gp);
			}
			if(pc != null) remove(pc);
			gp = new GamingPanel(lvl);
			AbstractComputer[] computers = lvl.getComputers();
			pc = computers != null && computers.length > 0 ? new ComputerPanel(computers[0]) : null;
			current = "GAME";
			GameRunner.getInstance().runGame(lvl);
		}

		revalidatePanels();
		if(GameRunner.DEBUG) System.out.println("to " + current);
	}

	/**
	 * getter for the gamingpanel
	 * @return the gaming panel
	 */
	public GamingPanel getGamingPanel() {
		return gp;
	}
}
