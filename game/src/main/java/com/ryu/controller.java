package com.ryu;

import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;


public class controller  {
    private model model;
    private view view;
    //private Controller gamepadFisico; // Il controller JInput

    //da vedere e mettere su variables.java
    private boolean rightPressed = false;
    private boolean leftPressed = false;
    private boolean cPressed = false;
    private boolean pPressed = false;
    private boolean crouchingPressed = false;
    
    public controller(model model){
        this.model = model;
        System.out.println("Attesa controller...");
        //Controller controller = GestoreController.assegnaController();
    }
    /*
    
    
    // Chiamerai questo metodo quando mostri la schermata "Premi un tasto"
    public void inizializzaGamepadEAvvia() {
        System.out.println("Ricerca controller avviata in background...");
        
        // Eseguiamo il ciclo while(true) bloccante su un thread separato
        CompletableFuture.supplyAsync(() -> {
            // Questa chiamata usa il tuo GestoreController
            return GestoreController.assegnaController();
            
        }).thenAccept(controllerTrovato -> {
            
            // thenAccept scatta SOLO quando assegnaController() ha restituito il pad.
            // Platform.runLater ci riporta in modo sicuro sul thread grafico di JavaFX.
            Platform.runLater(() -> {
                this.gamepadFisico = controllerTrovato;
                System.out.println("Gamepad collegato: " + gamepadFisico.getName());
                
                // SOLO ORA facciamo partire il Game Loop
                startloop();
            });
            
        }).exceptionally(ex -> {
            System.err.println("Errore critico durante la ricerca del controller: " + ex.getMessage());
            return null;
        });
    }
    */

    public void startloop(){ //gemini
        new AnimationTimer() {
            
            private long lastUpdate = 0;
            
            @Override
            
            public void handle(long now) {
                // 1. Calcolo del Delta Time (dt)
                // Se è il primo frame, saltiamo per evitare scatti
                if (lastUpdate == 0) { lastUpdate = now; return; }
                
                // Convertiamo nanosecondi in secondi (es. 0.016s)
                double dt = (now - lastUpdate) / 1_000_000_000.0;
                lastUpdate = now;
                
                //leggiInputGamepad();
                model.update(dt, 800);
                view.render(model.getPlayer().getX(), model.getPlayer().getY(),model.getPlayer().getCurrentMoveData() );

            }
        
        }.start();
    }

    /*
    
    private void leggiInputGamepad() {
        if (gamepadFisico == null) return;
        
        // Richiede a JInput di aggiornare i valori dei tasti per questo preciso istante
        gamepadFisico.poll();
        
        // Mappiamo i componenti (Tasti e Assi)
        // Nota: I nomi esatti dipendono dal tuo specifico joypad!
        for (Component comp : gamepadFisico.getComponents()) {
            String nomeTasto = comp.getName();
            float valore = comp.getPollData();

            // Esempio logico: Se l'asse X (analogico o croce) è tutto a destra
            if (nomeTasto.equals("X Axis") && valore > 0.5f) {
                model.getPlayer().setState(PlayerState.WALKING_RIGHT);
            }
            // Se il tasto "0" (potrebbe essere la X sulla PlayStation o la A su Xbox) è premuto
            else if (nomeTasto.equals("Button 0") && valore != 0.0f) {
                model.getPlayer().setState(PlayerState.PUNCHING_JAB);
            }
            // Aggiungi qui gli altri mapping...
        }
    }

    */

    public void setupControlli(Scene scene) {
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.RIGHT) rightPressed = true;
            if (event.getCode() == KeyCode.LEFT)  leftPressed = true;
            if (event.getCode() == KeyCode.C)  cPressed = true;
            if (event.getCode() == KeyCode.P)  pPressed = true;
            if (event.getCode() == KeyCode.O)  crouchingPressed = true;

            updatePlayerState(); // Metodo di supporto
        });

        scene.setOnKeyReleased(event -> {
            if (event.getCode() == KeyCode.RIGHT) rightPressed = false;
            if (event.getCode() == KeyCode.LEFT)  leftPressed = false;
            if (event.getCode() == KeyCode.C)  cPressed = false;
            if (event.getCode() == KeyCode.P)  pPressed = false;
            if (event.getCode() == KeyCode.O)  crouchingPressed = false;

            updatePlayerState();
        });
    }

    private void updatePlayerState() {
        if (rightPressed) {
            model.getPlayer().setState(PlayerState.WALKING_RIGHT);
        } else if (leftPressed) {
            model.getPlayer().setState(PlayerState.WALKING_LEFT);
        }else if(cPressed){
            model.getPlayer().setState(PlayerState.CHANGE_DIR);
        }else if(pPressed){
            model.getPlayer().setState(PlayerState.PUNCHING_JAB);
        }else if(crouchingPressed){
            model.getPlayer().setState(PlayerState.CROUCHING);
        }else {
            model.getPlayer().setState(PlayerState.IDLE);
        }
    }

    public void setView(view gameView) {
        this.view = gameView;
    }


}
