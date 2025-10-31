public class BST { 
class Node { 
int data; 
Node left, right; 
Node(int value) { 
data = value; 
left = right = null; 
} 
} 
Node root; 
BST() { 
root = null; 
} 
void insert(int value) { 
root = insertRec(root, value); 
} 
Node insertRec(Node root, int value) { 
        if (root == null) { 
            root = new Node(value); 
            return root; 
        } 
        if (value < root.data) 
            root.left = insertRec(root.left, value); 
        else if (value > root.data) 
            root.right = insertRec(root.right, value); 
        return root; 
    } 
 
    boolean search(int key) { 
        return searchRec(root, key); 
    } 
 
    boolean searchRec(Node root, int key) { 
        if (root == null) 
            return false; 
        if (root.data == key) 
            return true; 
        else if (key < root.data) 
            return searchRec(root.left, key); 
        else 
            return searchRec(root.right, key); 
    } 
 
    void delete(int key) { 
        root = deleteRec(root, key); 
    } 
 
    Node deleteRec(Node root, int key) { 
        if (root == null) 
            return root; 
 
        // Traverse to find the node 
        if (key < root.data) 
            root.left = deleteRec(root.left, key); 
        else if (key > root.data) 
            root.right = deleteRec(root.right, key); 
 
        else { 
 
            if (root.left == null) 
                return root.right; 
            else if (root.right == null) 
                return root.left; 
 
            root.data = minValue(root.right);  
            root.right = deleteRec(root.right, root.data); 
        } 
        return root; 
    } 
 
    int minValue(Node root) { 
        int minv = root.data; 
        while (root.left != null) { 
            minv = root.left.data; 
            root = root.left; 
        } 
        return minv; 
    } 
 
    void inorder() { 
        inorderRec(root); 
        System.out.println(); 
    } 
 
    void inorderRec(Node root) { 
        if (root != null) { 
            inorderRec(root.left); 
            System.out.print(root.data + " "); 
            inorderRec(root.right); 
        } 
    } 
 
 
    public static void main(String[] args) { 
        BST bst = new BST(); 
 
        bst.insert(50); 
        bst.insert(30); 
        bst.insert(20); 
        bst.insert(40); 
        bst.insert(70); 
        bst.insert(60); 
        bst.insert(80); 
 
        System.out.println("Inorder traversal of the BST:"); 
        bst.inorder(); 
 
    
        int keyToSearch = 40; 
        System.out.println("\nSearching for key: " + keyToSearch); 
        if (bst.search(keyToSearch)) 
            System.out.println(keyToSearch + " found in the BST."); 
        else 
            System.out.println(keyToSearch + " not found in the BST."); 
 
      
        int keyToDelete = 30; 
        System.out.println("\nDeleting key: " + keyToDelete); 
        bst.delete(keyToDelete); 
 
        System.out.println("Inorder traversal after deletion:"); 
        bst.inorder(); 
    } 
} 
    

