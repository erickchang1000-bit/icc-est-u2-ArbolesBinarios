import java.util.Random;
import structures.trees.IntTree;
import trees.BinaryTree;
import models.Person;

public class App {

    public static void main(String[] args) throws Exception {

        runIntTree();
        runIntComparativaPesos();
        runPersonTree();
    }

    private static void runIntTree() {

        IntTree arbolNumeros = new IntTree();

        arbolNumeros.insert(10);
        arbolNumeros.insert(5);
        arbolNumeros.insert(3);
        arbolNumeros.insert(8);
        arbolNumeros.insert(20);
        arbolNumeros.insert(15);

        System.out.println("=== PRE ORDER ===");
        arbolNumeros.preOrder();

        System.out.println("=== IN ORDER ===");
        arbolNumeros.inOrder();

        System.out.println("=== POST ORDER ===");
        arbolNumeros.posOrder();

        System.out.println("=== NIVELES ===");
        arbolNumeros.niveles();

        System.out.println("Altura del árbol: " + arbolNumeros.getAltura());
        System.out.println("Peso del árbol: " + arbolNumeros.getPeso());
    }

    private static void runIntComparativaPesos() {

        IntTree tree = new IntTree();
        Random random = new Random();

        final int TOTAL_NODOS = 50_000;
        final int MIN = 1;
        final int MAX = 50_000;

        for (int i = 0; i < TOTAL_NODOS; i++) {
            int value = random.nextInt(MAX - MIN + 1) + MIN;
            tree.insert(value);
        }

        long inicio = System.nanoTime();
        int peso = tree.getPeso();
        long fin = System.nanoTime();

        double tiempoMs = (fin - inicio) / 1_000_000.0;

        System.out.println("Cantidad de nodos insertados: " + TOTAL_NODOS);
        System.out.println("Peso del árbol: " + peso);
        System.out.println("Tiempo getPeso(): " + tiempoMs + " ms");
    }

    private static void runPersonTree() {

        BinaryTree<Person> personTree = new BinaryTree<>();

        personTree.insert(new Person("Alice", 30));
        personTree.insert(new Person("Bob", 25));
        personTree.insert(new Person("Diego", 35));
        personTree.insert(new Person("Rafael", 28));

        System.out.println("=== PERSON PRE ORDER ===");
        personTree.preOrder();

        System.out.println("=== PERSON IN ORDER ===");
        personTree.inOrder();

        System.out.println("=== PERSON POST ORDER ===");
        personTree.posOrder();
    }
}