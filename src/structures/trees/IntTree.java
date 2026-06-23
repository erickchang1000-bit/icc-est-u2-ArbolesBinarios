package structures.trees;

import structures.node.Node;
import java.util.LinkedList;
import java.util.Queue;

public class IntTree {

    private Node<Integer> root;

    public IntTree() {
        this.root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public Node<Integer> getRoot() {
        return root;
    }

    public void setRoot(Node<Integer> node) {
        this.root = node;
    }

    public void setRoot(Integer value) {
        this.root = new Node<>(value);
    }

    public void insert(Integer value) {
        Node<Integer> node = new Node<>(value);
        root = insertRecursivo(root, node);
    }

    public void insert(Node<Integer> node) {
        root = insertRecursivo(root, node);
    }

    private Node<Integer> insertRecursivo(Node<Integer> actual, Node<Integer> nodeInsertar) {
        if (actual == null) {
            return nodeInsertar;
        }

        if (actual.getValue().compareTo(nodeInsertar.getValue()) > 0) {
            actual.setLeft(insertRecursivo(actual.getLeft(), nodeInsertar));
        } else {
            actual.setRight(insertRecursivo(actual.getRight(), nodeInsertar));
        }

        return actual;
    }

    // PREORDER
    public void preOrder() {
        preOrderRecursivo(root);
        System.out.println();
    }

    private void preOrderRecursivo(Node<Integer> actual) {
        if (actual == null) return;

        System.out.print(actual.getValue() + " ");
        preOrderRecursivo(actual.getLeft());
        preOrderRecursivo(actual.getRight());
    }

    // INORDER
    public void inOrder() {
        inOrderRecursivo(root);
        System.out.println();
    }

    private void inOrderRecursivo(Node<Integer> actual) {
        if (actual == null) return;

        inOrderRecursivo(actual.getLeft());
        System.out.print(actual.getValue() + " ");
        inOrderRecursivo(actual.getRight());
    }

    // POSTORDER
    public void posOrder() {
        posOrderRecursivo(root);
        System.out.println();
    }

    private void posOrderRecursivo(Node<Integer> actual) {
        if (actual == null) return;

        posOrderRecursivo(actual.getLeft());
        posOrderRecursivo(actual.getRight());
        System.out.print(actual.getValue() + " ");
    }

    // POR NIVELES
    public void niveles() {
        if (root == null) return;

        Queue<Node<Integer>> cola = new LinkedList<>();
        cola.add(root);

        while (!cola.isEmpty()) {
            Node<Integer> actual = cola.poll();

            System.out.print(actual.getValue() + " ");

            if (actual.getLeft() != null)
                cola.add(actual.getLeft());

            if (actual.getRight() != null)
                cola.add(actual.getRight());
        }

        System.out.println();
    }

    // ALTURA
    public int getAltura() {
        return alturaRecursiva(root);
    }

    private int alturaRecursiva(Node<Integer> actual) {
        if (actual == null) return 0;

        int izq = alturaRecursiva(actual.getLeft());
        int der = alturaRecursiva(actual.getRight());

        return Math.max(izq, der) + 1;
    }

    // PESO
    public int getPeso() {
        return pesoRecursivo(root);
    }

    private int pesoRecursivo(Node<Integer> actual) {
        if (actual == null) return 0;

        return 1 + pesoRecursivo(actual.getLeft())
                 + pesoRecursivo(actual.getRight());
    }
}