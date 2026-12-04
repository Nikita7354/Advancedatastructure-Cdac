
public class MainMethodBst {

	    public static void main(String args[]) {

	        BST tree = new BST();

	        // Insert elements
	        tree.insert(50);
	        tree.insert(30);
	        tree.insert(70);
	        tree.insert(20);
	        tree.insert(40);
	        tree.insert(60);
	        tree.insert(80);


	        // Inorder
	        System.out.println("Inorder:");

	        tree.inorder(tree.getroot());


	        // Preorder
	        System.out.println("\nPreorder:");

	        tree.preorder(tree.getroot());


	        // Postorder
	        System.out.println("\nPostorder:");

	        tree.postorder(tree.getroot());


	        // Search
	        int d = 60;

	        BSTNode result = tree.search(tree.getroot(), d);

	        if (result != null) {

	            System.out.println("\nElement found: " + result.getdata());

	        } else {

	            System.out.println("\nElement not found");
	        }
	    }
	
	}





