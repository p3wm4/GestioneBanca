package gestionebanca;

import java.util.Random;

class Cliente extends Thread{
    Conto conto;
    int saldo;
    int noOperazioni;

    Cliente(Conto c){
        conto = c;
        noOperazioni = 4;
    }
    
    @Override
    public void run(){
       int i = 0;
       while(i < noOperazioni){
           Random random = new Random();
            conto.getSaldo();
            conto.deposito(random.nextInt(5,20));
            conto.prelievo(random.nextInt(5,20));

            i++;
       }
       
    }
}
