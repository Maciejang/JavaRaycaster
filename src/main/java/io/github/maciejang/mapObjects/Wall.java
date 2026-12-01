package io.github.maciejang.mapObjects;

import java.awt.*;

public class Wall extends MapObject{
    private int visualHeight = 60;

    public Wall() {

    }

    public Wall(float x, float y, float width, float height, int visualHeight){
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.visualHeight = visualHeight;
    }



    public int getVisualHeight() {
        return visualHeight;
    }

    public void setVisualHeight(int visualHeight) {
        this.visualHeight = visualHeight;
    }
}
