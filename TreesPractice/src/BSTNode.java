

	public class BSTNode {

	    private int data;
	    private BSTNode left;
	    private BSTNode right;

	    // Default constructor
	    public BSTNode() {
	        data = 0;
	        left = null;
	        right = null;
	    }

	    // Parameterized constructor
	    public BSTNode(int d) {
	        data = d;
	        left = null;
	        right = null;
	    }

	    // Getters
	    public int getdata() {
	        return data;
	    }

	    public BSTNode getleft() {
	        return left;
	    }

	    public BSTNode getright() {
	        return right;
	    }

	    // Setters
	    public void setdata(int d) {
	        data = d;
	    }

	    public void setleft(BSTNode l) {
	        left = l;
	    }

	    public void setright(BSTNode r) {
	        right = r;
	    }
	}


	// ================= BST =================

	class BST {

	    private BSTNode root;

	    // Constructor
	    public BST() {
	        root = null;
	    }

	    // ================= INSERT =================

	    public void insert(int d) {

	        BSTNode newnode = new BSTNode(d);

	        // Tree empty
	        if (root == null) {
	            root = newnode;
	            return;
	        }

	        BSTNode iter = root;

	        while (true) {

	            // Go left
	            if (d < iter.getdata()) {

	                if (iter.getleft() == null) {
	                    iter.setleft(newnode);
	                    return;
	                }

	                iter = iter.getleft();
	            }

	            // Go right
	            else {

	                if (iter.getright() == null) {
	                    iter.setright(newnode);
	                    return;
	                }

	                iter = iter.getright();
	            }
	        }
	    }


	    // ================= SEARCH =================

	    public BSTNode search(BSTNode root, int d) {

	        // Not found
	        if (root == null) {
	            return null;
	        }

	        // Search left
	        if (d < root.getdata()) {

	            return search(root.getleft(), d);
	        }

	        // Search right
	        else if (d > root.getdata()) {

	            return search(root.getright(), d);
	        }

	        // Found
	        else {

	            return root;
	        }
	    }


	    // ================= INORDER =================
	    // Left -> Root -> Right

	    public void inorder(BSTNode root) {

	        if (root == null) {
	            return;
	        }

	        inorder(root.getleft());

	        System.out.println(root.getdata());

	        inorder(root.getright());
	    }


	    // ================= PREORDER =================
	    // Root -> Left -> Right

	    public void preorder(BSTNode root) {

	        if (root == null) {
	            return;
	        }

	        System.out.println(root.getdata());

	        preorder(root.getleft());

	        preorder(root.getright());
	    }


	    // ================= POSTORDER =================
	    // Left -> Right -> Root

	    public void postorder(BSTNode root) {

	        if (root == null) {
	            return;
	        }

	        postorder(root.getleft());

	        postorder(root.getright());

	        System.out.println(root.getdata());
	    }


	    // ================= GET ROOT =================

	    public BSTNode getroot() {
	        return root;
	    }
	}
	


	// ================= MAIN =================

	