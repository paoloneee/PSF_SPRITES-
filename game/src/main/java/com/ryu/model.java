package com.ryu;

public class model {
    private player p1,p2;

    public model(){
        this.p1 = new player(VARIABLES.SCREEN_WIDTH/2, VARIABLES.SCREEN_HEIGHT/2);
        this.p2 = new player(VARIABLES.SCREEN_WIDTH/2+(int)(VARIABLES.PLAYER_WIDTH), VARIABLES.SCREEN_HEIGHT/2);
        
    }

    public void update(double dt,double screenWidth){
        p1.action(screenWidth, dt); //dovrebbe funzionare, ho rinominato il metodo da move ad action 
    }

    public player getPlayer(){
        return this.p1;
    }

    
    
}
