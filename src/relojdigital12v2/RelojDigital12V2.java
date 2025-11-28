package relojdigital12v2;

/**
 * Proyecto version 2 de RelojDisplay
 * Lizbeth Rodriguez Avelar
 */
public class RelojDigital12V2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        ClockDisplay12V2 reloj = new ClockDisplay12V2();

        System.out.println("Hora inicial: " + reloj.getTime());

        reloj.setTime(0,0);
        System.out.println("Medianoche: " + reloj.getTime());

        reloj.setTime(12,0);
        System.out.println("Mediodia: " + reloj.getTime());

        reloj.setTime(16,45);
        System.out.println("4:45 PM: " + reloj.getTime());

        reloj.setTime(23,59);
        System.out.println("Antes de medianoche: " + reloj.getTime());

        reloj.timeTick();
        System.out.println("Despues de un minuto: " + reloj.getTime());
    }
}
