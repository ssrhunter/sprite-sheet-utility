package com.indycazador.spritesheetutility;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;
import javafx.scene.text.*;
import javafx.stage.FileChooser;
import javafx.scene.input.MouseEvent;

import java.io.File;

public class SpriteEditorPane extends BorderPane {

    final AppState appState;

    private final Canvas canvas = new Canvas(640, 480);

    private final Image spriteSheet;

    // current sprite index.
    private int currentSpriteIndex = 0;
    // sprite index display label.
    Text txtSpriteIndex;

    private int imageZoomLevel = 3;
    
    public SpriteEditorPane(ScreenManager screenManager){

        appState = screenManager.getAppState();        

        File imageFile = new File(appState.getSpriteSheetFilePath() + appState.getMCSpriteSheet().getFileName());
        System.out.println("\n\n" + imageFile.toURI().toString() + "\n\n");
        this.spriteSheet = new Image(imageFile.toURI().toString());


        MCSprite testSprite = appState.getMCSpriteSheet().getSprite(0);
        drawSprite(testSprite);
                
        // todo: if we are at the last image, the next button can wrap around to the first image.
        Button btnPreviousSprite = new Button("<--");
        btnPreviousSprite.setOnAction(event -> {
            decrementImageIndex();
            MCSprite nextSprite = appState.getMCSpriteSheet().getSprite(currentSpriteIndex);
            drawSprite(nextSprite);
        });

        Button btnNextSprite = new Button("-->");
        btnNextSprite.setOnAction(event -> {
            incrimentImageIndex();
            MCSprite nextSprite = appState.getMCSpriteSheet().getSprite(currentSpriteIndex);
            drawSprite(nextSprite);
        });
        
        // todo: inbetween the two buttons, place a label to display the current image index.
        txtSpriteIndex = new Text("Sprite #: 0");
        txtSpriteIndex.setFont(new Font("Arial Bold", 16));
        
        canvas.setOnMouseClicked(e -> {
            // get mouse click location            
            double mouseX = e.getX();
            double mouseY = e.getY();
            updatePivotPoint(mouseX, mouseY);
            MCSprite updatedSprite = appState.getMCSpriteSheet().getSprite(currentSpriteIndex);
            drawSprite(updatedSprite);
            
        });

        final FileChooser exportFileDialog = new FileChooser();
        final Button exportFileButton = new Button("Export Sprite Sheet");

        exportFileButton.setOnAction(
            new EventHandler<ActionEvent>(){
                @Override
                public void handle(final ActionEvent e) {
                    File file = exportFileDialog.showSaveDialog(null);
                    if(file != null){                        
                        System.out.println("Clicked the file export button!");
                        MegacopterFileUtility mcFileUtility = new MegacopterFileUtility();
                        mcFileUtility.outputUnrealCompatibleJSONFile(appState.getMCSpriteSheet(), file.getAbsolutePath());
                        System.out.println("Finished exporting the sprite sheet JSON.");
                    }
                }
            }
        );

        // set up cross hair system.
        canvas.setOnMouseMoved(this::handleMouseMoved);
        canvas.setOnMouseExited(e -> {
            MCSprite updatedSprite = appState.getMCSpriteSheet().getSprite(currentSpriteIndex);
            drawSprite(updatedSprite);
            }
        );

        // pack the previous button, index label, and next button into a horzontal container.
        HBox hboxButtons = new HBox(8);
        hboxButtons.getChildren().addAll(btnPreviousSprite, txtSpriteIndex, btnNextSprite);

        // pack the horizontal container with the buttons into a vertical container that will also contain the image canvas.
        VBox vboxImageArea = new VBox(8);
        vboxImageArea.getChildren().addAll(canvas, hboxButtons);

        Button backButton = new Button("Back");
        backButton.setOnAction(event -> {
            FilePickerPane pickerPane = new FilePickerPane(screenManager);
            screenManager.setScreen(pickerPane);
        });

        HBox bottomBar = new HBox(8);
        bottomBar.getChildren().addAll(backButton, exportFileButton);
        bottomBar.setSpacing(10);
        bottomBar.setStyle("-fx-padding: 10;");

        setCenter(vboxImageArea);
        setBottom(bottomBar);
    }

    private void handleMouseMoved(MouseEvent e){
        drawGuides(e.getX(), e.getY());
    }

