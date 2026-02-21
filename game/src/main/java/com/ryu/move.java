package com.ryu;

public class move {
    public PlayerState state;
    public int startFrameX;
    public int startFrameY;
    public int numFrames;
    public int MAX_SEGMENT_X;   //il minimo x che contiene tutti gli sprite
    public int MAX_SEGMENT_Y;   //il minimo y che contiene tutti gli sprite
    public int offset;          //la distanza tra gli sprite
    public int damage;
    public boolean isLoopable;  //crouch non è loopabile, rimango in crouch 

    // Costruttore vuoto necessario per Jackson
    public move() {}
/*
public move returnMove(){
    return this;
}
*/
}