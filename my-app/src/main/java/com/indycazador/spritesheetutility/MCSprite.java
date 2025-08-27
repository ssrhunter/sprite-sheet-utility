package com.indycazador.spritesheetutility;

public class MCSprite {
    private String spriteName;
    private boolean rotate;
    private int x, y;
    private int sizeX, sizeY;
    private int originX, originY;
    private int offsetX, offsetY;
    private int index;

    private double pivotX = 0.5;
    private double pivotY = 0.5;

    @Override
    public String toString(){

        StringBuilder sb = new StringBuilder();

        sb.append("-= Sprite Definition =-\n");
        sb.append("spriteName: " + spriteName + "\n");        

        return sb.toString();

    }

    public String getSpriteName(){
        return this.spriteName;
    }

    public void setSpriteName(String newSpriteName){
        this.spriteName = newSpriteName;
    }

    public boolean getRotate(){
        return this.rotate;
    }

    public void setRotate(boolean newRotate){
        this.rotate = newRotate;
    }

    public int getX(){
        return this.x;
    }

    public void setX(int newX){
        this.x = newX;
    }

    public int getY(){
        return this.y;
    }

    public void setY(int newY){
        this.y = newY;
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

    public int getOriginX(){
        return this.originX;
    }

    public void setOriginX(int newOriginX){
        this.originX = newOriginX;
    }

    public int getOriginY(){
        return this.originY;
    }

    public void setOriginY(int newOriginY){
        this.originY = newOriginY;
    }

    public int getOffsetX(){
        return this.offsetX;
    }

    public void setOffsetX(int newOffsetX){
        this.offsetX = newOffsetX;
    }

    public int getOffsetY(){
        return this.offsetY;
    }

    public void setOffsetY(int newOffsetY){
        this.offsetY = newOffsetY;
    }

    public int getIndex(){
        return this.index;
    }

    public void setIndex(int newIndex){
        this.index = newIndex;
    }

    public double getPivotX(){
        return this.pivotX;
    }

    public void setPivotX(double newPivotX){
        this.pivotX = newPivotX;
    }

    public double getPivotY(){
        return this.pivotY;
    }

    public void setPivotY(double newPivotY){
        this.pivotY = newPivotY;
    }
}