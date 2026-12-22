import static org.junit.jupiter.api.Assertions.*;

import java.awt.event.KeyEvent;
import java.io.File;
import java.util.Random;
import org.junit.jupiter.api.Test;

class GameWorldTest {
    private static final int SIZE = 800;

    private static GameWorld world() {
        GameWorld w = new GameWorld();
        w.add(new Type_A_GameObject(100, 100));
        w.add(new Type_C_GameObject(300, 300));
        return w;
    }

    @Test
    void firstSelectedAndTabWraps() {
        GameWorld w = world();
        GameObject first = w.getSelected();
        assertSame(w.getObjects().get(0), first);
        w.selectNext();
        assertSame(w.getObjects().get(1), w.getSelected());
        w.selectNext();
        assertSame(first, w.getSelected());
    }

    @Test
    void userMovementIsRestricted() {
        GameObject a = world().getSelected();
        a.steer(Direction.LEFT);
        a.move(SIZE, SIZE);
        assertEquals(100, a.getX());
        a.steer(Direction.UP);
        a.move(SIZE, SIZE);
        assertEquals(96, a.getY());
        a.stopSteering(Direction.UP);
        a.move(SIZE, SIZE);
        assertEquals(96, a.getY());
    }

    @Test
    void releasedObjectResumesOwnBehavior() {
        GameWorld w = world();
        GameObject a = w.getSelected();
        w.selectNext();
        a.move(SIZE, SIZE);
        assertEquals(104, a.getY());
    }

    @Test
    void bouncesOffWall() {
        GameObject c = new Type_C_GameObject(0, 0);
        c.move(SIZE, SIZE);
        assertEquals(Direction.RIGHT, c.getDirection());
        assertEquals(4, c.getX());
    }

    @Test
    void wandererStaysOnCanvas() {
        GameObject b = new Type_B_GameObject(0, 0, new Random(1));
        for (int i = 0; i < 2000; i++) {
            b.move(SIZE, SIZE);
            assertTrue(b.getX() >= 0 && b.getX() <= SIZE - b.getWidth());
            assertTrue(b.getY() >= 0 && b.getY() <= SIZE - b.getHeight());
        }
    }

    @Test
    void typeDOnlyMovesWhenControlled() {
        GameObject d = new Type_D_GameObject(100, 100);
        d.move(SIZE, SIZE);
        assertEquals(100, d.getX());
        d.select();
        d.steer(Direction.RIGHT);
        d.move(SIZE, SIZE);
        assertEquals(104, d.getX());
    }

    @Test
    void arrowKeysMapCorrectly() {
        assertEquals(Direction.LEFT, GameController.toDirection(KeyEvent.VK_LEFT));
        assertEquals(Direction.RIGHT, GameController.toDirection(KeyEvent.VK_RIGHT));
    }

    @Test
    void everyImageNameHasAFile() {
        for (GameObjectFactory.Type t : GameObjectFactory.Type.values()) {
            GameObject o = GameObjectFactory.create(t, 100, 100);
            o.select();
            for (int d = Direction.UP; d <= Direction.RIGHT; d++) {
                o.steer(d);
                o.move(SIZE, SIZE);
                assertTrue(new File("images/" + o.getImageName() + ".png").exists(), o.getImageName());
            }
        }
    }
}
