package controller;


/**
 * Options enumeration
 */
public enum Options {

	START("START"), SETTINGS("SETTINGS"), GAME("GAME"), LOSS("LOSS"),
	LEADERBOARD("LEADERBOARD"), LEVELS("LEVELS"), RESUME("GAME"),
	NEW_GAME("NEW GAME"), LOAD_GAME("LOAD USER"), SELECT_LEVEL("SELECT"),
	COMPUTER("COMPUTER"), WINNER("WINNER");

	/**
	 * the option's name
	 */
	private final String name;

	/**
	 * the private builder
	 * @param s the name
	 */
	private Options(String s) {
		this.name = s;
	}

	/**
	 * returns the name of the option
	 * @return the name of the page shown by the option
	 */
	public String getName() {
		return name;
	}
}
