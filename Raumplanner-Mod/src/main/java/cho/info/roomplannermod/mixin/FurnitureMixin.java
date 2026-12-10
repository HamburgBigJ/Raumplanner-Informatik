package cho.info.roomplannermod.mixin;

import cho.info.furniture.Furniture;
import info.cho.universalMixin.api.Inject;
import info.cho.universalMixin.api.Mixin;
import info.cho.universalMixin.api.Replace;
import info.cho.universalMixin.api.Shadow;

@Mixin(target = "cho.info.furniture.Furniture")
public class FurnitureMixin {

    // dass man teoretisch auf die scale variable zugreifen kann
    @Shadow
    private double scale;
    @Shadow
    private int width;
    @Shadow
    private int depth;

    @Replace(method = "scaleBy")
    public void scaleByReplace(double factor) {
        Furniture furniture = (Furniture) (Object) this;
        scale = factor;
        furniture.erase();
        width = (int) (width * scale);
        depth = (int) (depth * scale);
        furniture.draw();
    }


}
