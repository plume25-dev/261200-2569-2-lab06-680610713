/** ถุงมือที่เพิ่มพลังโจมตี 10 */
public class PowerGauntlet extends BaseAccessory implements AttackAccessory {
    /** สร้างถุงมือชื่อ "Power Gauntlet" */
    public PowerGauntlet() {
        super("Power Gauntlet");
    }

    /**
     * คืนพลังโจมตีที่ถุงมือนี้เพิ่มให้
     *
     * @return 10
     */
    @Override
    public int getAttackBonus() {
        return 10;
    }
}
