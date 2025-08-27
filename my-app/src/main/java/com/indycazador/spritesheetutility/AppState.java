package com.indycazador.spritesheetutility;

public class AppState {
    private MCSpriteSheetDefinition mcspritesheet = new MCSpriteSheetDefinition();
    private String spriteSheetFilePath;
    private int currentSpriteIndex;

    public MCSpriteSheetDefinition getMCSpriteSheet(){
        return this.mcspritesheet;
    }

    public void setMCSpriteSheet(MCSpriteSheetDefinition newMcspritesheet){

        this.mcspritesheet = newMcspritesheet;

    }

    public String getSpriteSheetFilePath(){
        return this.spriteSheetFilePath;
    }

    public void setSpriteSheetFilePath(String newSpriteSheetFilePath){
        this.spriteSheetFilePath = newSpriteSheetFilePath;
    }
}