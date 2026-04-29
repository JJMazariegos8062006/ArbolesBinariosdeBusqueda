package tree;

public class BinaryTree<E extends Comparable<E>> {

    private class Node {
        E value;
        Node left, right;

        Node(E value) {
            this.value = value;
        }
    }

    private Node root;

    // INSERT
    public void insert(E value) {
        root = insertRec(root, value);
    }

    private Node insertRec(Node node, E value) {
        if (node == null) return new Node(value);

        if (value.compareTo(node.value) < 0) {
            node.left = insertRec(node.left, value);
        } else {
            node.right = insertRec(node.right, value);
        }

        return node;
    }

    // SEARCH
    public E search(E value) {
        return searchRec(root, value);
    }

    private E searchRec(Node node, E value) {
        if (node == null) return null;

        int cmp = value.compareTo(node.value);

        if (cmp == 0) return node.value;
        if (cmp < 0) return searchRec(node.left, value);
        else return searchRec(node.right, value);
    }

    // IN-ORDER
    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(Node node) {
        if (node != null) {
            inorderRec(node.left);
            System.out.println(node.value);
            inorderRec(node.right);
        }
    }
}