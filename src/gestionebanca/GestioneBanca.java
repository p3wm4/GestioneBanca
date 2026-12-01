package gestionebanca;

import java.util.Random;

public class GestioneBanca{
    public static void main(String args[]){
        System.out.println(" [0] Apertura banca");
        Conto contoComune1 = new Conto(50);
        Conto contoComune2 = new Conto(150);
        Cliente c1 = new Cliente(contoComune1);
        Cliente c2 = new Cliente(contoComune1);
        Cliente c3 = new Cliente(contoComune1);
        Cliente c4 = new Cliente(contoComune2);
        Cliente c5 = new Cliente(contoComune2);
        System.out.println("Sei il correntista " + c1 + "del conto " + contoComune1);
        //DA CREARE ARRAY CON TUTTI QUESTI CONTI E I CLIENTI AGGREGATI!
        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();

        try{
            Thread.sleep(1500);
        }
        catch(InterruptedException e){
            System.err.println("[0] Errore nello sleep!");
        }
         System.out.println(" [0] Chiusura banca");
    }
}

