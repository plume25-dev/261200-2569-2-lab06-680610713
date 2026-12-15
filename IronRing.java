/** แหวนที่เพิ่มพลังป้องกัน 5 */
public class IronRing extends BaseAccessory implements DefenseAccessory {
    /** สร้างแหวนชื่อ "Iron Ring" */
    public IronRing() {
        super("Iron Ring");
    }

    /**
     * คืนพลังป้องกันที่แหวนวงนี้เพิ่มให้
     *
     * @return 5
     */
    @Override
    public int getDefenseBonus() {
        return 5;
    }
}
