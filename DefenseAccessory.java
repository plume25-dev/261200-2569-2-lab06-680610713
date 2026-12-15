/** An accessory that adds defense power to its wearer. */
public interface DefenseAccessory extends Accessory {
    /**
     * Gets the defense power added to the wearer.
     *
     * @return the bonus, never negative
     */
    int getDefenseBonus();
}
