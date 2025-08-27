package com.indycazador.spritesheetutility;

import java.util.ArrayList;

public class MCSpriteSheetDefinition {
    // file meta data
    private String fileName;
    private int sizeX, sizeY; // size: x, y
    private String colorFormat; // format: string
    private String filter;
    private String repeat; // repeat: none

    private ArrayList<MCSprite> sprites = new ArrayList<>();

    @Override
    public String toString(){

        StringBuilder sb = new StringBuilder();

        sb.append("-= Sprite Sheet Meta Data =-\n");
        sb.append("filename: " + fileName + "\n");
        sb.append("size: " + sizeX + ", " + sizeY + "\n");
        sb.append("colorFormat: " + colorFormat + "\n");
        sb.append("filter: " + filter + "\n");
        sb.append("repeat: " + repeat + "\n");

        for(int i = 0; i < sprites.size(); i++){
            sb.append(sprites.get(i).toString());
        }

        return sb.toString();

    }

    public void addSprite(MCSprite spriteToAdd){
        sprites.add(spriteToAdd);
    }

    public int getSpriteListSize(){
        return sprites.size();
    }

    public MCSprite getSprite(int spriteIndex){
        return sprites.get(spriteIndex);
    }

    public String getFileName(){
        return this.fileName;
    }

    public void setFileName(String newFileName){
        this.fileName = newFileName;
    }

    public int getSizeX(){
        return this.sizeX;
    }

    public void setSizeX(int newSizeX){
        this.sizeX = newSizeX;
    }

    public int getSizeY(){
        return this.sizeY;
    }

    public void setSizeY(int newSizeY){
        this.sizeY = newSizeY;
    }

    public String getColorFormat(){
        return this.colorFormat;
    }

    public void setColorFormat(String newColorFormat){
        this.colorFormat = newColorFormat;
    }

    public String getFilter(){
        return this.filter;
    }

    public void setFilter(String newFilter){
        this.filter = newFilter;
    }

    public String getRepeat(){
        return this.repeat;
    }

    public void setRepeat(String newRepeat){
        this.repeat = newRepeat;
    }

}