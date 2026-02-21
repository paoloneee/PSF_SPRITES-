package com.ryu;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        // 1. CREA IL MODELLO 
        model gameModel = new model();

        // 2. CREA LA VIEW 
        view gameView = new view(VARIABLES.SCREEN_WIDTH, VARIABLES.SCREEN_HEIGHT); 

        
        //La dimensione la decide il contenuto (il Canvas), non la cornice (la Scene).
        Scene scene = new Scene(gameView);

        // 4. CREA IL CONTROLLER (Il direttore)
        // Passiamo il model nel costruttore (assicurati che il costruttore di Controller lo accetti!)
        controller gameController = new controller(gameModel);
        
        // --- CORREZIONE FONDAMENTALE: Collega la View al Controller ---
        // Se non fai questo, quando parte il loop, il controller non sa cosa disegnare.
        gameController.setView(gameView); 

        // 5. COLLEGA L'INPUT (Tastiera)
        gameController.setupControlli(scene);

        // 6. FAI PARTIRE IL LOOP
        gameController.startloop();
        //gameController.inizializzaGamepadEAvvia();

        // 7. MOSTRA LA FINESTRA
        stage.setTitle("PSF");
        stage.show();
        stage.setResizable(false);
        stage.setScene(scene);

        // 2. Chiedi alla finestra di adattarsi perfettamente dopo il rendering
        stage.sizeToScene();
    }

    public static void main(String[] args) {
        launch();
    }
}