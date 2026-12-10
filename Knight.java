public class Knight extends BaseCharacter implements Fighter {

    public Knight(String name) {
        super(name, 120, 30, 15);
    }

    @Override
    public int attack(Character target) {
        return hit(target, getAttack());
    }
}