    // replace the dimensions with the actual sprite dimensions.
    private void drawSprite(MCSprite spriteToDraw){
        double sourceX = spriteToDraw.getX();
        double sourceY = spriteToDraw.getY();
        double sourceW = spriteToDraw.getSizeX();
        double sourceH = spriteToDraw.getSizeY();
        double pivotLocX = spriteToDraw.getPivotX() * (sourceW * imageZoomLevel);
        double pivotLocY = spriteToDraw.getPivotY() * (sourceH * imageZoomLevel);
        int pivotMarkerSize = 4;

        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.drawImage(spriteSheet, sourceX, sourceY, sourceW, sourceH, 0, 0, (sourceW * imageZoomLevel), (sourceH * imageZoomLevel));
        gc.setFill(Color.RED);
        gc.fillOval(pivotLocX - pivotMarkerSize / 2, pivotLocY - pivotMarkerSize / 2, pivotMarkerSize, pivotMarkerSize);
    
    }

    private void drawGuides(double mouseXPos, double mouseYPos){

        GraphicsContext gc = canvas.getGraphicsContext2D();

        MCSprite currentSprite = appState.getMCSpriteSheet().getSprite(currentSpriteIndex);
        drawSprite(currentSprite);

        if( (mouseXPos >= 0 && mouseXPos <= canvas.getWidth() ) 
            && (mouseYPos >= 0 && mouseYPos <= canvas.getHeight()) ) {
            gc.setStroke(Color.rgb(0, 255, 0, 0.7));
            gc.setLineWidth(1.0);
            gc.strokeLine(mouseXPos, 0, mouseXPos, canvas.getHeight());
            gc.strokeLine(0, mouseYPos, canvas.getWidth(), mouseYPos);

        }
    }

    private void incrimentImageIndex(){
        int currentImageIndex = this.currentSpriteIndex;
        int totalImageCount = appState.getMCSpriteSheet().getSpriteListSize();
        int newImageIndex = 0;

        // check to see if current index is equal to final index. if so, wrap around to the first index.
        if(currentImageIndex == (totalImageCount - 1)){
            newImageIndex = 0;
        }else{
            newImageIndex = currentImageIndex + 1;
        }

        // set the new index.
        this.currentSpriteIndex = newImageIndex;

        // update the text display
        txtSpriteIndex.setText("Sprite #: " + this.currentSpriteIndex);

    }

    private void decrementImageIndex(){
        int currentImageIndex = this.currentSpriteIndex;
        int totalImageCount = appState.getMCSpriteSheet().getSpriteListSize();
        int newImageIndex = 0;

        // check to see if current index is equal to final index. if so, wrap around to the last index. 
        if(currentImageIndex == 0){
            newImageIndex = (totalImageCount - 1);
        }else{
            newImageIndex = currentImageIndex - 1;
        }

        // set the new index.
        this.currentSpriteIndex = newImageIndex;

        // update the text display
        txtSpriteIndex.setText("Sprite #: " + this.currentSpriteIndex);

    }

    private void updatePivotPoint(double mouseX, double mouseY){        

        // get sprite origin x, y (image offset positions)
        int canvasX = (int) Math.round(mouseX);
        int canvasY = (int) Math.round(mouseY);
        
        MCSprite currentSprite = appState.getMCSpriteSheet().getSprite(currentSpriteIndex);
        // get current sprite and x, y offset positions
        int offsetX = currentSprite.getX();
        int offsetY = currentSprite.getY();
        int spriteW = currentSprite.getSizeX();
        int spriteH = currentSprite.getSizeY();
        int sheetPosX = offsetX + canvasX;
        int sheetPosY = offsetY + canvasY;        

        // check the position of the sheet that was clicked on.
        // 
        // final pivot probably needs to be in a 0 to 1 format for Unreal Engine.        
        
        double newPivotX = (double) canvasX / (spriteW * imageZoomLevel);
        double newPivotY = (double) canvasY / (spriteH * imageZoomLevel);
        newPivotX = clamp(newPivotX, 0.0, 1.0);
        newPivotY = clamp(newPivotY, 0.0, 1.0);

        appState.getMCSpriteSheet().getSprite(currentSpriteIndex).setPivotX(newPivotX);
        appState.getMCSpriteSheet().getSprite(currentSpriteIndex).setPivotY(newPivotY);

        // System.out.println("New pivot point: " + newPivotX + ", " + newPivotY);

    }

    public static double clamp(double value, double min, double max){
        return Math.max(min, Math.min(max, value));
    }
}