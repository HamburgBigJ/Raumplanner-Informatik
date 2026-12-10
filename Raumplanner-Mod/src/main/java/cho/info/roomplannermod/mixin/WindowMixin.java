package cho.info.roomplannermod.mixin;

import cho.info.GraphicObject;
import cho.info.backrounds.BackTypeToObj;
import cho.info.rendering.Window;
import info.cho.universalMixin.api.Mixin;
import info.cho.universalMixin.api.Replace;
import info.cho.universalMixin.api.Shadow;
import cho.info.backrounds.BackgroundType;

import java.awt.*;

@Mixin(target = "cho.info.rendering.Window")
public class WindowMixin {


    @Shadow
    private BackgroundType bType;

    @Replace(method = "draw")
    public void drawReplace() {
        Window window = (Window) (Object) this;
        GraphicObject background = BackTypeToObj.getObject(bType);
        background.setWindow(window);
        background.draw();
        for (GraphicObject graphicObject : window.getGraphicObject().values()) {
            graphicObject.setColor(Color.BLACK);
            graphicObject.setWindow(window);
            graphicObject.show();
        }
    }

}
