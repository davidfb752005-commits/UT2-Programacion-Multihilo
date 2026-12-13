package UT2.ej3;

public class Main {
    private static class Cuenta {
        private final String iban; private double saldo;
        Cuenta(String iban,double saldo){this.iban=iban;this.saldo=saldo;}
        String getIban(){return iban;} double getSaldo(){return saldo;}
        void retirar(double x){saldo-=x;} void ingresar(double x){saldo+=x;}
    }
    private static class Transferencia implements Runnable {
        private final Cuenta origen,destino; private final int repeticiones; private final double importe;
        Transferencia(Cuenta o,Cuenta d,int r,double i){origen=o;destino=d;repeticiones=r;importe=i;}
        public void run(){for(int i=0;i<repeticiones;i++)transferir();}
        private void transferir(){
            Cuenta primero=origen.getIban().compareTo(destino.getIban())<0?origen:destino;
            Cuenta segundo=primero==origen?destino:origen;
            synchronized(primero){synchronized(segundo){
                if(origen.getSaldo()>=importe){origen.retirar(importe);destino.ingresar(importe);}
            }}
        }
    }
    public static void main(String[] args)throws InterruptedException{
        Cuenta a=new Cuenta("ES00-CUENTA-A",100000),b=new Cuenta("ES00-CUENTA-B",100000);
        double inicial=a.getSaldo()+b.getSaldo();
        Thread t1=new Thread(new Transferencia(a,b,10000,10),"Hilo-1-A-a-B");
        Thread t2=new Thread(new Transferencia(b,a,10000,10),"Hilo-2-B-a-A");
        System.out.printf("=== EJERCICIO 3 ===%nInicial: A=%.2f € B=%.2f € Total=%.2f €%n",a.getSaldo(),b.getSaldo(),inicial);
        t1.start();t2.start();t1.join();t2.join();
        double fin=a.getSaldo()+b.getSaldo();
        System.out.printf("Final: A=%.2f € B=%.2f € Total=%.2f €%n",a.getSaldo(),b.getSaldo(),fin);
        System.out.println("¿Se conserva el dinero? "+(Math.abs(inicial-fin)<0.001));
    }
}
