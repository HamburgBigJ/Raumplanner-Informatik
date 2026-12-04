package cho.info;

import cho.info.backrounds.BackgroundType;
import cho.info.furniture.Chair;
import cho.info.furniture.Furniture;
import cho.info.furniture.Piano;
import cho.info.furniture.WallCabinet;
import cho.info.rendering.Window;

import java.awt.*;

public class Main {

    public static Window mainWindow;

    public static void main(String[] args) {
        mainWindow = new Window("Main Window", 600, 500, Color.WHITE, BackgroundType.RASTER);
        mainWindow.setVisible(true);
        mainWindow.append("piano1", Piano.class);
        mainWindow.draw();

        mainWindow.getObjectInstance("piano1").convertSelfToFurniture().moveHorizontally(-100);
        mainWindow.getObjectInstance("piano1").reDraw();
        //piano.moveHorizontally(20000);
    }
}
