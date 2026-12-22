/** Stays put. Used by Type D, which only moves under user control. */
public class StationaryMovement implements MovementStrategy {
    @Override
    public int nextDirection(GameObject o, int w, int h) {
        return Direction.NONE;
    }
}
