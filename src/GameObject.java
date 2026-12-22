/** MODEL: state and behavior shared by every GameObject. Contains no drawing code. */
public abstract class GameObject {
    private int x;
    private int y;
    private final int width;
    private final int height;
    private final int velocity = 4;
    private int direction;
    private final MovementStrategy autonomous;
    private final UserMovement user = new UserMovement();
    private MovementStrategy strategy;

    protected GameObject(int x, int y, int width, int height, int direction, MovementStrategy autonomous) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.direction = direction;
        this.autonomous = autonomous;
        this.strategy = autonomous;
    }

    /** Which directions this type is allowed to travel. */
    public abstract boolean allows(int direction);

    /** Name of the image that matches the current state, e.g. "Type_A_Up". */
    public abstract String getImageName();

    public void select() {
        user.request(Direction.NONE);
        strategy = user;
    }

    public void release() {
        strategy = autonomous;
    }

    public void steer(int requested) {
        user.request(requested);
    }

    public void stopSteering(int released) {
        user.cancel(released);
    }

    /** Advances one frame, staying inside a canvas of the given size. */
    public void move(int canvasWidth, int canvasHeight) {
        int next = strategy.nextDirection(this, canvasWidth, canvasHeight);
        if (next != Direction.NONE) {
            direction = next;
            int dx = next == Direction.LEFT ? -velocity : next == Direction.RIGHT ? velocity : 0;
            int dy = next == Direction.UP ? -velocity : next == Direction.DOWN ? velocity : 0;
            x = clamp(x + dx, canvasWidth - width);
            y = clamp(y + dy, canvasHeight - height);
        }
    }

    /** True if the object is already against the wall in that direction. */
    public boolean isBlocked(int towards, int canvasWidth, int canvasHeight) {
        return (towards == Direction.UP && y <= 0)
                || (towards == Direction.LEFT && x <= 0)
                || (towards == Direction.DOWN && y >= canvasHeight - height)
                || (towards == Direction.RIGHT && x >= canvasWidth - width);
    }

    private static int clamp(int value, int max) {
        return Math.max(0, Math.min(value, max));
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public int getDirection() { return direction; }
}
