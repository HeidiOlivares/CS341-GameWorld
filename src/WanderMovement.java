import java.util.Random;

/** Wanders in all four directions, turning periodically or on reaching a wall. */
public class WanderMovement implements MovementStrategy {
    private static final int FRAMES_PER_TURN = 40;
    private static final int[] CHOICES = {Direction.UP, Direction.LEFT, Direction.DOWN, Direction.RIGHT};

    private final Random random;
    private int frames;

    public WanderMovement(Random random) {
        this.random = random;
    }

    @Override
    public int nextDirection(GameObject o, int w, int h) {
        int d = o.getDirection();
        frames++;
        if (frames >= FRAMES_PER_TURN || o.isBlocked(d, w, h)) {
            frames = 0;
            do {
                d = CHOICES[random.nextInt(CHOICES.length)];
            } while (o.isBlocked(d, w, h));
        }
        return d;
    }
}
