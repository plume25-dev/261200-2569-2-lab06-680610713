public class PowerGauntlet extends BaseAccessory implements AttackAccessory {

    public PowerGauntlet() {
        super("Power Gauntlet");
    }

    @Override
    public int getAttackBonus() {
        return 10;
    }
}
