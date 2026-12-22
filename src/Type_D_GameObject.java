/** Moves only under user control, in all four directions. */
public class Type_D_GameObject extends GameObject {
    public Type_D_GameObject(int x, int y) {
        super(x, y, 158, 160, Direction.UP, new StationaryMovement());
    }

    @Override
    public boolean allows(int d) {
        return d != Direction.NONE;
    }

    // The provided Left/Right files point the opposite way from their names.
    @Override
    public String getImageName() {
        switch (getDirection()) {
            case Direction.DOWN: return "Type_D_Down";
            case Direction.LEFT: return "Type_D_Right";
            case Direction.RIGHT: return "Type_D_Left";
            default: return "Type_D_Up";
        }
    }
}
