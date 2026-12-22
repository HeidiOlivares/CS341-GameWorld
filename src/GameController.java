import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.Timer;

/** CONTROLLER: turns key presses and timer ticks into model updates. */
public class GameController extends KeyAdapter implements ActionListener {
    private final GameWorld world;
    private final Canvas canvas;

    public GameController(GameWorld world, Canvas canvas) {
        this.world = world;
        this.canvas = canvas;
    }

    public void start() {
        canvas.setFocusable(true);
        canvas.setFocusTraversalKeysEnabled(false); // lets the canvas receive TAB
        canvas.addKeyListener(this);
        canvas.requestFocusInWindow();
        new Timer(25, this).start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        world.update(canvas.getWidth(), canvas.getHeight());
        canvas.repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_TAB) {
            world.selectNext();
        } else if (world.getSelected() != null) {
            world.getSelected().steer(toDirection(e.getKeyCode()));
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int released = toDirection(e.getKeyCode());
        if (released != Direction.NONE && world.getSelected() != null) {
            world.getSelected().stopSteering(released);
        }
    }

    static int toDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP: return Direction.UP;
            case KeyEvent.VK_DOWN: return Direction.DOWN;
            case KeyEvent.VK_LEFT: return Direction.LEFT;
            case KeyEvent.VK_RIGHT: return Direction.RIGHT;
            default: return Direction.NONE;
        }
    }
}
