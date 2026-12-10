public class BlackMage extends BaseCharacter implements Mage {
    private int mp = 40;

    public BlackMage(String name) {
        super(name, 70, 20, 5);
    }

    @Override
    public int getMp() {
        return mp;
    }

    @Override
    public int castSpell(Character target) {
        if (mp < SPELL_COST || !canTarget(target)) {
            return 0;
        }
        mp -= SPELL_COST;
        return hit(target, getAttack() * 2);
    }

    @Override
    public String toString() {
        return super.toString() + " MP " + mp;
    }
}
