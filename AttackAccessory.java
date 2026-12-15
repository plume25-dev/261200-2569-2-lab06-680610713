/** accessory ที่เพิ่มพลังโจมตีให้คนที่สวม */
public interface AttackAccessory extends Accessory {
    /**
     * คืนพลังโจมตีที่เพิ่มให้คนที่สวม
     *
     * @return ค่าโบนัส ไม่มีทางติดลบ
     */
    int getAttackBonus();
}
