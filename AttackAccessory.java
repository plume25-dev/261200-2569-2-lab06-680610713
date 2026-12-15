/** An accessory that adds attack power to its wearer. */
public interface AttackAccessory extends Accessory {
    /**
     * Gets the attack power added to the wearer.
     *
     * @return the bonus, never negative
     */
    int getAttackBonus();
}
