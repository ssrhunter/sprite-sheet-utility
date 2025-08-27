package com.indycazador.spritesheetutility;

import com.indycazador.spritesheetutility.MCSingleFrameDefinition;

public class MCFramesDefinition {

    private MCSingleFrameDefinition[] frames;

    public MCSingleFrameDefinition[] getFrames(){
        return frames;
    }

    public void setFrames(MCSingleFrameDefinition[] newFrames){
        this.frames = newFrames;
    }

    @Override
    public String toString(){

        StringBuilder sb = new StringBuilder();

        if(frames.length > 0){
            for(int count = 0; count < frames.length; count++){
                // private String name;
                // private String index;
                // private String animName;
                // private String compName;
                // private String facingDeg;
                MCSingleFrameDefinition currentFrame = frames[count];

                sb.append("-= Animation Frame =-\n");
                sb.append("name: " + currentFrame.getName() + "\n");
                sb.append("index: " + currentFrame.getIndex() + "\n");
                sb.append("animName: " + currentFrame.getAnimName() + "\n");
                sb.append("compName: " + currentFrame.getCompName() + "\n");
                sb.append("facingDeg: " + currentFrame.getFacingDeg() + "\n");

            }

        }

        return sb.toString();

    }

}