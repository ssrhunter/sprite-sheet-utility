package com.indycazador.spritesheetutility;

public class MCSingleFrameDefinition {
    private String name;
    private String index;
    private String animName;
    private String compName;
    private String facingDeg;

    public String getName(){
        return name;
    }

    public String getIndex(){
        return index;
    }

    public String getAnimName(){
        return animName;
    }

    public String getCompName(){
        return compName;
    }

    public String getFacingDeg(){
        return facingDeg;
    }

    public void setName(String newName){
        this.name = newName;
    }

    public void getIndex(String newIndex){
        this.index = newIndex;
    }

    public void getAnimName(String newAnimName){
        this.animName = newAnimName;
    }

    public void getCompName(String newCompName){
        this.compName = newCompName;
    }

    public void getFacingDeg(String newFacingDeg){
        this.facingDeg = newFacingDeg;
    }

}