/** Moves up and down. */
public class Type_A_GameObject extends GameObject {
    public Type_A_GameObject(int x, int y) {
        super(x, y, 158, 139, Direction.DOWN, new BounceMovement());
    }

    @Override
    public boolean allows(int d) {
        return d == Direction.UP || d == Direction.DOWN;
    }

    @Override
    public String getImageName() {
        return getDirection() == Direction.UP ? "Type_A_Up" : "Type_A_Down";
    }
}
