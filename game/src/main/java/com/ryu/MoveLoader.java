package com.ryu;

import java.io.InputStream;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class MoveLoader {
    
public static List<move> loadMoves() {
    ObjectMapper mapper = new ObjectMapper();
    InputStream is = null;

    System.out.println("=== RADAR DI RICERCA AVVIATO ===");

    // Tentativo 1: Tramite il modulo (Metodo moderno)
    try {

        //il problema è QUA
        is = move.class.getModule().getResourceAsStream("moves.json");
        if (is != null) System.out.println("Trovato con: getModule().getResourceAsStream()");
        
        // Tentativo 2: Tramite il ClassLoader (Metodo standard)
        if (is == null) {
            is = MoveLoader.class.getResourceAsStream("/moves.json");
            if (is != null) System.out.println("Trovato con: getResourceAsStream('/moves.json')");
        }
        
        // Tentativo 3: Tramite il ClassLoader universale
        if (is == null) {
            is = Thread.currentThread().getContextClassLoader().getResourceAsStream("moves.json");
            if (is != null) System.out.println("Trovato con: getContextClassLoader()");
        }
        
        // Se dopo tutto questo è ancora NULL...
        if (is == null) {
            System.err.println("ERRORE: moves.json non è in target/classes/!");
            System.err.println("Controlla fisicamente la cartella target/classes con il file manager.");
            return new java.util.ArrayList<>();
        }
        
    } catch (Exception e) { System.out.println("Tentativo 1 fallito"); }
    try {
        List<move> moves = mapper.readValue(is, new com.fasterxml.jackson.core.type.TypeReference<List<move>>() {});
        System.out.println("SUCCESSO! Caricate " + moves.size() + " mosse.");
        return moves;
    } catch (java.io.IOException e) {
        System.err.println("FILE TROVATO, MA ERRORE NEL CONTENUTO (JSON scritto male):");
        e.printStackTrace();
        return new java.util.ArrayList<>();
    }
}
}



