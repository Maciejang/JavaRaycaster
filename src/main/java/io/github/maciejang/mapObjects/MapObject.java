package io.github.maciejang.mapObjects;

import java.awt.*;

public abstract class MapObject {
    protected float width = 50,height = 50;
    protected float x=0,y=0;
    protected Color color = new Color(0,0,255);
    protected int textureID = 0;

    public float getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public float getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public float getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getTextureID(){
        return textureID;
    }

    public void setTextureID(){
        this.textureID = textureID;
    }
}
