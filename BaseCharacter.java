import java.util.ArrayList;
import java.util.List;

public abstract class BaseCharacter implements Character {
    private final String name;
    private final int baseAttack;
    private final int baseDefense;
    private int hp;
    private final List<Accessory> accessories = new ArrayList<>();

    protected BaseCharacter(String name, int hp, int baseAttack, int baseDefense) {
        this.name = name;
        this.hp = hp;
        this.baseAttack = baseAttack;
        this.baseDefense = baseDefense;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getHp() {
        return hp;
    }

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

    @Override
    public int takeDamage(int amount) {
        if (!isAlive()) {
            return 0;
        }
        int damage = Math.max(1, amount - getDefense());
        damage = Math.min(damage, hp);
        hp -= damage;
        return damage;
    }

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

    protected boolean canTarget(Character target) {
        return isAlive() && target.isAlive();
    }

    protected int hit(Character target, int power) {
        if (!canTarget(target)) {
            return 0;
        }
        return target.takeDamage(power);
    }

    @Override
    public String toString() {
        return name + " (" + getClass().getSimpleName() + ") HP " + hp
                + " ATK " + getAttack() + " DEF " + getDefense()
                + " " + accessories;
    }
}
