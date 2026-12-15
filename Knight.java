/** อัศวิน: HP เยอะและโจมตีแรง แต่ร่ายเวทไม่ได้ */
public class Knight extends BaseCharacter implements Fighter {
    /**
     * สร้างอัศวิน HP 120, พลังโจมตี 30 และพลังป้องกัน 15
     * requires: name ต้องไม่เป็น null
     *
     * @param name ชื่อของอัศวิน
     */
    public Knight(String name) {
        super(name, 120, 30, 15);   // HP, ATK, DEF
    }

    /**
     * โจมตีเป้าหมายด้วยพลังโจมตีของอัศวิน
     * requires: target ต้องไม่เป็น null
     * effects: HP ของ target ลดลงเท่ากับค่าที่คืน
     *
     * @param target ตัวละครที่จะโจมตี
     * @return 0 ถ้าอัศวินหรือ target ตายแล้ว; ไม่เช่นนั้นคือ HP ที่ target
     *         เสียไป นั่นคือ target.takeDamage(getAttack())
     */
    @Override
    public int attack(Character target) {
        return hit(target, getAttack());
    }
}
