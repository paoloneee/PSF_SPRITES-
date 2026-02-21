package com.ryu;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;


public class view extends StackPane { //stackpane(?)
    private final Canvas canvas;
    private final GraphicsContext gc;
    private Image ryuSprite;
    private int frameIndex = 0, thick = 0;
    private int speed = 50; //velocità di riproduzione dello sprite [30]
    private boolean loopLock = false;

    public view(double w, double h) {
        //Creazone canvas
        this.canvas = new Canvas(w, h);

        // 2. IMPORTANTE: Forza il contenitore ad essere grande quanto il canvas
        this.setMaxSize(w, h);
        this.setPrefSize(w, h);
        this.setMinSize(w, h);
        
        
        this.gc = canvas.getGraphicsContext2D();//??
        this.setAlignment(javafx.geometry.Pos.TOP_LEFT); // AGGIUNGI QUESTA RIGA
        this.getChildren().add(canvas);
        //aricamento sprites:
        this.ryuSprite = new Image(getClass().getResourceAsStream("/img/Ryuprimarigaok.png"));
        
    }

    public void render(double cordX, double cordY, move currentMove) {
        //BACKGROUND
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        
        // cornice
        gc.setStroke(Color.WHITE);
        gc.setLineWidth(5);
        gc.strokeRect(0, 0, canvas.getWidth(), canvas.getHeight());

        //player
        //gc.setFill(Color.RED);

        drawSprite(cordX, cordY, frameIndex, currentMove);
        thick++;
        if (thick >=speed){
            thick = 0;
            if(!((frameIndex % currentMove.numFrames)+1 == currentMove.numFrames && !currentMove.isLoopable)){
                frameIndex++;
                System.out.println((frameIndex % currentMove.numFrames)+1);
            }
        
        }

    }

    public Canvas getCanvas(){
        return this.canvas;
    }

    public void drawSprite(double x, double y, int frameIndex, move currentMove) {
        
        // 1. CALCOLO SORGENTE (Il rettangolo rosso sullo sheet)
        // Se frameIndex è 0 -> sx = 0. Se è 1 -> sx = 128, ecc.
        frameIndex = frameIndex % currentMove.numFrames;

        double sx =  frameIndex * currentMove.offset;
        double sy =  currentMove.startFrameY;
        double sxOffset = sx + currentMove.startFrameX;
        double dx = currentMove.MAX_SEGMENT_X;

        // 2. DISEGNO SUL CANVAS
        // Sintassi: drawImage(img, sx, sy, sw, sh, dx, dy, dw, dh)
        gc.drawImage(ryuSprite ,sxOffset, sy, dx, VARIABLES.PLAYER_HEIGHT ,x ,y , dx*(1.5), VARIABLES.PLAYER_HEIGHT*1.5);   // DESTINAZIONE (Posizione schermo)
        //System.out.println("x:[ "+sxOffset+" ]");
    }
}
