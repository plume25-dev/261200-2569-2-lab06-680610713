/**
 * ตัวละครในเกม ตัวละครทุกตัวมีชื่อ, HP, พลังโจมตีและพลังป้องกัน
 * (รวมโบนัสจาก accessory ที่สวม) และสวม accessory ได้ไม่เกิน
 * {@link #MAX_ACCESSORIES} ชิ้น
 */
public interface Character {
    /** จำนวน accessory สูงสุดที่ตัวละครหนึ่งตัวสวมพร้อมกันได้ */
    int MAX_ACCESSORIES = 2;

    /**
     * คืนชื่อของตัวละครนี้
     *
     * @return ชื่อของตัวละครนี้
     */
    String getName();

    /**
     * คืน HP ตอนนี้
     *
     * @return HP ปัจจุบัน อยู่ระหว่าง 0 ถึง HP ตอนเริ่ม (รวมค่าขอบ)
     */
    int getHp();

    /**
     * คืนพลังโจมตีรวมโบนัสของ accessory ที่สวม
     *
     * @return พลังโจมตีพื้นฐาน บวกโบนัสพลังโจมตีของ
     *         {@link AttackAccessory} ทุกชิ้นที่สวม
     */
    int getAttack();

    /**
     * คืนพลังป้องกันรวมโบนัสของ accessory ที่สวม
     *
     * @return พลังป้องกันพื้นฐาน บวกโบนัสพลังป้องกันของ
     *         {@link DefenseAccessory} ทุกชิ้นที่สวม
     */
    int getDefense();

    /**
     * ทำให้ตัวละครนี้โดนโจมตีด้วยพลังที่กำหนด
     * requires: amount &gt;= 0
     * effects: HP ของตัวละครนี้ลดลงเท่ากับค่าที่คืน
     *
     * @param amount พลังของการโจมตี ก่อนหักพลังป้องกัน
     * @return 0 ถ้าตัวละครนี้ตายแล้ว; ไม่เช่นนั้นคือ
     *         max(1, amount - getDefense()) แต่ไม่เกิน HP
     *         ที่ตัวละครนี้มีก่อนโดนโจมตี
     */
    int takeDamage(int amount);

    /**
     * บอกว่าตัวละครนี้ยังมีชีวิตอยู่หรือไม่
     *
     * @return true ก็ต่อเมื่อ getHp() &gt; 0
     */
    default boolean isAlive() {
        return getHp() > 0;
    }

    /**
     * สวม accessory ให้ตัวละครนี้
     * effects: เพิ่ม accessory เข้าไปในรายการที่สวมเฉพาะเมื่อผลเป็น true;
     * ถ้าเป็น false ไม่มีอะไรเปลี่ยน
     *
     * @param accessory accessory ที่จะสวม
     * @return true ถ้าสวมได้; false ถ้า accessory เป็น null, ตัวละครนี้
     *         สวมครบ MAX_ACCESSORIES ชิ้นแล้ว หรือ object ชิ้นนี้
     *         สวมอยู่แล้ว
     */
    boolean equip(Accessory accessory);
}
