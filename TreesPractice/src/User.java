
public class User {
	// Main class

	    public static void main(String args[]) {

	        BinaryTree2 bt = new BinaryTree2();
	        BinaryTree2 bt2 = new BinaryTree2();

	        // Level order insertion
	        bt.insertlevel(10);
	        bt.insertlevel(23);
	        bt.insertlevel(30);
	        bt.insertlevel(43);
	        bt.insertlevel(50);
	        bt.insertlevel(33);
	        bt.insertlevel(70);
	        bt.insertlevel(90);
	        bt2.insertlevel(10);
	        bt2.insertlevel(20);
	        bt2.insertlevel(30);
	        bt2.insertlevel(40);
	        bt2.insertlevel(50);
	        
	        if (bt.compare(bt.getroot(), bt2.getroot())) {
	            System.out.println("Trees are same");
	        }
	        else {
	            System.out.println("Trees are different");
	        }

	        System.out.println("Preorder:");

	        bt.preorder(bt.getroot());
	       // bt.insertdisplay();

	        System.out.println("Inorder:");

	        bt.inorder(bt.getroot());
	       // bt.insertdisplay();

	        System.out.println("Postorder:");

	        bt.postorder(bt.getroot());
	      //  bt.insertdisplay();
	        System.out.println("all leafnodes ...");
	        bt.printLeaf(bt.getroot());
	        System.out.println("Nonleaf nodes..");
	        bt.printNonLeaf(bt.getroot());
	        System.out.println("sum of all leaf nodes..");
	        System.out.println("sum=" + bt.sumleaf);
	        System.out.println("sum of all Non leaf..");
	        System.out.println("sumNonleaf =" + bt.sumNonleaf);
	        
	        System.out.println("max value.." );
	        System.out.println(bt.findMax(bt.getroot()));
	        System.out.println("Min Value...");
	        System.out.println(bt.findMin(bt.getroot()));
	        
	        System.out.println("Even no are..");
	        bt.EvenNo(bt.getroot());
	        System.out.println("odd no are..");
	        bt.oddNo(bt.getroot());
	        
	       
	        
	        
	    }
	}

