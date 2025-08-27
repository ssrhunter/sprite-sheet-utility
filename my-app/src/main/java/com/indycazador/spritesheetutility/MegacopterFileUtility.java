package com.indycazador.spritesheetutility;

import java.io.*;
import java.nio.file.*;
import java.util.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

public class MegacopterFileUtility{

 
    // Read in Megacopter sprite sheet descriptor text file.
    public MCSpriteSheetDefinition loadMegacopterSpriteSheetDescriptorText(String textFileToLoad){

        ////// Get sprite sheet data from txt file. /////

        Path filePath = Paths.get(textFileToLoad);

        List<String> lines = null;
        
        try{
            lines = Files.readAllLines(filePath);
        }catch(Exception ex){
            System.out.println("EXCEPTION: Exception reading in lines from sprite sheet descriptor text.");
        }

        // Get meta data. (First five lines 0-4)
        //MCSpriteSheetDefinition mcspritesheet = new MCSpriteSheetDefinition(); // moved this to global for now.
        MCSpriteSheetDefinition mcspritesheet = new MCSpriteSheetDefinition();

        String line;
        String[] parts;
        String[] xy;        
        line = lines.get(0).trim();
        mcspritesheet.setFileName(line);
        line = lines.get(1).trim();        
        parts = line.split(":", 2);
        xy = parts[1].split(",", 2);
        mcspritesheet.setSizeX(Integer.parseInt(xy[0].trim()));
        mcspritesheet.setSizeY(Integer.parseInt(xy[1].trim()));
        line = lines.get(2).trim();
        parts = line.split(":", 2);
        mcspritesheet.setColorFormat(parts[1].trim());
        line = lines.get(3).trim();
        parts = line.split(":", 2);
        mcspritesheet.setFilter(parts[1].trim());
        line = lines.get(4).trim();
        parts = line.split(":", 2);
        mcspritesheet.setRepeat(parts[1].trim());
        
        int firstSpriteLinePos = 5;
        int currentSpriteLinePos = firstSpriteLinePos;
        int numberOfLines = lines.size();

        // Test if meta data was read in successfully.
        System.out.println(mcspritesheet);

        if(currentSpriteLinePos >= numberOfLines){ return mcspritesheet; }

        // read in the sprite definitions.
        do{
            // read in one sprite definition.
            // create an MCSprite and read in 7 lines of data.
            MCSprite mcSprite = new MCSprite();

            line = lines.get(currentSpriteLinePos).trim();         
            mcSprite.setSpriteName(line);

            line = lines.get(currentSpriteLinePos + 1).trim();
            parts = line.split(":", 2);
            mcSprite.setRotate(Boolean.parseBoolean(parts[1].trim()));

            line = lines.get(currentSpriteLinePos + 2).trim();
            parts = line.split(":", 2);
            xy = parts[1].split(",", 2);
            mcSprite.setX(Integer.parseInt(xy[0].trim()));
            mcSprite.setY(Integer.parseInt(xy[1].trim()));

            line = lines.get(currentSpriteLinePos + 3).trim();
            parts = line.split(":", 2);
            xy = parts[1].split(",", 2);
            mcSprite.setSizeX(Integer.parseInt(xy[0].trim()));
            mcSprite.setSizeY(Integer.parseInt(xy[1].trim()));

            line = lines.get(currentSpriteLinePos + 4).trim();
            parts = line.split(":", 2);
            xy = parts[1].split(",", 2);
            mcSprite.setOriginX(Integer.parseInt(xy[0].trim()));
            mcSprite.setOriginY(Integer.parseInt(xy[1].trim()));

            line = lines.get(currentSpriteLinePos + 5).trim();
            parts = line.split(":", 2);
            xy = parts[1].split(",", 2);
            mcSprite.setOffsetX(Integer.parseInt(xy[0].trim()));
            mcSprite.setOffsetY(Integer.parseInt(xy[1].trim()));

            line = lines.get(currentSpriteLinePos + 6).trim();
            parts = line.split(":", 2);
            mcSprite.setIndex(Integer.parseInt(parts[1].trim()));
            // add the MCSprite to the sprite sheet definition object.
            mcspritesheet.addSprite(mcSprite);

            // incriment line pos to index of the next sprite.
            currentSpriteLinePos = getNextSpriteLinePos(currentSpriteLinePos);

        } while(hasMoreSprites(currentSpriteLinePos, numberOfLines));

        System.out.println(mcspritesheet);

        return mcspritesheet;
    }

    static int getNextSpriteLinePos(int currentSpriteLinePos){
        return currentSpriteLinePos + 7;
    }

    static boolean isLastSprite(int currentLine, int numberOfLines){
        if((currentLine + 7) > numberOfLines){
            return true;
        } else{
            return false;
        }
    }

    static boolean hasMoreSprites(int currentLine, int numberOfLines){
        if((currentLine + 6) < numberOfLines){
            return true;
        }else{
            return false;
        }
    }




