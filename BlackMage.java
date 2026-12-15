/** A black mage: little HP, but casts strong spells. Starts with 40 MP. */
public class BlackMage extends BaseCharacter implements Mage {
    private int mp = 40;

    /**
     * Creates a black mage with HP 70, attack 20, defense 5 and MP 40.
     * requires: name is not null
     *
     * @param name the name of the mage
     */
    public BlackMage(String name) {
        super(name, 70, 20, 5);   // HP, ATK, DEF
    }

    /**
     * Gets the current MP.
     *
     * @return current MP, between 0 and 40, inclusive
     */
    @Override
    public int getMp() {
        return mp;
    }

    /**
     * Casts an attack spell with twice this mage's attack power.
     * requires: target is not null
     * effects: if the spell is cast, MP decreases by SPELL_COST and HP of
     * target decreases by the returned value; otherwise nothing changes
     *
     * @param target the character to hit
     * @return 0 (spell not cast) if getMp() &lt; SPELL_COST or this mage or
     *         target is dead; otherwise target.takeDamage(2 * getAttack())
     */
    @Override
    public int castSpell(Character target) {
        if (mp < SPELL_COST || !canTarget(target)) {
            return 0;               // MP is not spent
        }
        mp -= SPELL_COST;
        return hit(target, getAttack() * 2);
    }

    /**
     * Describes this mage in one line.
     *
     * @return the text of BaseCharacter.toString() followed by " MP m"
     */
    @Override
    public String toString() {
        return super.toString() + " MP " + mp;
    }
}
