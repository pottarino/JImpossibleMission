package controller;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import model.entities.Player;
import model.scenario.AbstractCard;

/**
 * User class. This class saves the important information of a User, such as his name, avatar, score etc.
 * This class is serializable so you can save your user.
 */
public class User implements Comparable<User>, Serializable {

	/**
	 * 7th version of the user
	 */
	private static final long serialVersionUID = 7L;

	/**
	 * The user's avatar
	 */
	private Avatar avatar;
	/**
	 * the user's max level reached in game
	 */
	private int maxLevel;
	/**
	 * the user's remaining lives
	 */
	private int lives;

	/**
	 * the number of the player's losses
	 */
	private int losses;

	/**
	 * the number of the player's wins
	 */
	private int wins;

	/**
	 * the user's score
	 */
	private int gameScore;

	/**
	 * the user's total score
	 */
	private int totalScore;

	/**
	 * the user's past scores
	 */
	private int[] scores;
	/**
	 * the username of the user
	 */
	private String username;

	/**
	 * the number of cards the user has achieved
	 */
	private int cards;

	/**
	 * path of the users saves
	 */
	public static final Path USER_PATH = Path.of("users");

	/**
	 * the lives of a user at the beginning of a game
	 */
	private static final int STARTING_LIVES = 20;

	/**
	 * the number of cards needed to complete the game
	 */
	public static final int TOTAL_CARDS = 8;

	/**
	 * User constructor
	 * @param username the username of the user
	 * @param avatar the selected avatar
	 */
	public User(String username, Avatar avatar) {
		this.username = availableUsername(username);
		this.avatar = avatar;
		this.maxLevel = 1;
		this.lives = STARTING_LIVES;
		this.losses = 0;
		this.wins = 0;
		cards = 0;
		scores = new int[0];
		this.gameScore = calcScore();
		totalScore = gameScore;
		alignPlayerToUser();
		if(GameRunner.DEBUG) System.out.println("Created user! \n" + this);
	}


	/**
	 * returns the first username not already used by a saved user.
	 * If the name is already taken, a number is appended to it
	 * @param name the chosen name
	 * @return the available username
	 */
	private static String availableUsername(String name) {
		String candidate = name;
		for(int i = 1; Files.exists(USER_PATH.resolve(candidate + ".user")); i++) {
			candidate = name + i;
		}
		return candidate;
	}

	/**
	 * gets the user's score
	 * @return the score of the current game
	 */
	private int calcScore() {
		return (int) (Math.pow(maxLevel, 2) * lives * cards);
	}

	/**
	 * resets the user playing stats
	 */
	public void reset() {
		maxLevel = 1;
		lives = STARTING_LIVES;
		cards = 0;
		scores = Arrays.copyOf(scores, scores.length + 1);
		scores[scores.length - 1] = gameScore;
		gameScore = 0;
		updateScores();
		alignPlayerToUser();
		save();
	}

	/**
	 * aligns the player's instance to the user's stats
	 * @see Player
	 */
	public void alignPlayerToUser() {
		Player p = Player.getInstance();
		p.setLives(lives);
		p.setCards(cards);
		AbstractCard.alignCardsToPlayer();
	}

	/**
	 * Levels up the user
	 */
	public void levelUp() {
		if (maxLevel < LevelBuilder.LAST_LEVEL) {
			maxLevel++;
			gameScore = calcScore();
		}
	}

	/**
	 * Saves the user
	 */
	public void save() {
		lives = Player.getInstance().getLives();
		updateScores();
		cards = Player.getInstance().getCards();
		Leaderboard.getInstance().remove(this);
		Leaderboard.getInstance().add(this);
		saveFile();
		alignPlayerToUser();
	}

	/**
	 * private helper for saving the file
	 */
	private void saveFile() {
		Path finalPath = USER_PATH.resolve(getUsername() + ".user");
		Path tempPath = USER_PATH.resolve(getUsername() + ".user.tmp");
		try {
			Files.createDirectories(USER_PATH);
			try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(tempPath))) {
				oos.writeObject(this);
			}
			Files.move(tempPath, finalPath, StandardCopyOption.REPLACE_EXISTING);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * loads a user by his name
	 * @param username the username
	 * @return the user
	 */
	public static User loadUser(String username) {
		User saved = loadUser(USER_PATH.resolve(username + ".user"));
		return saved != null ? saved : new User(username, Avatar.AVATAR1);
	}

