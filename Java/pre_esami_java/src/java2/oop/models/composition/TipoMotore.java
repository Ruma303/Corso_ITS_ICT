package java2.oop.models.composition;

public enum TipoMotore {
    Diesel,
    Gasoline,
    Hybrid,
    Electric;

    @Override
    public String toString() {
        return "[" + getClass().getSimpleName() + "] -> "  + this.name();
    }
}