    public void outputUnrealCompatibleJSONFile(MCSpriteSheetDefinition mcspritesheet, String outputFileName){        

        // Finished reading in both the sprite definition files.
        // Now output a new Unreal Engine compatible JSON.        
        UnrealFrameWrapper frameWrapper = new UnrealFrameWrapper();
        UnrealMetaData metaDataDescriptor = new UnrealMetaData();
        metaDataDescriptor.setImageName(mcspritesheet.getFileName());
        metaDataDescriptor.setImageFormat(mcspritesheet.getColorFormat());
        metaDataDescriptor.size.w = mcspritesheet.getSizeX();
        metaDataDescriptor.size.h = mcspritesheet.getSizeY();

        String frameIdentifier = "";
        UnrealFrameTag frameTag;
        int frameTagStart = 0;
        int frameTagEnd = 0;
        for(int i = 0; i < mcspritesheet.getSpriteListSize(); i++){
            UnrealFrameData frame = new UnrealFrameData();            
            
            // frameIdentifier, calculate correct identifier name using function.
            frameIdentifier = createFrameIdentifier(mcspritesheet.getSprite(i));
            // frame x, y, w, h            
            frame.frame.x = mcspritesheet.getSprite(i).getX();
            frame.frame.y = mcspritesheet.getSprite(i).getY();
            frame.frame.w = mcspritesheet.getSprite(i).getSizeX();
            frame.frame.h = mcspritesheet.getSprite(i).getSizeY();
            // Pivot
            frame.pivot.x = mcspritesheet.getSprite(i).getPivotX();
            frame.pivot.y = mcspritesheet.getSprite(i).getPivotY();
            // rotated
            frame.rotated = mcspritesheet.getSprite(i).getRotate();
            // trimmed
            frame.trimmed = false;
            // spriteSourceSize x, y, w, h
            frame.spriteSourceSize.x = 0;
            frame.spriteSourceSize.y = 0;
            frame.spriteSourceSize.w = mcspritesheet.getSprite(i).getSizeX();
            frame.spriteSourceSize.h = mcspritesheet.getSprite(i).getSizeY();
            // sourceSize w, h
            frame.sourceSize.w = mcspritesheet.getSprite(i).getSizeX();
            frame.sourceSize.h = mcspritesheet.getSprite(i).getSizeY();
            // duration
            frame.duration = 100;
            // finished, add to JSON file or add to frame map and write all the frames out to the file later.
            frameWrapper.frames.put(frameIdentifier, frame);
            //System.out.println(frameIdentifier + "\n");

            // set up frame tag data for this frame
            if(mcspritesheet.getSprite(i).getIndex() == 1){
                frameTagStart = i;
            }
            if((i + 1) < mcspritesheet.getSpriteListSize()){
                if(mcspritesheet.getSprite(i + 1).getIndex() == 1){
                    frameTagEnd = i;
                    // this is the last frame of this animation, save this frame tag.
                    frameTag = new UnrealFrameTag(createFrameTagName(mcspritesheet.getSprite(i)), frameTagStart, frameTagEnd);                    
                    metaDataDescriptor.frameTags.add(frameTag);
                    //System.out.println("New number of frame tags: " + metaDataDescriptor.frameTags.size() + "\n");
                }
            }else{
                // we are on the last animation of the file, save this frame tag.
                frameTag = new UnrealFrameTag(createFrameTagName(mcspritesheet.getSprite(i)), frameTagStart, frameTagEnd);                
                metaDataDescriptor.frameTags.add(frameTag);
                //System.out.println("New number of frame tags: " + metaDataDescriptor.frameTags.size() + "\n");
            }
        }

        // create the JSON data wrapper then write it out to a file.
        UnrealJSONDataWrapper unrealJSONData = new UnrealJSONDataWrapper(frameWrapper.frames, metaDataDescriptor);
        ObjectMapper jsonMapper = new ObjectMapper();
        jsonMapper.enable(SerializationFeature.INDENT_OUTPUT);
        try{
            jsonMapper.writeValue(new File(outputFileName), unrealJSONData);
        }catch(Exception ex){
            System.out.println("EXCEPTION: Exception while attempting to write JSON data to the requested file.");
        }
        
    }

    // Utility functions
    static String createFrameTagName(MCSprite sprite){
        String characterName;
        String[] parts = sprite.getSpriteName().split("/", 2);
        if(parts.length > 1){
            characterName = parts[1].trim();
        }else{
            characterName = sprite.getSpriteName();
        }
        String animationName = parts[0].trim();        

        String animationIdentifier = characterName;
        return animationIdentifier;
    }

    
    static String createFrameIdentifier(MCSprite sprite){
        String characterName;
        String[] parts = sprite.getSpriteName().split("/", 2);
        // if there's no slash and there's just one name.
        if(parts.length > 1){
            characterName = parts[1].trim();
        }else{
            characterName = sprite.getSpriteName();
        }
        
        String animationName = parts[0].trim();
        int frameIndex = sprite.getIndex();     

        String animationIdentifier = characterName + " #" + animationName + " " + frameIndex + ".aseprite";
        return animationIdentifier;
    }

}   