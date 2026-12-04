public class BTNode2 {

    private int data;
    private BTNode2 left, right;

    // Default constructor
    public BTNode2() {
        data = 0;
        left = null;
        right = null;
    }

    // Parameterized constructor
    public BTNode2(int d) {
        data = d;
        left = null;
        right = null;
    }

    // Getter
    public int getdata() {
        return data;
    }

    public BTNode2 getleft() {
        return left;
    }

    public BTNode2 getright() {
        return right;
    }

    // Setter
    public void setdata(int d) {
        data = d;
    }

    public void setleft(BTNode2 l) {
        left = l;
    }

    public void setright(BTNode2 r) {
        right = r;
    }
}


// Queue class
class BTNode2Queue {

    BTNode2 arr[];
    int front, rear;

    public BTNode2Queue(int size) {
        arr = new BTNode2[size];
        front = -1;
        rear = -1;
    }

    public boolean isEmpty() {
        return front == -1 || front > rear;
    }

    public void insert(BTNode2 n) {

        if (rear == arr.length - 1)
            return;

        if (front == -1)
            front = 0;

        rear++;
        arr[rear] = n;
    }

    public BTNode2 del() {

        if (isEmpty())
            return null;

        BTNode2 temp = arr[front];
        front++;

        return temp;
    }
}


// Binary Tree class
class BinaryTree2 {
	int sumleaf=0;
	int sumNonleaf=0;

    BTNode2 root;

    public BinaryTree2() {
        root = null;
    }

    // Level order insertion
    public void insertlevel(int d) {

        BTNode2 newnode = new BTNode2(d);

        // If tree is empty
        if (root == null) {

            root = newnode;

            return;
        }

        // Create queue
        BTNode2Queue q = new BTNode2Queue(25);

        // Put root in queue
        q.insert(root);

        // Continue until empty
        while (!q.isEmpty()) {

            BTNode2 iter = q.del();

            // Check left
            if (iter.getleft() == null) {

                iter.setleft(newnode);

                return;

            } else {

                q.insert(iter.getleft());
            }

            // Check right
            if (iter.getright() == null) {

                iter.setright(newnode);

                return;

            } else {

                q.insert(iter.getright());
            }
        }
    }
    public void insertdisplay() {

        if (root == null) {
            System.out.println("empty...");
            return;
        }

        BTNode2 iter = root;

        BTNode2Queue q = new BTNode2Queue(25);

        q.insert(iter);

        while (!q.isEmpty()) {

            iter = q.del();

            System.out.println(iter.getdata());

            if (iter.getleft() != null)
                q.insert(iter.getleft());

            if (iter.getright() != null)
                q.insert(iter.getright());
        }
    }
    public void printLeaf(BTNode2 root) {
    	if(root==null) 
    		return;
    	if(root.getleft()==null && root.getright()==null) {
    		System.out.println(root.getdata());
    		 sumleaf= sumleaf+ root.getdata();
   
    }
    	printLeaf(root.getleft());
    	printLeaf(root.getright());
    }
    public void printNonLeaf(BTNode2 root) {
    	if(root==null) 
    		return;
    		if(root.getleft()!=null || root.getright()!=null) {
    			System.out.println(root.getdata());
    			sumNonleaf= sumNonleaf+ root.getdata();
    		
    }
    		
    		printNonLeaf(root.getleft());
    		printNonLeaf(root.getright());
    	
    }
    public int findMax(BTNode2 root) {
    	if(root==null) {
    		return Integer.MIN_VALUE;
    	}
    	int leftmax= findMax(root.getleft());
    	int rightmax = findMax(root.getright());
    	
    	int max= root.getdata();
    	if(leftmax>max) {
    		max=leftmax;	
    	}
    	if(rightmax> max) {
    		max=rightmax;
    	}
    	return max;
    }
    public int findMin(BTNode2 root) {
    	if(root==null) {
    		return Integer.MAX_VALUE;
    	}
    	int leftmin = findMin(root.getleft());
    	int rightmin = findMin(root.getright());
    	
    	int min = root.getdata();
    	if(leftmin<min) {
    		min=leftmin;
    	}
    	if(rightmin <min) {
    		min=rightmin;
    	}
    	return min;

    	
    }
    public void EvenNo(BTNode2 root) {
    	if(root==null) {
    		return ;
    	}
    	if(root.getdata()%2==0) {
    		System.out.println(root.getdata());
    	
    }
    EvenNo(root.getleft());
    EvenNo(root.getright());
    }
    public void oddNo(BTNode2 root) {
    	if(root==null) {
    		return ;
    	}
    	if(root.getdata()%2!=0) {
    		System.out.println(root.getdata());
    	
    }
    oddNo(root.getleft());
    oddNo(root.getright());
    }
    public boolean compare(BTNode2 root1 , BTNode2 root2) {
    	if(root1==null && root2==null) {
    		return true;
    	}
    	if(root1==null || root2==null) {
    		return false;
    	}
    	if(root1.getdata()!=root2.getdata()) {
    		return false;
    	}
    	return compare(root1.getleft(),root2.getleft()) && compare(root1.getright(),root2.getright());
    }

    // Preorder
    public void preorder(BTNode2 root) {

        if (root == null)
            return;

        System.out.println(root.getdata());

        preorder(root.getleft());

        preorder(root.getright());
    }

    // Inorder
    public void inorder(BTNode2 root) {

        if (root == null)
            return;

        inorder(root.getleft());

        System.out.println(root.getdata());

        inorder(root.getright());
    }

    // Postorder
    public void postorder(BTNode2 root) {

        if (root == null)
            return;

        postorder(root.getleft());

        postorder(root.getright());

        System.out.println(root.getdata());
    }

    public BTNode2 getroot() {

        return root;
    }
}


