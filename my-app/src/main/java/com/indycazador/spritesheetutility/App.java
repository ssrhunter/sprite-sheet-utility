package com.indycazador.spritesheetutility;

import java.io.*;
import java.nio.file.*;
import java.util.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import com.indycazador.spritesheetutility.MCSingleFrameDefinition;
import com.indycazador.spritesheetutility.MCFramesDefinition;
import com.indycazador.spritesheetutility.UnrealMetaData;
import com.indycazador.spritesheetutility.UnrealJSONDataWrapper;

/**
 * 
 */
public class App extends Application {

    // The screen manager for switching to different GUI screens.
    private ScreenManager screenManager;

    // A few globals to store the sprite sheet data in since
    // many functions will need to access these classes.
    MCFramesDefinition mcJSONframes = null;    

    public static void main(String[] args) {            

        // Process comand line args:        
        if(args.length == 0){
            System.out.println("No command line args provided, continuing with the GUI version of the program.");
            launch(args);
            return;
        }
        else if(args.length > 0){
            if(args[0].equals("-help")){
                System.out.println("Please run SpriteSheetUtility with the following three command line arguments, in this order: spritesheetdescriptor.txt megacopter.json outputfile.json");
                return;
            }
        }        
        else if(args.length > 2){
            System.out.println("Too many command line arguments. Please run SpriteSheetUtility with the following three command line arguments, in this order: spritesheetdescriptor.txt megacopter.json outputfile.json");
            return;
        }else {
            System.out.println("Not enough command line arguments. Please run SpriteSheetUtility with the following three command line arguments, in this order: spritesheetdescriptor.txt megacopter.json outputfile.json");
            return;
        }

        String spriteSheetDescriptorFile = args[0];
        String megacopterJSONToConvert = args[1];
        String desiredOutputFile = "output.json";

        // load and parse the Megacopter JSON file
        // loadMegacopterJSONFile(megacopterJSONToConvert);

        // load and parse the Megacopter sprite sheet descriptor.
        // loadMegacopterSpriteSheetDescriptorText(spriteSheetDescriptorFile);

        // before outputing any files, lets show a GUI and let the user flip through images.

        

    }
        
    
    ///// JAVAFX Primary Stage Setup ////
    @Override
    public void start(Stage primaryStage){
        //// Image editing stuff.
        /*
        // Load the sprite sheet image.
        String imageToEdit = "file:/media/rossdh/storage/MegaCopterFiles/img/unit/rept_troop/rept_troop.png";
        Image spriteSheet = new Image(imageToEdit);

        ImageView imageView = new ImageView(spriteSheet);
        imageView.setViewport(new Rectangle2D(0, 0, 64, 64));

        imageView.setOnMouseClicked(event -> {
            double pivotX = event.getX();
            double pivotY = event.getY();
            System.out.println("Pivot clicked at: " + pivotX + " " + pivotY);
        });

        // Add the imageView to a layout container.
        StackPane stackPane = new StackPane(imageView);
        Scene scene = new Scene(stackPane, 300, 300);
        primaryStage.setScene(scene);
        */     

        // Set up the window (stage)
        screenManager = new ScreenManager(primaryStage);
        FilePickerPane filePickerPane = new FilePickerPane(screenManager);
        screenManager.setScreen(filePickerPane);
      
        
    }

    // Read in Megacopter format JSON Frames
    public void loadMegacopterJSONFile(String jsonFileToLoad) {
        ///// Get JSON animation frames data //////
        byte[] jsonData = null;                

        try{
		    jsonData = Files.readAllBytes(Paths.get(jsonFileToLoad));
        } catch (Exception ex){
            System.out.println("EXCEPTION: Exception reading JSON data from file.");
        }

        //create ObjectMapper instance
		ObjectMapper objectMapper = new ObjectMapper();

        //convert json string to object
        try{
            this.mcJSONframes = objectMapper.readValue(jsonData, MCFramesDefinition.class);
        } catch (Exception ex){
            System.out.println("EXCEPTION: Exception occurred while mapping JSON data to FramesDefinition class.");
        }

        System.out.println("Frames:\n" + mcJSONframes);
    }

    


    
}