	/**
	 * loads a user from the path
	 * @param path the user path
	 * @return the user
	 */
	public static User loadUser(Path path) {
		try (ObjectInputStream is = new ObjectInputStream(Files.newInputStream(path))) {
			return (User) is.readObject();
		} catch (IOException | ClassNotFoundException e) {
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * max level of the user getter
	 * @return max level of the user
	 */
	public int getMaxLevel() {
		return maxLevel;
	}

	/**
	 * updates the game score and the total score
	 */
	private void updateScores() {
		gameScore = calcScore();
		totalScore = Arrays.stream(scores).sum() + gameScore;
	}

	/**
	 * number of wins of the user
	 */
	public void addWin() {
		wins++;
		updateScores();
	}

	/**
	 * number of losses of the user
	 */
	public void addLoss() {
		losses++;
		updateScores();
	}

	/**
	 * getter of the cards number
	 * @return the number of cards of the user
	 */
	public int getCards() {
		return cards;
	}

	/**
	 * username getter
	 * @return the username of the user
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * the username identifies the user
	 */
	@Override
	public int hashCode() {
		return Objects.hash(username);
	}

	/**
	 * setter for the user cards
	 * @param n the new number of cards that the user has
	 */
	public void setCards(int n) {
		cards = n;
		alignPlayerToUser();
	}

	/**
	 * two users are the same user if they have the same username
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		return Objects.equals(username, ((User) obj).username);
	}

	/**
	 * Gives back some information about the user.
	 */
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Username: ").append(username).append("\n")
				.append("Max Level: ").append(maxLevel).append("\n")
				.append("Lives: ").append(lives).append("\n")
				.append("Total Score: ").append(totalScore).append("\n")
				.append("Cards: ").append(cards).append("\n")
				.append("Wins: ").append(wins).append("\n")
				.append("Losses: ").append(losses).append("\n")
				.append("Total games: ").append(wins + losses + 1).append("\n");
		return sb.toString();
	}


	/**
	 * checks if a user has the same ranking of another user
	 * @param u the user to confront
	 * @return if their rankings are the same
	 */
	public boolean equalsRanking(User u) {
		return getTotalScore() == u.getTotalScore() && this.wins == u.wins && this.losses == u.losses;
	}

	/**
	 * Compares two users based on:
	 * 1. Total score (higher is better)
	 * 2. Wins (higher is better)
	 * 3. Losses (lower is better)
	 * 4. Game score (higher is better)
	 *
	 * @param u the user to compare with
	 * @return negative if this user comes before, positive if it comes after, 0 if they are equal
	 */
	@Override
	public int compareTo(User u) {
		int result = Integer.compare(u.getTotalScore(), getTotalScore());
		if (result != 0) return result;
		result = Integer.compare(u.wins, wins);
		if (result != 0) return result;
		result = Integer.compare(losses, u.losses);
		if (result != 0) return result;
		return Integer.compare(u.getGameScore(), getGameScore());
	}


	/**
	 * avatar getter
	 * @return the avatar of the user
	 */
	public Avatar getAvatar() {
		return avatar;
	}

	/**
	 * lives getter
	 * @return how many lives has the user
	 */
	public int getLives() {
		return lives;
	}

	/**
	 * lives setter
	 * @param lives the new amount of lives
	 */
	public void setLives(int lives) {
		this.lives = lives;
		this.gameScore = calcScore();
	}

	/**
	 * score getter
	 * @return the score of the user in the current game
	 */
	public int getGameScore() {
		updateScores();
		return gameScore;
	}

	/**
	 * total score getter
	 * @return the sum of the scores of all the games of the user
	 */
	public int getTotalScore() {
		updateScores();
		return totalScore;
	}

	/**
	 * gets the list of the user from saved files
	 * @return a user list
	 */
	public static List<User> getUsers() {
		ArrayList<User> users = new ArrayList<>();
		if (!Files.isDirectory(USER_PATH)) return users;
		synchronized (User.class) {
			try (Stream<Path> paths = Files.list(USER_PATH)) {
				paths.filter(p -> p.toString().endsWith(".user"))
						.sorted()
						.map(User::loadUser)
						.filter(Objects::nonNull)
						.forEach(users::add);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return users;
	}

	/**
	 * wins getter
	 * @return the number of games won by the user
	 */
	public int getWins() {
		return wins;
	}

	/**
	 * losses getter
	 * @return the number of games lost by the user
	 */
	public int getLosses() {
		return losses;
	}


}
