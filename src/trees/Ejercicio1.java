package trees;
import structures.node.Node;

public class Ejercicio1 {

    public void insert(int[] numeros) {
        BinaryTree<Integer> tree = new BinaryTree<>();

        for (int numero : numeros) {
            tree.insert(numero);
        }

        // --- 1. PARTE: ÁRBOL ORIGINAL ---
        System.out.println("Árbol original:");
        System.out.println("Imprimiendo el árbol:");
        // false significa que NO está invertido (imprime Derecha primero, luego Izquierda)
        printTreeRecursivo(tree.getRoot(), 0, false); 

        // --- 2. PARTE: ÁRBOL INVERTIDO ---
        System.out.println("Árbol invertido:");
        System.out.println("Imprimiendo el árbol:");
        // true significa que SÍ está invertido (imprime Izquierda primero, luego Derecha)
        printTreeRecursivo(tree.getRoot(), 0, true);
    }

    private void printTreeRecursivo(Node<Integer> actual, int nivel, boolean invertido) {
        if (actual == null) return;

        // Si invertido es false: procesa Derecha primero. Si es true: procesa Izquierda primero.
        if (!invertido) {
            printTreeRecursivo(actual.getRight(), nivel + 1, invertido);
        } else {
            printTreeRecursivo(actual.getLeft(), nivel + 1, invertido);
        }

        // Imprimir los 4 espacios correspondientes al nivel actual
        for (int i = 0; i < nivel; i++) {
            System.out.print("    ");
        }

        // Imprimir el valor del nodo
        System.out.println(actual.getValue());

        // Si invertido es false: procesa Izquierda al final. Si es true: procesa Derecha.
        if (!invertido) {
            printTreeRecursivo(actual.getLeft(), nivel + 1, invertido);
        } else {
            printTreeRecursivo(actual.getRight(), nivel + 1, invertido);
        }
    }
}