/** A ring that adds 5 defense power. */
public class IronRing extends BaseAccessory implements DefenseAccessory {
    /**
     * Creates a ring named "Iron Ring".
     */
    public IronRing() {
        super("Iron Ring");
    }

    /**
     * Gets the defense power added by this ring.
     *
     * @return 5
     */
    @Override
    public int getDefenseBonus() {
        return 5;
    }
}
