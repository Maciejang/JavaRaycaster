package io.github.maciejang.rendering;

import io.github.maciejang.entities.Player;
import io.github.maciejang.game.GameState;
import io.github.maciejang.managers.TextureManager;
import io.github.maciejang.mapObjects.MapObject;
import io.github.maciejang.mapObjects.Wall;
import org.w3c.dom.Text;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

public class Renderer {

    private final int MAX_DISTANCE = 1000;
    private final double STEP = 2.0;
    private final int LINE_WIDTH = 10;

    private void addParams(MapObject o, HashMap<String,Double> map){
        if(o instanceof Wall){
            Wall w = (Wall) o;
            map.put("visualHeight", (double) w.getVisualHeight());
        }else{
            map.put("null",0.0);
        }
    }

    private Color shadeRay(Color clr, double distance) {
        double factor = Math.max(0.0, 1.0 - (distance / (MAX_DISTANCE )));
        int r = (int) (clr.getRed() * factor);
        int g = (int) (clr.getGreen() * factor);
        int b = (int) (clr.getBlue() * factor);
        return new Color(Math.min(255, r), Math.min(255, g), Math.min(255, b));
    }
    public void render(Graphics2D g2d, GameState gameState, int screenWidth, int screenHeight){

        Player player = gameState.getPlayer();
        int[] groundSky = gameState.getGroundSkyID();

        g2d.setColor(new Color(0,170,255));
        g2d.fillRect(0,0,screenWidth,screenHeight);
        g2d.setColor(Color.darkGray);
        g2d.fillRect(0,screenHeight-(screenHeight/2),screenWidth,screenHeight/2);


        int hitCount = 0;
        int hitStreak = 0;

        boolean hitC = false;
        HashMap<String,Double> params = new HashMap<>();
        for(int i=0; i < screenWidth;i+=LINE_WIDTH){
            double rayAngle = (player.getRotation() - (player.getFOVRad()/2) + ((double)i/(screenWidth)) * player.getFOVRad());

            double distance = 0;
            boolean hit = false;
            Color hitColor = Color.black;


            g2d.setColor(Color.WHITE);

            hitStreak++;

            while(!hit && distance < MAX_DISTANCE){
                distance += STEP;
                int rayX = (int) (player.getX() + distance * Math.cos(rayAngle));
                int rayY = (int) (player.getY() + distance * Math.sin(rayAngle));

                for(MapObject w : gameState.getMapObjects()){

                    if(w.getX() <= rayX && rayX <= w.getX() + w.getWidth() &&
                            w.getY() <= rayY && rayY <= w.getY() + w.getHeight()) {
                        hit = true;

                        hitColor = shadeRay(w.getColor(),distance);

                        addParams(w,params);
                        params.put("distance", distance);
                        params.put("rayAngle", rayAngle);
                        params.put("screenWidth", (double) screenWidth);
                        params.put("screenHeight", (double) screenHeight);
                        params.put("i", (double) i);


                        break;
                    }
                }

            }



            if(hit){
                hitStreak++;
                renderLine(g2d,params,player,hitColor, hitStreak);
                hitCount++;
            }else{
                hitStreak = 0;
            }
        }

        g2d.drawString("Lines per render: " + hitCount, 20,20);


    }
    
    private void renderLine(Graphics2D g2d,HashMap<String,Double> params, Player player, Color hitColor, int hitStreak){
        int visualHeight = params.getOrDefault("visualHeight", 10.0).intValue();
        double distance = params.getOrDefault("distance", 10.0);
        double rayAngle = params.getOrDefault("rayAngle",10.0);
        int screenWidth = params.getOrDefault("screenWidth",10.0).intValue();
        int screenHeight = params.getOrDefault("screenHeight", 10.0).intValue();
        int i = params.getOrDefault("i", 10.0).intValue();
        int textureID = 1;

        BufferedImage texture = TextureManager.getTexture(textureID);

        double correctedDistance = distance * Math.cos(rayAngle-player.getRotation());
        if (correctedDistance < 1) correctedDistance = 1;

        double projPlaneDist = (screenWidth/2.0) / Math.tan(player.getFOVRad()/2.0);
        int wallHeight = (int) (visualHeight * projPlaneDist / correctedDistance);
        int endY =  ((screenHeight / 2) - (wallHeight / 2));



        g2d.setColor(hitColor);

        int index = 0;
        while(hitStreak > 31){
            hitStreak -= 32;
        }
        int currentHeight = wallHeight;
        int[] pixelColumn = TextureManager.get2DPixelColumn(texture,hitStreak);
        while(currentHeight > 0){
            if(index >= pixelColumn.length ){
                index = 0;
            }
            currentHeight -= LINE_WIDTH;

            g2d.setColor(new Color(pixelColumn[index]));
            g2d.fillRect(i,endY+currentHeight,LINE_WIDTH,LINE_WIDTH);
            index++;
        }

        g2d.setColor(Color.WHITE);
    }
}
