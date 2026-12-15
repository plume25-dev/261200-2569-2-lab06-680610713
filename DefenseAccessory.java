/** accessory ที่เพิ่มพลังป้องกันให้คนที่สวม */
public interface DefenseAccessory extends Accessory {
    /**
     * คืนพลังป้องกันที่เพิ่มให้คนที่สวม
     *
     * @return ค่าโบนัส ไม่มีทางติดลบ
     */
    int getDefenseBonus();
}
