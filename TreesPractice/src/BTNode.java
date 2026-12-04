
public class BTNode {
	private int data;
	private BTNode left, right;
	
	public BTNode() {
		data =0;
		left=null;
		right=null;
		
	}
	public BTNode(int d) {
		data=d;
		left=null;
		right=null;
	}
	public int getdata() {
		return data;
	}
	public BTNode getleft() {
		return left;
	}
	public BTNode getright() {
		return right;
	}
	public void setdata(int d) {
		data =d;
	}
	public void setleft(BTNode l) {
		left =l;
	}
	public void setright(BTNode r) {
		right=r;
	}
}
	
	class BinaryTree{
		BTNode root;
		public BinaryTree() {
			root=null;
		}
		public void setRoot(BTNode r) {
			root =r;
		}
		public BTNode getroot() {
			return root;
		}
		public BTNode createNode(int d) {
			return new BTNode (d);
		}
		public void preorder(BTNode root) {
			if(root==null) return;
			System.out.println(root.getdata());
			preorder(root.getleft());
			preorder(root.getright());
		}
		public void inorder(BTNode root) {
			if(root==null) return;
			inorder(root.getleft());	
			System.out.println(root.getdata());
			inorder(root.getright());
			
		}
		public void postorder(BTNode root) {
			if(root==null) return;
			inorder(root.getleft());
			inorder(root.getright());
			System.out.println(root.getdata());
		}
	
	public class userofBinaryTree{
		public static void main(String args[]) {
			BinaryTree bt = new BinaryTree();
			//bt.setRoot(bt.createNode(20));
			//bt.setRoot(bt.createNode(10));
			//bt.getroot().setright(bt.createNode(30));
			//bt.getroot().getleft().setleft(bt.createNode(40));
			bt.setRoot(bt.createNode(10));

			bt.getroot().setleft(bt.createNode(40));
			bt.getroot().getleft().setleft(bt.createNode(55));

			bt.getroot().setright(bt.createNode(30));
			bt.getroot().getleft().setright(bt.createNode(45));
			
System.out.println("preorder...");
			bt.preorder(bt.getroot());
			//bt.preorder(bt.getroot());
			System.out.println("inorder...");
			bt.inorder(bt.getroot());
			System.out.println("postorder....");
			bt.postorder(bt.getroot());
			
			
		}
		
	}
	}


