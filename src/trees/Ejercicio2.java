package trees;

import structures.node.Node;

public class Ejercicio2 {

    public Node<Integer> invert(Node<Integer> root) {
        return invertRecursivo(root);
    }

    private Node<Integer> invertRecursivo(Node<Integer> actual) {
        if (actual == null) {
            return null;
        }

        Node<Integer> temp = actual.getLeft();
        actual.setLeft(invertRecursivo(actual.getRight()));
        actual.setRight(invertRecursivo(temp));

        return actual;
    }

    public void printTree(Node<Integer> root) {
        printRec(root, 0);
    }

    private void printRec(Node<Integer> actual, int nivel) {
        if (actual == null) return;

        printRec(actual.getRight(), nivel + 1);

        // Oeee, cambiamos aquí a 4 espacios exactos por nivel
        for (int i = 0; i < nivel; i++) {
            System.out.print("    "); 
        }

        System.out.println(actual.getValue());

        printRec(actual.getLeft(), nivel + 1);
    }
}