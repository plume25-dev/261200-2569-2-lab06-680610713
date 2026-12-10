public class IronRing extends BaseAccessory implements DefenseAccessory {

    public IronRing() {
        super("Iron Ring");
    }

    @Override
    public int getDefenseBonus() {
        return 5;
    }
}
