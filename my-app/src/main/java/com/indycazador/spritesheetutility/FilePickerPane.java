package com.indycazador.spritesheetutility;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

import java.io.File;

public class FilePickerPane extends VBox{

    public FilePickerPane(ScreenManager screenManager){

        final AppState appState = screenManager.getAppState();

        // this code should be moved to the file picker pane.
        final FileChooser fileChooserOne = new FileChooser();
        final FileChooser fileChooserTwo = new FileChooser();
        final Button openButtonOne = new Button("Load MC Sprite Descriptor text");
        final Button openButtonTwo = new Button("Load MC JSON file");

        openButtonOne.setOnAction(
            new EventHandler<ActionEvent>(){
                @Override
                public void handle(final ActionEvent e) {
                    File file = fileChooserOne.showOpenDialog(null);
                    if(file != null){                        
                        // try to load MC Sprite text file.
                        MegacopterFileUtility mcFileUtility = new MegacopterFileUtility();
                        MCSpriteSheetDefinition mcspritesheet = mcFileUtility.loadMegacopterSpriteSheetDescriptorText(file.getAbsolutePath());                        
                        appState.setMCSpriteSheet(mcspritesheet);

                        // save the path so we can load the image later.
                        File directory = file.getParentFile();
                        String directoryPath = directory.getAbsolutePath() + File.separator;
                        appState.setSpriteSheetFilePath(directoryPath);

                        SpriteEditorPane editorPane = new SpriteEditorPane(screenManager);
                        screenManager.setScreen(editorPane);
                    }
                }
            }
        );

        openButtonTwo.setOnAction(
            new EventHandler<ActionEvent>(){
                @Override
                public void handle(final ActionEvent e) {
                    File file = fileChooserTwo.showOpenDialog(null);
                    if(file != null){
                        // try to load MC JSON file.
                        // loadMegacopterJSONFile(filename);
                    }
                }
            }
        );

        final GridPane inputGridPane = new GridPane();

        GridPane.setConstraints(openButtonOne, 0, 0);
        GridPane.setConstraints(openButtonTwo, 1, 0);
        inputGridPane.setHgap(6);
        inputGridPane.setVgap(6);
        inputGridPane.getChildren().addAll(openButtonOne);
        
        getChildren().addAll(inputGridPane);
        setSpacing(10);
        setStyle("-fx-padding: 20;");

    }
}