import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** MODEL: owns the GameObjects and tracks which one is selected. */
public class GameWorld {
    private final List<GameObject> objects = new ArrayList<>();
    private int selected = 0;

    public void add(GameObject object) {
        objects.add(object);
        if (objects.size() == 1) {
            object.select();
        }
    }

    public void selectNext() {
        if (objects.isEmpty()) {
            return;
        }
        getSelected().release();
        selected = (selected + 1) % objects.size();
        getSelected().select();
    }

    public GameObject getSelected() {
        return objects.isEmpty() ? null : objects.get(selected);
    }

    public List<GameObject> getObjects() {
        return Collections.unmodifiableList(objects);
    }

    public void update(int width, int height) {
        for (GameObject o : objects) {
            o.move(width, height);
        }
    }
}
