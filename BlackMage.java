/** จอมเวทย์ดำ: HP น้อย แต่ร่ายเวทแรง เริ่มต้นด้วย MP 40 */
public class BlackMage extends BaseCharacter implements Mage {
    private int mp = 40;

    /**
     * สร้างจอมเวทย์ดำ HP 70, พลังโจมตี 20, พลังป้องกัน 5 และ MP 40
     * requires: name ต้องไม่เป็น null
     *
     * @param name ชื่อของจอมเวทย์
     */
    public BlackMage(String name) {
        super(name, 70, 20, 5);   // HP, ATK, DEF
    }

    /**
     * คืน MP ตอนนี้
     *
     * @return MP ปัจจุบัน อยู่ระหว่าง 0 ถึง 40 (รวมค่าขอบ)
     */
    @Override
    public int getMp() {
        return mp;
    }

    /**
     * ร่ายเวทโจมตีด้วยพลังสองเท่าของพลังโจมตีของจอมเวทย์
     * requires: target ต้องไม่เป็น null
     * effects: ถ้าร่ายเวทได้ MP ลดลง SPELL_COST และ HP ของ target ลดลงเท่ากับ
     * ค่าที่คืน; ถ้าร่ายไม่ได้ ไม่มีอะไรเปลี่ยน
     *
     * @param target ตัวละครที่จะโจมตี
     * @return 0 (ไม่ได้ร่าย) ถ้า getMp() &lt; SPELL_COST หรือจอมเวทย์หรือ target ตายแล้ว;
     *         ไม่เช่นนั้นคือ target.takeDamage(2 * getAttack())
     */
    @Override
    public int castSpell(Character target) {
        if (mp < SPELL_COST || !canTarget(target)) {
            return 0;               // ไม่หัก MP
        }
        mp -= SPELL_COST;
        return hit(target, getAttack() * 2);
    }

    /**
     * อธิบายจอมเวทย์ในหนึ่งบรรทัด
     *
     * @return ข้อความของ BaseCharacter.toString() ต่อท้ายด้วย " MP m"
     */
    @Override
    public String toString() {
        return super.toString() + " MP " + mp;
    }
}
