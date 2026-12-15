import java.util.ArrayList;
import java.util.List;

/**
 * Shared part of all characters: name, HP, base stats, worn accessories,
 * stat calculation and taking damage. A new job only needs to extend this
 * class and add its own way of attacking.
 */
public abstract class BaseCharacter implements Character {
    private final String name;
    private final int baseAttack;
    private final int baseDefense;
    private int hp;
    private final List<Accessory> accessories = new ArrayList<>();

    /**
     * Creates a character who wears no accessories.
     * requires: name is not null, hp > 0, baseAttack >= 0, baseDefense >= 0
     *
     * @param name        the name of the character
     * @param hp          starting HP
     * @param baseAttack  attack power without accessories
     * @param baseDefense defense power without accessories
     */
    protected BaseCharacter(String name, int hp, int baseAttack, int baseDefense) {
        this.name = name;
        this.hp = hp;
        this.baseAttack = baseAttack;
        this.baseDefense = baseDefense;
    }

    /**
     * Gets the name given at construction.
     *
     * @return the name of this character
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Gets the current HP.
     *
     * @return current HP, between 0 and the starting HP, inclusive
     */
    @Override
    public int getHp() {
        return hp;
    }

    /**
     * Gets the attack power including accessories.
     *
     * @return baseAttack plus getAttackBonus() of every worn AttackAccessory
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
     * Gets the defense power including accessories.
     *
     * @return baseDefense plus getDefenseBonus() of every worn DefenseAccessory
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
     * Takes a hit.
     * requires: amount &gt;= 0
     * effects: HP decreases by the returned value
     *
     * @param amount power of the hit before defense is applied
     * @return 0 if already dead; otherwise max(1, amount - getDefense()),
     *         capped at the HP before the hit
     */
    @Override
    public int takeDamage(int amount) {
        if (!isAlive()) {
            return 0;
        }
        int damage = Math.max(1, amount - getDefense());
        damage = Math.min(damage, hp);   // HP never goes below 0
        hp -= damage;
        return damage;
    }

    /**
     * Wears an accessory.
     * effects: accessory is added only if the result is true
     *
     * @param accessory the accessory to wear
     * @return false if accessory is null, MAX_ACCESSORIES are already
     *         worn, or this very object is already worn; true otherwise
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
     * Tells whether this character can strike the target right now.
     * Used by every kind of attack so the check is written only once.
     * requires: target is not null
     *
     * @param target the intended target
     * @return true iff both this character and target are alive
     */
    protected boolean canTarget(Character target) {
        return isAlive() && target.isAlive();
    }

    /**
     * Sends a hit of the given power to the target.
     * Used by every kind of attack so the check is written only once.
     * requires: target is not null, power >= 0
     * effects: HP of target decreases by the returned value
     *
     * @param target the character to hit
     * @param power  power of the hit before the target's defense
     * @return 0 if canTarget(target) is false; otherwise target.takeDamage(power)
     */
    protected int hit(Character target, int power) {
        if (!canTarget(target)) {
            return 0;
        }
        return target.takeDamage(power);
    }

    /**
     * Describes this character in one line.
     *
     * @return "NAME (CLASS) HP h ATK a DEF d [ACCESSORIES]" where CLASS is
     *         the simple class name and ACCESSORIES is the worn accessories
     *         in the order they were worn, separated by ", "
     */
    @Override
    public String toString() {
        return name + " (" + getClass().getSimpleName() + ") HP " + hp
                + " ATK " + getAttack() + " DEF " + getDefense()
                + " " + accessories;
    }
}
