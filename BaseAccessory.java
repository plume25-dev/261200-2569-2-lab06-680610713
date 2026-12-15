/** Shared part of all accessories: the name. */
public abstract class BaseAccessory implements Accessory {
    private final String name;

    /**
     * Creates an accessory with the given name.
     * requires: name is not null
     *
     * @param name the name of the accessory
     */
    protected BaseAccessory(String name) {
        this.name = name;
    }

    /**
     * Gets the name of this accessory.
     *
     * @return the name given at construction
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Describes this accessory.
     *
     * @return the same text as getName()
     */
    @Override
    public String toString() {
        return name;
    }
}
