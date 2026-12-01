package gestionebanca;

class Conto{
    protected int saldo;

    Conto(int saldo)
        {
            this.saldo=saldo;
        }
    
    synchronized int getSaldo()
        {
            return saldo;
        }

    synchronized void deposito(int somma){
        saldo+=somma;
        System.out.println(Thread.currentThread() + " Deposito:"+somma+" saldo:"+saldo);
    }

    synchronized void prelievo(int somma){
        if(saldo>=somma){
            saldo-=somma;
            System.out.println(Thread.currentThread() + " Prelievo:"+somma+" saldo:"+saldo);
     }
    }
    
  }
