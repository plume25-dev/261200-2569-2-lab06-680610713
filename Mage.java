public interface Mage extends Character {

    int SPELL_COST = 10;

    int getMp();

    int castSpell(Character target);
}
