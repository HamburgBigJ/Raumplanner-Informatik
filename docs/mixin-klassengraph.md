# Mixins: Klassengraph und Farbkorrektur

```mermaid
classDiagram
    direction LR
    class UniversalMixinAgent {
        <<externe Bibliothek>>
        +premain(String, Instrumentation)$ void
    }
    class MainMixin {
        <<Mixin>>
        +beforeMain()$ void
    }
    class WindowMixin {
        <<Mixin>>
        -BackgroundType bType
        +drawReplace() void
    }
    class FurnitureMixin {
        <<Mixin>>
        -double scale
        -int width
        -int depth
        +scaleByReplace(double) void
    }
    class Main {
        +main(String[])$ void
    }
    class ModEntryPoint {
        +onInitialize()$ void
    }
    class Window {
        -BackgroundType bType
        +draw() void
        +getGraphicObject() Map
        +canvasDraw(String, Color, Shape) void
    }
    class GraphicObject {
        <<abstract>>
        -Color color
        +setColor(Color) void
        +draw() void
        +reDraw() void
    }
    class Furniture {
        <<abstract>>
        -double scale
        -int width
        -int depth
        +scaleBy(double) void
        +changeColor(Color) void
    }
    UniversalMixinAgent ..> MainMixin : entdeckt
    UniversalMixinAgent ..> WindowMixin : entdeckt
    UniversalMixinAgent ..> FurnitureMixin : entdeckt
    MainMixin ..> Main : Inject main HEAD
    MainMixin ..> ModEntryPoint : ruft auf
    WindowMixin ..> Window : Replace draw / Shadow bType
    WindowMixin ..> GraphicObject : setColor BLACK vor show
    FurnitureMixin ..> Furniture : Replace scaleBy / Shadow Felder
    GraphicObject <|-- Furniture
    GraphicObject --> Window : canvasDraw mit gespeicherter Farbe
```