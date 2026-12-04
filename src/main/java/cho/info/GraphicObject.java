package cho.info;

import cho.info.furniture.Furniture;
import cho.info.rendering.Window;
import lombok.Data;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;

@Data
public abstract class GraphicObject {

    private Window window;
    private Color color = Color.BLUE;
    private int xPos;
    private int yPos;
    private int depth;
    private int width;
    private int rotation;
    private boolean isVisible = true;
    private String key;

    //public static GraphicObject INSTANCE;

    public GraphicObject(int xPos, int yPos) {
        this.xPos = xPos;
        this.yPos = yPos;
    //    if (INSTANCE == null) INSTANCE = this;
    }

    // TODO: add snapping methodes evry 50 u

    protected abstract Shape createShape();

    public final Shape getShape() {
        Shape shape = createShape();
        return transform(shape);
    }

    protected Shape transform(Shape shape) {
        Rectangle2D bounds = shape.getBounds2D();
        AffineTransform transform = new AffineTransform();
        transform.translate(xPos, yPos);
        transform.rotate(Math.toRadians(rotation), bounds.getCenterX(), bounds.getCenterY());
        return transform.createTransformedShape(shape);
    }

    public void draw() {
        if (isVisible) {
            if (window == null) throw new NullPointerException();
            Window canvas = window;
            canvas.canvasDraw(key, color, getShape());
            canvas.pause(10);
        }
    }

    public void erase() {
        if (isVisible) {
            if (window == null) throw new NullPointerException();
            window.canvasRemove(key);
        }
    }

    public void show() {
        setVisible(true);
        draw();
    }

    public void hide() {
        erase();
        setVisible(false);
    }

    public void reDraw() {
        erase();
        draw();
    }

    public void setPos(int xPos, int yPos) {
        setXPos(xPos);
        setYPos(yPos);
    }


    public Furniture convertSelfToFurniture() {
        return (Furniture) this;
    }

}
