/** Travels back and forth, reversing at the walls. */
public class BounceMovement implements MovementStrategy {
    @Override
    public int nextDirection(GameObject o, int w, int h) {
        int d = o.getDirection();
        return o.isBlocked(d, w, h) ? opposite(d) : d;
    }

    private static int opposite(int d) {
        switch (d) {
            case Direction.UP: return Direction.DOWN;
            case Direction.DOWN: return Direction.UP;
            case Direction.LEFT: return Direction.RIGHT;
            default: return Direction.LEFT;
        }
    }
}
