package gestionebanca;

import java.io.IOException;
import java.util.Random;

public class GestioneBanca{
    public static void main(String args[]) {
        System.out.println(" [0] Apertura banca");
        Conto contoComune1 = null;
        Conto contoComune2 = null;
       try {
            contoComune1 = new Conto(50, 0001);
            contoComune2 = new Conto(150, 0022);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Cliente[] clienti = new Cliente[]{
                new Cliente(contoComune1),
                new Cliente(contoComune1),
                new Cliente(contoComune1),
                new Cliente(contoComune2),
                new Cliente(contoComune2),
        };
        for (int i=0;i<0;i++){
            clienti[i].start();
        }
        for (int i=0;i<0;i++){
            try {
                clienti[i].join();
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        try{
            Thread.sleep(1500);
        }
        catch(InterruptedException e){
            System.err.println("[0] Errore nello sleep!");
        }
         System.out.println(" [0] Chiusura banca");
    }
}

