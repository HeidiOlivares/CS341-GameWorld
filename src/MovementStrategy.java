/** STRATEGY pattern: decides which way a GameObject goes on the next frame. */
public interface MovementStrategy {
    int nextDirection(GameObject object, int canvasWidth, int canvasHeight);
}
