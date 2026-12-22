import java.util.Random;

/** Moves up, down, left and right. */
public class Type_B_GameObject extends GameObject {
    public Type_B_GameObject(int x, int y, Random random) {
        super(x, y, 160, 160, Direction.RIGHT, new WanderMovement(random));
    }

    @Override
    public boolean allows(int d) {
        return d != Direction.NONE;
    }

    // The provided Left/Right files point the opposite way from their names.
    @Override
    public String getImageName() {
        switch (getDirection()) {
            case Direction.UP: return "Type_B__Up"; // provided file has two underscores
            case Direction.DOWN: return "Type_B_Down";
            case Direction.LEFT: return "Type_B_Right";
            default: return "Type_B_Left";
        }
    }
}
