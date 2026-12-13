package UT2.ej2;

public class Main {
    private static final long CRUCE=500, CARGA=1500;
    private static class Puente {
        synchronized void cruzar(String nombre,int faseInicio,int faseFin)throws InterruptedException{
            System.out.println(nombre+" ("+faseInicio+") PUENTE Comienzo cruzar");
            Thread.sleep(CRUCE);
            System.out.println(nombre+" ("+faseFin+") PUENTE Fin cruzar");
        }
    }
    private static class Excavadora {
        synchronized void cargar(String nombre)throws InterruptedException{
            System.out.println(nombre+" (5) Escabadora "+nombre+" cargando");
            Thread.sleep(CARGA);
            System.out.println(nombre+" (6) Escabadora "+nombre+" Fin carga");
        }
    }
    private static class Camion extends Thread {
        private final Puente puente;private final Excavadora excavadora;private final long limite;private int viajes;
        Camion(String nombre,Puente p,Excavadora e,long limite){super(nombre);puente=p;excavadora=e;this.limite=limite;}
        public void run(){
            try{
                while(System.currentTimeMillis()<limite){
                    System.out.println(getName()+" (1) Esperando derecha para cruzar puente");
                    puente.cruzar(getName(),2,3);
                    System.out.println(getName()+" (4) Esperando izquierda para cargar");
                    excavadora.cargar(getName());
                    System.out.println(getName()+" (7) Esperando izquierda para cruzar puente");
                    puente.cruzar(getName(),8,9);
                    System.out.println(getName()+" (10) Descargando camión");
                    viajes++;
                }
            }catch(InterruptedException ex){Thread.currentThread().interrupt();}
            finally{System.out.println(">>> Hilo "+getName()+" ha finalizado su ejecución (viajes completados: "+viajes+").");}
        }
        int getViajes(){return viajes;}
    }
    public static void main(String[] args)throws InterruptedException{
        long duracion=args.length>0?Long.parseLong(args[0]):8000;
        int n=args.length>1?Integer.parseInt(args[1]):5;
        if(duracion<1||n<1)throw new IllegalArgumentException("Duración y camiones deben ser positivos");
        Puente p=new Puente();Excavadora e=new Excavadora();long limite=System.currentTimeMillis()+duracion;
        Camion[] cs=new Camion[n];
        System.out.println("=== EJERCICIO 2: MINERA AGUAS CLARAS ===");
        for(int i=0;i<n;i++){cs[i]=new Camion("C_Camion"+(i+1),p,e,limite);cs[i].start();}
        Thread.sleep(Math.max(0,limite-System.currentTimeMillis()));
        System.out.println("--- TIEMPO CUMPLIDO: No se permiten nuevos viajes ---");
        System.out.println("--- FINALIZANDO LOS VIAJES PENDIENTES ---");
        for(Camion c:cs)c.join();
        int total=0;for(Camion c:cs)total+=c.getViajes();
        System.out.println("--- SIMULACIÓN FINALIZADA (Total cargas transportadas: "+total+") ---");
    }
}
