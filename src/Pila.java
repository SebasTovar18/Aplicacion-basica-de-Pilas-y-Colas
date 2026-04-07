import java.util.Stack;

public class Pila {
    public static void main(String[] args) {

        Stack<String> pila = new Stack<>();

        // Agregar acciones
        pila.push("Abrir archivo");
        pila.push("Editar texto");
        pila.push("Cambiar color");
        pila.push("Insertar imagen");

        System.out.println("========= PILA INICIAL =========");
        mostrarPila(pila);

        System.out.println("\n>>>> DESHACIENDO ACCIONES <<<<");

        String a1 = pila.pop();
        String a2 = pila.pop();

        System.out.println("Eliminadas: " + a1 + " | " + a2);

        System.out.println("\n========= PILA FINAL =========");
        mostrarPila(pila);
    }

    // Método para mostrar la pila en forma vertical
    public static void mostrarPila(Stack<String> pila) {
        for (int i = pila.size() - 1; i >= 0; i--) {
            System.out.println("| " + pila.get(i) + " |");
            System.out.println("---------------");
        }
        System.out.println("      ↑ TOPE");
        /*
        La pila funciona con el principio:
        LIFO (Last In, First Out)
        (Último en entrar, primero en salir)

        La última acción realizada es la primera en deshacerse
        Ideal para funciones como "Deshacer"
         */
    }
}