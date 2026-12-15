/** ตัวละครที่ต่อสู้ด้วยเวทซึ่งต้องใช้ MP */
public interface Mage extends Character {
    /** MP ที่ใช้ต่อการร่ายเวทหนึ่งครั้งที่ร่ายสำเร็จ */
    int SPELL_COST = 10;

    /**
     * คืน MP ตอนนี้
     *
     * @return MP ปัจจุบัน ไม่มีทางติดลบ
     */
    int getMp();

    /**
     * ร่ายเวทโจมตีด้วยพลังสองเท่าของพลังโจมตีของจอมเวทย์
     * พลังป้องกันของเป้าหมายยังมีผลอยู่
     * requires: target ต้องไม่เป็น null
     * effects: ถ้าร่ายเวทได้ MP ลดลง SPELL_COST และ HP ของ target ลดลงเท่ากับ
     * ค่าที่คืน; ถ้าร่ายไม่ได้ ไม่มีอะไรเปลี่ยน
     *
     * @param target ตัวละครที่จะโจมตี
     * @return 0 (ไม่ได้ร่าย) ถ้า getMp() &lt; SPELL_COST หรือจอมเวทย์หรือ
     *         target ตายแล้ว; ไม่เช่นนั้นคือ HP ที่ target เสียไป นั่นคือ
     *         target.takeDamage(2 * getAttack())
     */
    int castSpell(Character target);
}
