import java.util.ArrayList;
import java.util.List;

/**
 * ส่วนที่ตัวละครทุกอาชีพมีเหมือนกัน: ชื่อ, HP, ค่าพลังพื้นฐาน, accessory ที่สวม,
 * การคำนวณค่าพลัง และการรับดาเมจ อาชีพใหม่แค่ extends คลาสนี้
 * แล้วเขียนท่าโจมตีของตัวเองเพิ่ม
 */
public abstract class BaseCharacter implements Character {
    private final String name;
    private final int baseAttack;
    private final int baseDefense;
    private int hp;
    private final List<Accessory> accessories = new ArrayList<>();

    /**
     * สร้างตัวละครที่ยังไม่ได้สวม accessory
     * requires: name ต้องไม่เป็น null, hp &gt; 0, baseAttack &gt;= 0, baseDefense &gt;= 0
     *
     * @param name        ชื่อตัวละคร
     * @param hp          HP ตอนเริ่ม
     * @param baseAttack  พลังโจมตีไม่รวม accessory
     * @param baseDefense พลังป้องกันไม่รวม accessory
     */
    protected BaseCharacter(String name, int hp, int baseAttack, int baseDefense) {
        this.name = name;
        this.hp = hp;
        this.baseAttack = baseAttack;
        this.baseDefense = baseDefense;
    }

    /**
     * คืนชื่อที่กำหนดตอนสร้าง
     *
     * @return ชื่อของตัวละครนี้
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * คืน HP ตอนนี้
     *
     * @return HP ปัจจุบัน อยู่ระหว่าง 0 ถึง HP ตอนเริ่ม (รวมค่าขอบ)
     */
    @Override
    public int getHp() {
        return hp;
    }

    /**
     * คืนพลังโจมตีรวม accessory
     *
     * @return baseAttack บวก getAttackBonus() ของ AttackAccessory ทุกชิ้นที่สวม
     */
    @Override
    public int getAttack() {
        int total = baseAttack;
        for (Accessory a : accessories) {
            if (a instanceof AttackAccessory atk) {
                total += atk.getAttackBonus();
            }
        }
        return total;
    }

    /**
     * คืนพลังป้องกันรวม accessory
     *
     * @return baseDefense บวก getDefenseBonus() ของ DefenseAccessory ทุกชิ้นที่สวม
     */
    @Override
    public int getDefense() {
        int total = baseDefense;
        for (Accessory a : accessories) {
            if (a instanceof DefenseAccessory def) {
                total += def.getDefenseBonus();
            }
        }
        return total;
    }

    /**
     * รับการโจมตี
     * requires: amount &gt;= 0
     * effects: HP ลดลงเท่ากับค่าที่คืน
     *
     * @param amount พลังของการโจมตี ก่อนหักพลังป้องกัน
     * @return 0 ถ้าตายแล้ว; ไม่เช่นนั้นคือ max(1, amount - getDefense())
     *         แต่ไม่เกิน HP ก่อนโดนโจมตี
     */
    @Override
    public int takeDamage(int amount) {
        if (!isAlive()) {
            return 0;
        }
        int damage = Math.max(1, amount - getDefense());
        damage = Math.min(damage, hp);   // HP ไม่มีทางต่ำกว่า 0
        hp -= damage;
        return damage;
    }

    /**
     * สวม accessory
     * effects: เพิ่ม accessory เข้าไปเฉพาะเมื่อผลเป็น true
     *
     * @param accessory accessory ที่จะสวม
     * @return false ถ้า accessory เป็น null, สวมครบ MAX_ACCESSORIES ชิ้นแล้ว
     *         หรือ object ชิ้นนี้สวมอยู่แล้ว; นอกนั้น true
     */
    @Override
    public boolean equip(Accessory accessory) {
        if (accessory == null
                || accessories.size() >= MAX_ACCESSORIES
                || accessories.contains(accessory)) {
            return false;
        }
        accessories.add(accessory);
        return true;
    }

    /**
     * บอกว่าตอนนี้ตัวละครนี้โจมตีเป้าหมายได้หรือไม่
     * ท่าโจมตีทุกแบบใช้ method นี้ เพื่อให้เขียนการตรวจไว้ที่เดียว
     * requires: target ต้องไม่เป็น null
     *
     * @param target เป้าหมายที่ต้องการโจมตี
     * @return true ก็ต่อเมื่อทั้งตัวละครนี้และ target ยังมีชีวิตอยู่
     */
    protected boolean canTarget(Character target) {
        return isAlive() && target.isAlive();
    }

    /**
     * ส่งการโจมตีด้วยพลังที่กำหนดไปที่เป้าหมาย
     * ท่าโจมตีทุกแบบใช้ method นี้ เพื่อให้เขียนการตรวจไว้ที่เดียว
     * requires: target ต้องไม่เป็น null, power &gt;= 0
     * effects: HP ของ target ลดลงเท่ากับค่าที่คืน
     *
     * @param target ตัวละครที่จะโจมตี
     * @param power  พลังของการโจมตี ก่อนหักพลังป้องกันของ target
     * @return 0 ถ้า canTarget(target) เป็น false; ไม่เช่นนั้นคือ target.takeDamage(power)
     */
    protected int hit(Character target, int power) {
        if (!canTarget(target)) {
            return 0;
        }
        return target.takeDamage(power);
    }

    /**
     * อธิบายตัวละครนี้ในหนึ่งบรรทัด
     *
     * @return "NAME (CLASS) HP h ATK a DEF d [ACCESSORIES]" โดย CLASS คือชื่อคลาสจริง
     *         และ ACCESSORIES คือ accessory ที่สวม เรียงตามลำดับที่สวม คั่นด้วย ", "
     */
    @Override
    public String toString() {
        return name + " (" + getClass().getSimpleName() + ") HP " + hp
                + " ATK " + getAttack() + " DEF " + getDefense()
                + " " + accessories;
    }
}
