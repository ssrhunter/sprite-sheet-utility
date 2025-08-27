package com.indycazador.spritesheetutility;

import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ScreenManager{

    private final Stage stage;
    private final StackPane rootPane;
    private final AppState appState;

    public ScreenManager(Stage stage){
        this.stage = stage;
        this.rootPane = new StackPane();
        this.appState = new AppState();
        this.stage.setScene(new Scene(rootPane, 800, 600));
        this.stage.setTitle("SpriteSheetUtility");
        this.stage.show();
    }

    public void setScreen(javafx.scene.Node screen){
        rootPane.getChildren().setAll(screen);
    }

    public AppState getAppState(){
        return appState;
    }
}