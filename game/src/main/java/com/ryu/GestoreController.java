package com.ryu;

import java.util.ArrayList;
import java.util.List;

import net.java.games.input.Component;
import net.java.games.input.Controller;
import net.java.games.input.ControllerEnvironment;

public class GestoreController {
    public static List<Controller> cercaPossibiliController(){
        List<Controller> validi = new ArrayList<>();
        // Otteniamo tutti i dispositivi
        Controller[] controllers = ControllerEnvironment.getDefaultEnvironment().getControllers();

        for(int i = 0; i < controllers.length; i++){
            // Filtriamo i dispositivi e teniamo solo i controller
            if(controllers[i].getType() == Controller.Type.GAMEPAD || controllers[i].getType() == Controller.Type.STICK){
                validi.add(controllers[i]);
                System.out.println("Trovato candidato:" + controllers[i].getName());
            }
        }
        return validi;
    }

    // Restituisce il controller su cui viene premuto un pulsante
    public static Controller assegnaController() {
        // Usiamo il filtro creato prima
        List<Controller> controllers = cercaPossibiliController(); 
        System.out.println("PREMI UN TASTO SUL TUO CONTROLLER PER INIZIARE...");
        while (true) {
            for (Controller c : controllers) {
                // Importante: aggiorniamo i dati
                if (!c.poll()) {
                    continue; // Se il controller si è staccato, saltiamo al prossimo
                }

                for (Component comp : c.getComponents()) {
                    // La tua logica con la dead zone
                    if (comp.getPollData() > 0.5) {
                        System.out.println("Controller rilevato: " + c.getName());
                        System.out.println("Tasto premuto:" + comp.getName() + " con valore " + comp.getPollData());
                        return c; // Trovato! Usciamo e restituiamo il controller
                    }
                }
            }
            
            // Piccola pausa per non intasare la CPU
            try { Thread.sleep(20); } catch (InterruptedException e) {}
        }
    }
}
