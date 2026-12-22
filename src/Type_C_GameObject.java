/** Moves left and right. */
public class Type_C_GameObject extends GameObject {
    public Type_C_GameObject(int x, int y) {
        super(x, y, 141, 160, Direction.LEFT, new BounceMovement());
    }

    @Override
    public boolean allows(int d) {
        return d == Direction.LEFT || d == Direction.RIGHT;
    }

    // The provided Left/Right files point the opposite way from their names.
    @Override
    public String getImageName() {
        return getDirection() == Direction.RIGHT ? "Type_C_Left" : "Type_C_Right";
    }
}
