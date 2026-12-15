/** ส่วนที่ accessory ทุกชิ้นมีเหมือนกัน คือชื่อ */
public abstract class BaseAccessory implements Accessory {
    private final String name;

    /**
     * สร้าง accessory ด้วยชื่อที่กำหนด
     * requires: name ต้องไม่เป็น null
     *
     * @param name ชื่อของ accessory
     */
    protected BaseAccessory(String name) {
        this.name = name;
    }

    /**
     * คืนชื่อของ accessory นี้
     *
     * @return ชื่อที่กำหนดตอนสร้าง
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * อธิบาย accessory นี้เป็นข้อความ
     *
     * @return ข้อความเดียวกับ getName()
     */
    @Override
    public String toString() {
        return name;
    }
}
