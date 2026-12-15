/** ตัวละครที่ต่อสู้ด้วยอาวุธ */
public interface Fighter extends Character {
    /**
     * โจมตีเป้าหมายด้วยพลังโจมตีของนักสู้คนนี้
     * requires: target ต้องไม่เป็น null
     * effects: HP ของ target ลดลงเท่ากับค่าที่คืน
     *
     * @param target ตัวละครที่จะโจมตี
     * @return 0 ถ้านักสู้คนนี้หรือ target ตายแล้ว; ไม่เช่นนั้นคือ HP
     *         ที่ target เสียไป นั่นคือ target.takeDamage(getAttack())
     */
    int attack(Character target);
}
