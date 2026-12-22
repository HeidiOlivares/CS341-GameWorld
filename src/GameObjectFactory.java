import java.util.Random;

/** FACTORY pattern: the one place that knows the concrete GameObject classes. */
public final class GameObjectFactory {
    public enum Type { A, B, C, D }

    private GameObjectFactory() { }

    public static GameObject create(Type type, int x, int y) {
        switch (type) {
            case A: return new Type_A_GameObject(x, y);
            case B: return new Type_B_GameObject(x, y, new Random());
            case C: return new Type_C_GameObject(x, y);
            case D: return new Type_D_GameObject(x, y);
            default: throw new IllegalArgumentException("Unknown type: " + type);
        }
    }
}
