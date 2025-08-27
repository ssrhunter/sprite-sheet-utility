package com.indycazador.spritesheetutility;

public class UnrealFrameData {
    
    public Frame frame;
    public Pivot pivot;
    public boolean rotated;
    public boolean trimmed;
    public SpriteSourceSize spriteSourceSize;
    public SourceSize sourceSize;
    public int duration;

    public UnrealFrameData(){
        this.frame = new Frame();
        this.pivot = new Pivot();
        this.pivot.x = 0.5;
        this.pivot.y = 0.5;
        this.spriteSourceSize = new SpriteSourceSize();
        this.sourceSize = new SourceSize();
    }

    public static class Frame {
        public int x, y, w, h;        
    }

    public static class Pivot {
        public double x, y;        
    }

    public static class SpriteSourceSize{
        public int x, y, w, h;        
    }

    public static class SourceSize{
        public int w, h;
    }
}