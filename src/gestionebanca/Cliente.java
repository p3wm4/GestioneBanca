package gestionebanca;

import java.util.Random;

class Cliente extends Thread{
    Conto conto;
    int saldo;

    Cliente(Conto c){
        conto = c;
    }
    
    @Override
    public void run(){
       Random random = new Random();
       for ( int n=0; n<4; n++) {
           if (random.nextBoolean()) {
               conto.deposito(random.nextInt(5, 20));
           } else {
               conto.prelievo(random.nextInt(5, 20));
           }
       }
       
    }
}