/** A knight: lots of HP and a strong attack, but no spells. */
public class Knight extends BaseCharacter implements Fighter {
    /**
     * Creates a knight with HP 120, attack 30 and defense 15.
     * requires: name is not null
     *
     * @param name the name of the knight
     */
    public Knight(String name) {
        super(name, 120, 30, 15);   // HP, ATK, DEF
    }

    /**
     * Strikes the target with this knight's attack power.
     * requires: target is not null
     * effects: HP of target decreases by the returned value
     *
     * @param target the character to hit
     * @return 0 if this knight or target is dead; otherwise the HP lost by
     *         target, i.e. target.takeDamage(getAttack())
     */
    @Override
    public int attack(Character target) {
        return hit(target, getAttack());
    }
}
