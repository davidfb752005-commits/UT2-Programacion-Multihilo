package UT2.ej1;

public class Main {
    private static final int HILOS = 8, INCREMENTOS = 100_000;
    private static class Contador {
        private int valor;
        void sinSincronizar() { int copia = valor; Thread.yield(); valor = copia + 1; }
        synchronized void conMetodo() { valor++; }
        void conBloque() { synchronized (this) { valor++; } }
        synchronized int get() { return valor; }
    }
    private static void ejecutar(String titulo, int modo) throws InterruptedException {
        Contador c = new Contador();
        Thread[] hilos = new Thread[HILOS];
        for (int i=0;i<HILOS;i++) hilos[i]=new Thread(() -> {
            for(int j=0;j<INCREMENTOS;j++)
                if(modo==0)c.sinSincronizar(); else if(modo==1)c.conMetodo(); else c.conBloque();
        });
        for(Thread t:hilos)t.start();
        for(Thread t:hilos)t.join();
        int esperado=HILOS*INCREMENTOS, obtenido=c.get();
        System.out.println("\n"+titulo+"\nEsperado: "+esperado+" | Obtenido: "+obtenido+
                " | Actualizaciones perdidas: "+(esperado-obtenido));
    }
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== EJERCICIO 1: CONDICIÓN DE CARRERA ===");
        ejecutar("1) Sin sincronización",0);
        ejecutar("2) Método synchronized",1);
        ejecutar("3) Bloque synchronized",2);
    }
}
