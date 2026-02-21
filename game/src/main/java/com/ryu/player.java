package com.ryu;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class player {
    private double posX, posY;
    private double width = VARIABLES.PLAYER_WIDTH ,height = VARIABLES.PLAYER_HEIGHT;
    private double speed = VARIABLES.PLAYER_SPEED;
    private PlayerState state = PlayerState.IDLE;
    private boolean facingRight = true; //questo dipende dal segno della distanza tra i 2 personaggi 
    private Map<PlayerState, move> movesMap = new HashMap<>(); //mappo lo stato con una mossa 

    public player(int x,int y){
        this.posX = x;
        this.posY = y;
        //caricamento delle mosse dal json
        List<move> loadedMoves = MoveLoader.loadMoves();
        // CONTROLLO DI SICUREZZA
        try{

            if (loadedMoves != null) {
    
                for (move m : loadedMoves) {
                    movesMap.put(m.state, m);
                }
            } else {
                System.err.println("ERRORE CRITICO: Impossibile caricare le mosse! Controlla il JSON.");
                
            }
        }catch (Exception e) { System.out.println("lista vuota"); }
    }
    
    public void action(double screenWidth,double deltaTime){
        //System.out.println(state);

        if (posX + width*5 + (deltaTime * speed) <= screenWidth && state == PlayerState.WALKING_RIGHT)// questo width*5 non va bene
            posX = posX + (deltaTime * speed);
            
        if (0<=posX + (deltaTime * speed) && state == PlayerState.WALKING_LEFT) // -1 => camminata a sinistra
            posX = posX - (deltaTime * speed);
            
        }
        
    public double getX(){
        return this.posX;
    }
    public double getY(){
        return this.posY;
    }
    public double getWidth(){
        return this.width;
    }
    public double getHeight(){
        return this.height;
    }


    public void setState(PlayerState newState) {
        this.state = newState;
    }

    public PlayerState getState() {
        return this.state;
    }
    public move getCurrentMoveData() { //versione protetta ( gemini)
        move m = movesMap.get(this.state);
        

        // DEBUG: Se è null, capiamo subito perché!
        if (m == null) {
            System.err.println("ERRORE CRITICO: Nessuna mossa trovata per lo stato: " + this.state);
            System.err.println("Mosse disponibili nella mappa: " + movesMap.keySet());
        
            // TENTATIVO DI SALVATAGGIO: Restituisci la prima mossa disponibile o una vuota
            // Se la mappa ha qualcosa, prendiamo il primo valore a caso pur di non crashare
            if (!movesMap.isEmpty()) {
                return movesMap.values().iterator().next();
            }
            
            // Se la mappa è proprio vuota, dobbiamo restituire un oggetto "fantoccio" per non rompere la view
            move dummy = new move();
            dummy.numFrames = 1; // Evita division by zero nel modulo %
            dummy.state = PlayerState.IDLE;
            return dummy; 
        }
        

        return m;
    }

}
