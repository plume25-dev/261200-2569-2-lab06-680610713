public interface Character {

    int MAX_ACCESSORIES = 2;

    String getName();

    int getHp();

    int getAttack();

    int getDefense();

    int takeDamage(int amount);

    default boolean isAlive() {
        return getHp() > 0;
    }

    boolean equip(Accessory accessory);
}
