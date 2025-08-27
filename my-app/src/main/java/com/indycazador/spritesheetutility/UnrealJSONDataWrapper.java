package com.indycazador.spritesheetutility;

import java.util.Map;
import java.util.LinkedHashMap;

import com.indycazador.spritesheetutility.UnrealFrameWrapper;
import com.indycazador.spritesheetutility.UnrealMetaData;

// should have both the Frames and Meta sections as data fields

public class UnrealJSONDataWrapper{

    public Map<String, UnrealFrameData> frames;
    //public UnrealFrameWrapper frames;
    public UnrealMetaData meta;

    public UnrealJSONDataWrapper(Map<String, UnrealFrameData> newFrames, UnrealMetaData newMeta){
        this.frames = newFrames;
        this.meta = newMeta;
    }

}