package io.github.maciejang.entities;

import io.github.maciejang.managers.KeyboardManager;

import java.awt.*;

public class Player extends EntityLiving{
    private double FOV = 60;

    public void userInput(){
        double rot = getRotation();

        if(KeyboardManager.inputUsed("w")){
            setX((float) (getX() + speed * Math.cos(rot)));
            setY((float) (getY() + speed * Math.sin(rot)));
        }
        if(KeyboardManager.inputUsed("s")){
            setX((float) (getX() - speed * Math.cos(rot)));
            setY((float) (getY() - speed * Math.sin(rot)));
        }

        if(KeyboardManager.inputUsed("a")){
            setX((float) (getX() + speed * Math.sin(rot)));
            setY((float) (getY() - speed * Math.cos(rot)));
        }
        if(KeyboardManager.inputUsed("d")){
            setX((float) (getX() - speed * Math.sin(rot)));
            setY((float) (getY() + speed * Math.cos(rot)));
        }

        if(KeyboardManager.inputUsed("arrowLeft")){
            setRotation(getRotation() - 0.05);
        } else if (KeyboardManager.inputUsed("arrowRight")) {
            setRotation(getRotation() + 0.05);
        }
    }



    @Override
    public void render(Graphics2D g2d) {

    }

    public double getFOV() {
        return FOV;
    }

    public double getFOVRad(){
        return Math.toRadians(FOV);
    }

    public void setFOV(double FOV) {
        this.FOV = FOV;
    }
}
