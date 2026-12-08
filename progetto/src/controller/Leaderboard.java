package controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The class that manages the leaderboard
 * Singleton pattern
 */
public class Leaderboard {

	/**
	 * The instance of the leaderboard
	 */
	private static Leaderboard instance;

	/**
	 * the users' list
	 * @see User
	 */
	private static final List<User> leaderboard =
			Collections.synchronizedList(new ArrayList<>(User.getUsers()));

	/**
	 * private constructor
	 */
	private Leaderboard() {}


	/**
	 * instance getter, updates the order
	 * @return the instance
	 */
	public static Leaderboard getInstance() {
		if (instance == null) {
			instance = new Leaderboard();
		}
		instance.sort();
		return instance;
	}

	/**
	 * sorts the user list by their ranking
	 * @see User#compareTo(User)
	 */
	public void sort() {
		synchronized (leaderboard) {
			Collections.sort(leaderboard);
		}
	}


	/**
	 * checks if the user is in the leaderboard
	 * @param user the user
	 * @return if the user is in the leaderboard
	 */
	public boolean contains(User user) {
		synchronized (leaderboard) {
			return leaderboard.contains(user);
		}
	}


	/**
	 * adds the user to the leaderboard
	 * @param user the leader to add
	 */
	public void add(User user) {
		synchronized (leaderboard) {
			leaderboard.add(user);
			sort();
		}
	}

	/**
	 * removes a user from the leaderboard
	 * @param user the user to remove
	 */
	public void remove(User user) {
		synchronized (leaderboard) {
			leaderboard.remove(user);
		}
	}

	/**
	 * updates the rankings and returns them updated
	 * @return the rankings
	 */
	public Map<Integer, List<User>> getRankings() {
		synchronized (leaderboard) {
			Map<Integer, List<User>> rankingMap = new LinkedHashMap<>();
			int ranking = 1;
			for (int i = 0; i < leaderboard.size(); i++) {
				User u = leaderboard.get(i);
				if (i > 0 && u.equalsRanking(leaderboard.get(i - 1))) {
					rankingMap.computeIfAbsent(ranking, k -> new ArrayList<>()).add(u);
				} else {
					ranking = i + 1;
					rankingMap.put(ranking, new ArrayList<>(List.of(u)));
				}
			}
			return rankingMap;
		}
	}

}
