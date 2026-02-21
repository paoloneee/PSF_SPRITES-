module com.ryu {
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.fxml;
    requires javafx.swing;
    requires java.desktop;
    requires jinput; // Aggiungi questa riga
    
    //jackson per leggere il json
    requires com.fasterxml.jackson.databind; // Permette al tuo codice di usare Jackson
    opens com.ryu to com.fasterxml.jackson.databind; // Permette a Jackson di leggere le tue classi (Move, Player, ecc.)

    exports com.ryu;
}