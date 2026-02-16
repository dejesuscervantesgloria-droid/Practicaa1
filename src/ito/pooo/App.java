package ito.pooo;

public class App {
    static Mascota mascota;

    static void run(){

        mascota = new Mascota(  "Satur",  2, "perro",  "chihuahua");
        System.out.println(mascota);
        mascota.cumpleAños();
        System.out.println("Despues de cumplir años: " + mascota);

    }
    public static void main (String [] args){
        run();
    }
}
