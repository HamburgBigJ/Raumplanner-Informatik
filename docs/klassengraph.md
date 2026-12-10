# Klassengraph des Raumplaners

```mermaid
classDiagram
    direction TB
    class Main {
        +Window mainWindow$
        +main(String[] args)$ void
    }
    class GraphicObject {
        <<abstract>>
        -Window window
        -Color color
        -int xPos
        -int yPos
        -int width
        -int depth
        -int rotation
        -boolean isVisible
        -String key
        #createShape()* Shape
        +getShape() Shape
        #transform(Shape) Shape
        +draw() void
        +erase() void
        +show() void
        +hide() void
        +reDraw() void
        +setPos(int, int) void
        +convertSelfToFurniture() Furniture
    }
    class Furniture {
        <<abstract>>
        -int width
        -int depth
        -double scale
        -boolean visible
        +rotateTo(int) void
        +rotateBy(int) void
        +scaleBy(double) void
        +moveHorizontally(int) void
        +moveVertically(int) void
        +changeColor(Color) void
    }
    class Window {
        -Map graphicObject
        -Map shapes
        -BackgroundType bType
        +append(String, Class) void
        +remove(String) void
        +getObjectInstance(String) GraphicObject
        +draw() void
        +reDrawOBJ() void
        +canvasDraw(String, Color, Shape) void
        +canvasRemove(String) void
        -redraw() void
    }
    class DrawingPanel {
        <<inner>>
        #paintComponent(Graphics) void
    }
    class ColoredShape {
        <<record>>
        +shape() Shape
        +color() Color
    }
    class Chair
    class Table
    class Piano
    class Cabinet
    class WashingMachine
    class WallCabinet {
        -List~Cabinet~ cabinets
        +setCabinets(int) void
        +resizeWidth(int) void
        +resizeDepth(int) void
    }
    class FurnitureGroup {
        -List~Furniture~ FGroup
        +append(Furniture) void
        +remove(Furniture) void
        #transform(Shape) Shape
    }
    class BackgroundType {
        <<enumeration>>
        RASTER
        KREUZE
    }
    class BackTypeToObj {
        +getObject(BackgroundType)$ GraphicObject
    }
    class RasterBack {
        -int distance
        +getInstance()$ RasterBack
        +setDistance(int) void
    }
    class KreuzeBack {
        +getInstance()$ KreuzeBack
    }
    class ModEntryPoint {
        +onInitialize()$ void
    }
    class MainMixin
    class WindowMixin
    class FurnitureMixin
    class JPanel {
        <<Swing>>
    }

    GraphicObject <|-- Furniture
    GraphicObject <|-- RasterBack
    GraphicObject <|-- KreuzeBack
    Furniture <|-- Chair
    Furniture <|-- Table
    Furniture <|-- Piano
    Furniture <|-- Cabinet
    Furniture <|-- WallCabinet
    Furniture <|-- WashingMachine
    Furniture <|-- FurnitureGroup
    WallCabinet "1" *-- "0..*" Cabinet : erzeugt
    FurnitureGroup "1" o-- "0..*" Furniture : gruppiert
    Main --> Window : mainWindow
    Main ..> Piano : Demo
    Window "1" o-- "0..*" GraphicObject : verwaltet nach Key
    GraphicObject --> Window : zeichnet auf
    Window *-- DrawingPanel
    JPanel <|-- DrawingPanel
    Window "1" *-- "0..*" ColoredShape : Zeichencache
    Window --> BackgroundType
    Window ..> BackTypeToObj
    BackTypeToObj ..> BackgroundType
    BackTypeToObj ..> RasterBack : Singleton
    BackTypeToObj ..> KreuzeBack : Singleton
    MainMixin ..> Main : Inject main HEAD
    MainMixin ..> ModEntryPoint : initialisiert
    WindowMixin ..> Window : Replace draw
    WindowMixin ..> GraphicObject : setzt Schwarz
    WindowMixin ..> BackTypeToObj : zeichnet Hintergrund
    FurnitureMixin ..> Furniture : Replace scaleBy
```
