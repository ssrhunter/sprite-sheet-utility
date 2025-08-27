package com.indycazador.spritesheetutility;

import java.util.ArrayList;

import com.indycazador.spritesheetutility.UnrealMetaLayers;
import com.indycazador.spritesheetutility.UnrealMetaSlices;

public class UnrealMetaData{
    //public String app = "https://www.aseprite.org/";
    public String app = "SpriteSheetUtility";
    public String version = "1.0.0-x64";
    public String image = "imageName.png";
    public String format = "RGBA8888";
    public Size size = new Size();
    public int scale = 1;
    public ArrayList<UnrealFrameTag> frameTags = new ArrayList<>(); 
    public ArrayList<UnrealMetaLayers> layers = new ArrayList<>();
    public ArrayList<UnrealMetaSlices> slices = new ArrayList<>();

    public UnrealMetaData(){        
        layers.add(new UnrealMetaLayers());        
    }

    public class Size{
        public int w;
        public int h;
    }

    public void setImageName(String newImageName){
        this.image = newImageName;
    }

    public void setImageFormat(String newImageFormat){
        this.format = newImageFormat;
    }

}