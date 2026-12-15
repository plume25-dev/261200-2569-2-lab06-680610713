/**
 * A character in the game. Every character has a name, HP, attack and
 * defense values (which include bonuses from worn accessories), and can
 * wear up to {@link #MAX_ACCESSORIES} accessories.
 */
public interface Character {
    /** Maximum number of accessories one character can wear at the same time. */
    int MAX_ACCESSORIES = 2;

    /**
     * Gets the name given to this character.
     *
     * @return the name of this character
     */
    String getName();

    /**
     * Gets the current HP.
     *
     * @return current HP, between 0 and the starting HP, inclusive
     */
    int getHp();

    /**
     * Gets the attack power including bonuses of worn accessories.
     *
     * @return base attack plus the attack bonus of every worn
     *         {@link AttackAccessory}
     */
    int getAttack();

    /**
     * Gets the defense power including bonuses of worn accessories.
     *
     * @return base defense plus the defense bonus of every worn
     *         {@link DefenseAccessory}
     */
    int getDefense();

    /**
     * Makes this character take a hit of the given power.
     * requires: amount &gt;= 0
     * effects: HP of this character decreases by the returned value
     *
     * @param amount power of the hit before defense is applied
     * @return 0 if this character is already dead; otherwise
     *         max(1, amount - getDefense()), but not more than the HP
     *         this character had before the hit
     */
    int takeDamage(int amount);

    /**
     * Tells whether this character is alive.
     *
     * @return true iff getHp() > 0
     */
    default boolean isAlive() {
        return getHp() > 0;
    }

    /**
     * Puts an accessory on this character.
     * effects: accessory is added to the worn accessories only if the
     * result is true; otherwise nothing changes
     *
     * @param accessory the accessory to wear
     * @return true if worn; false if accessory is null, this character
     *         already wears MAX_ACCESSORIES accessories, or this very
     *         accessory object is already worn
     */
    boolean equip(Accessory accessory);
}
