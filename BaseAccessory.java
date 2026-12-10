public abstract class BaseAccessory implements Accessory {
    private final String name;

    protected BaseAccessory(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
