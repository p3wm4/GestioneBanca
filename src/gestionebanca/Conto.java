package gestionebanca;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

class Conto {
    protected int saldo;
    protected int codConto;
    private BufferedWriter contoWriter;
    Conto (int saldo, int codConto) throws IOException
        {
            this.saldo=saldo;
            this.codConto=codConto;
            this.contoWriter = new BufferedWriter(new FileWriter("stampaMovimenti"+codConto+".txt"));
        }
    
    synchronized int getSaldo()
        {
            return saldo;
        }

    synchronized void deposito(int somma){
        saldo+=somma;
        System.out.println(Thread.currentThread() + " Deposito:"+somma+" saldo:"+saldo);
        try {
            contoWriter.write("Operazione effettuata: deposito di "+somma+", aggiornamento del saldo a "+saldo);
            contoWriter.close();
            System.out.println("Movimento del conto salvato.");
        } catch (IOException e) {
            System.out.println("Errore durante la scrittura del movimento.");
            e.printStackTrace();
            }
    }

    synchronized void prelievo(int somma) {
        if (saldo >= somma) {
            saldo -= somma;
            System.out.println(Thread.currentThread() + " Prelievo:" + somma + " saldo:" + saldo);
        }
        try {
            contoWriter.write("Operazione effettuata: prelievo di $somma, aggiornamento del saldo a" + saldo);
            contoWriter.close();
            System.out.println("Movimento del conto salvato.");
        } catch (IOException e) {
            System.out.println("Errore durante la scrittura del movimento.");
            e.printStackTrace();
        }

    }
}