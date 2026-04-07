import java.util.LinkedList;
import java.util.Queue;

public class Cola {
    public static void main(String[] args) {

        Queue<String> cola = new LinkedList<>();

        cola.add("Carlos");
        cola.add("María");
        cola.add("Luisa");
        cola.add("Pedro");

        System.out.println("=============== COLA INICIAL ===============");
        System.out.println(cola);
        System.out.println("---------------------------------\n");

        System.out.println(">>>> ATENDIENDO ESTUDIANTES <<<<");

        String s1 = cola.poll();
        String s2 = cola.poll();

        System.out.println("---------------------------------");
        System.out.println("Salieron: " + s1 + " | " + s2);
        System.out.println("---------------------------------\n");

        System.out.println("=============== COLA ACTUAL ===============");
        System.out.println(cola);
        System.out.println("---------------------------------\n");

        cola.add("Andrés");

        System.out.println(">>>> LLEGA NUEVO ESTUDIANTE <<<<");
        System.out.println("Se agregó: Andrés\n");

        System.out.println("===============COLA FINAL ================");
        System.out.println(cola);
        System.out.println("==========================================");
    /*
    La cola funciona con el principio:

    FIFO (First In, First Out)
    (Primero en entrar, primero en salir)

    El primero que llega es el primero en ser atendido
    Se usa en turnos, filas, sistemas de atención
     */
    }
}