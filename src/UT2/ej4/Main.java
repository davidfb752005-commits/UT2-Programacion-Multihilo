package UT2.ej4;

import java.util.Random;

public class Main {
    private static final int ZONAS=20, OPCIONES=10;
    private static class Registro {
        private final int[] zonas=new int[ZONAS], respuestas=new int[OPCIONES];
        void registrar(int zona,String respuesta){
            synchronized(zonas){zonas[zona]++;}
            int indice=respuesta==null?9:Integer.parseInt(respuesta.substring(10))-1;
            synchronized(respuestas){respuestas[indice]++;}
        }
        int[] zonas(){synchronized(zonas){return zonas.clone();}}
        int[] respuestas(){synchronized(respuestas){return respuestas.clone();}}
    }
    private static class Encuestador extends Thread {
        private final int zona;private final Registro registro;
        Encuestador(int z,Registro r){super("Encuestador-zona_"+(z+1));zona=z;registro=r;}
        public void run(){
            Random random=new Random();int n=100+random.nextInt(101);
            for(int i=0;i<n;i++){int op=random.nextInt(OPCIONES);registro.registrar(zona,op==9?null:"respuesta_"+(op+1));}
            System.out.println(getName()+" finalizado.");
        }
    }
    public static void main(String[] args)throws InterruptedException{
        Registro r=new Registro();Encuestador[] hilos=new Encuestador[ZONAS];
        System.out.println("=== EJERCICIO 4: RECUENTO CONCURRENTE ===");
        for(int i=0;i<ZONAS;i++){hilos[i]=new Encuestador(i,r);hilos[i].start();}
        for(Encuestador h:hilos)h.join();
        int[] z=r.zonas(),v=r.respuestas();int tz=0,tv=0;
        System.out.println("\n=== RESULTADOS POR ZONA ===");
        for(int i=0;i<ZONAS;i++){System.out.printf("zona_%d : %d%n",i+1,z[i]);tz+=z[i];}
        System.out.println("TOTAL ZONAS: "+tz);
        System.out.println("\n=== RESULTADOS POR RESPUESTA ===");
        System.out.println("NS/NC : "+v[9]);tv+=v[9];
        for(int i=0;i<9;i++){System.out.printf("respuesta_%d : %d%n",i+1,v[i]);tv+=v[i];}
        System.out.println("TOTAL RESPUESTAS: "+tv);
        System.out.println("¿Coinciden ambos totales? "+(tz==tv));
    }
}
