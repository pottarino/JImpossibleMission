package controller;

/**
 * the avatars enumeration.
 */
public enum Avatar {

	AVATAR1("X Æ A-12",
			"""
			Profession: Archaeologist of dead stars
			Motivation: To bring back the memory of a people the galaxy has forgotten
			X Æ A-12 is the last astronaut of Thal-9, a world that went silent while he was mapping the far side of its moon. When he came home, the cities were dust and the archives were empty.
			Since then he has drifted from ruin to ruin, reading the circuits of broken machines the way others read old books, and he learned one thing: the old empires all spoke of the same relic.
			According to those records, the Lost Crown stores the memories of everyone who ever wore it. Somewhere in its pieces there could be the voices of his people.
			The fortress that hides it is full of guardian robots, but he is not afraid of machines. He talks to them, he hacks them, and when he has to, he outruns them.
			"""),

	AVATAR2("Pratt",
			"""
			Profession: Retired burglar, reluctant relic hunter
			Motivation: To pay off an old debt and keep his family out of trouble
			Pratt grew up in the walls of the old city, where a small mouse learns early that every lock has a weak spot and every guard takes a nap sooner or later.
			He was the best thief of his generation, until a job went wrong and his family paid the price. He swore he would never steal again.
			Then someone started hunting the pieces of the Lost Crown, and Pratt knew exactly what that crown could do in the wrong paws. So he broke his promise, one last time.
			He is small, quick and patient. He opens every drawer, checks every cabinet and never leaves a room until he is sure it holds nothing more. A bit of cheese for the road never hurts either.
			"""),

	AVATAR3("Tadprince",
			"""
			Profession: Exiled prince of the Lilypond Kingdom
			Motivation: To break the curse and return to his throne
			Tadprince was the heir of a peaceful kingdom among the reeds, until a jealous court wizard stole the royal crown and turned the young prince into a frog in front of his own people.
			The crown was shattered and its pieces were scattered far away, inside a fortress of iron and stone where no frog was ever meant to set foot.
			Tadprince did not give up. He kept his royal cloak, his good manners and an impressive jump, and he learned to fight with them.
			He believes that a true king is the one who walks the hardest path for his people, so he is ready to search every room of the fortress, one leap at a time.
			"""),

	AVATAR4("Thron",
			"""
			Profession: Fallen king, now a restless spirit
			Motivation: To take back the crown that was stolen from him, and find out who betrayed him
			Centuries ago Thron was a feared and respected king. On the night of his coronation he was betrayed, and when he woke up he was nothing but bones and shadow, bound to the world of the living.
			Nobody remembers his name anymore, but he remembers everything: the faces at the banquet, the poisoned cup, the crown torn from his head.
			Legends say the Lost Crown can give a body back to whoever completes it. Thron wants his life back, but more than that, he wants the truth.
			He moves silently through the darkest corridors, and robots and traps don't scare someone who has already died once. Whether he seeks justice or revenge, maybe not even he knows.
			""");

	/**
	 * avatar's name
	 */
	public final String name;

	/**
	 * the avatar's lore
	 */
	public final String lore;

	/**
	 * the avatar constructor
	 * @param name the name
	 * @param lore the lore
	 */
	private Avatar(String name, String lore) {
		this.name = name;
		this.lore = lore;
	}


}
