import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** Builds the model, view and controller and opens the window. */
public class MyMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameWorld world = new GameWorld();
            world.add(GameObjectFactory.create(GameObjectFactory.Type.A, 500, 20));
            world.add(GameObjectFactory.create(GameObjectFactory.Type.B, 40, 190));
            world.add(GameObjectFactory.create(GameObjectFactory.Type.C, 300, 380));
            world.add(GameObjectFactory.create(GameObjectFactory.Type.D, 520, 580));

            Canvas canvas = new Canvas(world);
            JFrame frame = new JFrame("Game World");
            frame.setSize(800, 800);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(canvas);
            frame.setVisible(true);
            new GameController(world, canvas).start();
        });
    }
}
