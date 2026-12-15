/** A character who fights with weapons. */
public interface Fighter extends Character {
    /**
     * Strikes the target with this fighter's attack power.
     * requires: target is not null
     * effects: HP of target decreases by the returned value
     *
     * @param target the character to hit
     * @return 0 if this fighter or the target is dead; otherwise the HP
     *         lost by target, i.e. target.takeDamage(getAttack())
     */
    int attack(Character target);
}
