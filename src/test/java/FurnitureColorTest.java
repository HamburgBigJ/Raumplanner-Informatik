import cho.info.backrounds.BackgroundType;
import cho.info.furniture.Piano;
import cho.info.rendering.Window;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Shape;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FurnitureColorTest {
    private final RecordingWindow window = new RecordingWindow();

    // A separate JVM keeps the agent and planner in the same class loader, as in :run.
    public static void main(String[] args) {
        FurnitureColorTest test = new FurnitureColorTest();
        try {
            test.constructorAndColorChangesUseTheRenderedColor();
            test.colorSurvivesRedrawRotationAndScaling();
            System.out.println("Color regression checks with UniversalMixin passed.");
        } finally {
            test.closeWindow();
        }
    }

    @AfterEach
    void closeWindow() {
        for (java.awt.Window frame : java.awt.Window.getWindows()) {
            if (frame instanceof JFrame jFrame && jFrame.getTitle().equals("Color regression")) {
                frame.dispose();
            }
        }
    }

    @Test
    void constructorAndColorChangesUseTheRenderedColor() {
        Piano piano = new Piano();
        piano.setWindow(window);
        piano.setKey("piano");
        piano.draw();
        assertEquals(Color.RED, window.colors.get("piano"));

        piano.setColor(Color.BLACK);
        piano.reDraw();
        assertEquals(Color.BLACK, window.colors.get("piano"));

        piano.changeColor(Color.GREEN);
        assertEquals(Color.GREEN, window.colors.get("piano"));
    }

    @Test
    void colorSurvivesRedrawRotationAndScaling() {
        window.append("piano", Piano.class);
        window.draw();
        Piano piano = (Piano) window.getObjectInstance("piano");
        Color expected = Boolean.getBoolean("roomplanner.test.mod") ? Color.BLACK : Color.RED;
        assertEquals(expected, piano.getColor());
        assertEquals(expected, window.colors.get("piano"));

        piano.moveHorizontally(25);
        piano.reDraw();
        assertEquals(expected, window.colors.get("piano"));
        piano.rotateBy(90);
        assertEquals(expected, window.colors.get("piano"));
        piano.scaleBy(1.5);
        assertEquals(expected, window.colors.get("piano"));
        if (Boolean.getBoolean("roomplanner.test.mod")) {
            assertEquals(1.5, piano.getScale());
        }
        window.reDrawOBJ();
        assertEquals(expected, window.colors.get("piano"));
    }

    private static class RecordingWindow extends Window {
        private final Map<String, Color> colors = new HashMap<>();

        RecordingWindow() {
            super("Color regression", 200, 200, Color.WHITE, BackgroundType.RASTER);
        }

        @Override
        public void canvasDraw(String key, Color color, Shape shape) {
            colors.put(key, color);
            super.canvasDraw(key, color, shape);
        }

        @Override
        public void pause(int milliseconds) {
        }
    }
}
