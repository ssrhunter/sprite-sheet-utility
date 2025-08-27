package com.indycazador.spritesheetutility;

//{ "name": "Climb", "from": 0, "to": 3, "direction": "forward", "color": "#000000ff" }

public class UnrealFrameTag{
    public String name;
    public int from;
    public int to;
    public String direction = "forward";
    public String color = "#000000ff";

    public UnrealFrameTag(String newName, int newFrom, int newTo){
        this.name = newName;
        this.from = newFrom;
        this.to = newTo;
    }    

    public String getName(){
        return name;
    }

    public int getFrom(){
        return from;
    }

    public int getTo(){
        return to;
    }

    public String getDirection(){
        return direction;
    }

    public String getColor(){
        return color;
    }
}