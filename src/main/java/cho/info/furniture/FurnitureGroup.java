package cho.info.furniture;

import lombok.Getter;

import java.awt.*;
import java.awt.geom.GeneralPath;
import java.util.ArrayList;
import java.util.List;

public class FurnitureGroup extends Furniture {

    @Getter
    private List<Furniture> FGroup = new ArrayList<>();

    protected FurnitureGroup() {
        super(0, 0, Color.BLACK, 0, 0);
    }

    public void append(Furniture furniture) {
        FGroup.add(furniture);
    }

    public void remove(Furniture furniture) {
        FGroup.remove(furniture);
    }

    @Override
    protected Shape createShape() {
        GeneralPath mGroup = new GeneralPath();
        FGroup.forEach(furniture -> {
            mGroup.append(furniture.getShape(), false);
        });

        return mGroup;
    }

    @Override
    protected Shape transform(Shape shape) {
        // Todo relativ zu den kordinaten der furiture group xpos from this + xpos furtiture oder hatl auch y
        return null;
    }
}
