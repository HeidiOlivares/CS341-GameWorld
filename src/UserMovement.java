/** Follows the arrow keys, ignoring directions the object is not allowed to take. */
public class UserMovement implements MovementStrategy {
    private int requested = Direction.NONE;

    public void request(int direction) {
        requested = direction;
    }

    /** Stops only if the released key is the one currently being followed. */
    public void cancel(int direction) {
        if (requested == direction) {
            requested = Direction.NONE;
        }
    }

    @Override
    public int nextDirection(GameObject o, int w, int h) {
        return o.allows(requested) ? requested : Direction.NONE;
    }
}
