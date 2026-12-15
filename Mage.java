/** A character who fights with spells that cost MP. */
public interface Mage extends Character {
    /** MP spent on each spell that is actually cast. */
    int SPELL_COST = 10;

    /**
     * Gets the current MP.
     *
     * @return current MP, never negative
     */
    int getMp();

    /**
     * Casts an attack spell with twice this mage's attack power.
     * The target's defense still applies.
     * requires: target is not null
     * effects: if the spell is cast, MP decreases by SPELL_COST and HP of
     * target decreases by the returned value; otherwise nothing changes
     *
     * @param target the character to hit
     * @return 0 (spell not cast) if getMp() &lt; SPELL_COST or this mage or
     *         the target is dead; otherwise the HP lost by target, i.e.
     *         target.takeDamage(2 * getAttack())
     */
    int castSpell(Character target);
}
