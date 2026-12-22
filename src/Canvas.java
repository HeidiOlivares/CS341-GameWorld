import java.awt.Color;
import java.awt.Graphics;
import java.util.HashMap;
import java.util.Map;
import javax.swing.ImageIcon;
import javax.swing.JComponent;

/** VIEW: draws the world. Reads the model and never changes it. */
public class Canvas extends JComponent {
    private static final long serialVersionUID = 1L;

    private final transient GameWorld world;
    private final transient Map<String, ImageIcon> images = new HashMap<>();

    public Canvas(GameWorld world) {
        this.world = world;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (GameObject o : world.getObjects()) {
            images.computeIfAbsent(o.getImageName(), n -> new ImageIcon("images/" + n + ".png"))
                    .paintIcon(this, g, o.getX(), o.getY());
        }
        GameObject s = world.getSelected();
        if (s != null) {
            g.setColor(Color.RED);
            g.drawRect(s.getX(), s.getY(), s.getWidth() - 1, s.getHeight() - 1);
        }
    }
}
