package controller;
import java.util.Observable;

/**
 * Navigator class made for navigating the options
 * Singleton pattern
 */
@SuppressWarnings("deprecation")
public class Navigator extends Observable {

	/**
	 * saves the last option so going back is possible
	 */
	private Options last;

	/**
	 * the current option
	 */
	private Options current;

	/**
	 * only navigator instance
	 */
	private static Navigator instance;

	/**
	 * private builder
	 */
	private Navigator() {
		current = Options.START;
	}

	/**
	 * instance getter
	 * @return the instance
	 */
	public static Navigator getInstance() {
		if (instance == null)
			instance = new Navigator();
		return instance;
	}

	/**
	 * Navigates to the selected option
	 * @param option where you have to navigate
	 */
	public void navigate(Options option) {
		last = current;
		current = option;
		setChanged();
		notifyObservers(option);
	}

	/**
	 * Makes you go back to the last option before the current one.
	 * @see view.buttons.GoBackButton
	 */
	public void goBack() {
		if(last != Options.WINNER) navigate(last);
	}
}
