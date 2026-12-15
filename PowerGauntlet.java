/** A gauntlet that adds 10 attack power. */
public class PowerGauntlet extends BaseAccessory implements AttackAccessory {
    /**
     * Creates a gauntlet named "Power Gauntlet".
     */
    public PowerGauntlet() {
        super("Power Gauntlet");
    }

    /**
     * Gets the attack power added by this gauntlet.
     *
     * @return 10
     */
    @Override
    public int getAttackBonus() {
        return 10;
    }
}
