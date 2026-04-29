package Test;

import model.Association;
import tree.BinaryTree;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DiccionarioTest {

    @Test
    public void testInsertAndSearch() {

        BinaryTree<Association<String, String>> tree = new BinaryTree<>();

        tree.insert(new Association<>("cat", "gato"));
        tree.insert(new Association<>("dog", "perro"));
        tree.insert(new Association<>("apple", "manzana"));

        // ✔ EXISTEN
        assertNotNull(tree.search(new Association<>("cat", "")));
        assertNotNull(tree.search(new Association<>("dog", "")));
        assertNotNull(tree.search(new Association<>("apple", "")));

        // ✔ NO EXISTE
        assertNull(tree.search(new Association<>("car", "")));
    }
}
