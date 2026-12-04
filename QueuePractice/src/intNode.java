public class intNode
{
    private int data;
    private intNode next;       // self reference

    // Default constructor
    public intNode()
    {
        data = 0;
        next = null;
    }

    // Parameterized constructor
    public intNode(int d)
    {
        data = d;
        next = null;
    }

    // Setter for data
    public void setdata(int d)
    {
        data = d;
    }

    // Getter for data
    public int getdata()
    {
        return data;
    }

    // Setter for next
    public void setnext(intNode n)
    {
        next = n;
    }

    // Getter for next
    public intNode getnext()
    {
        return next;
    }
}


// Linked List class
class LinkedList1
{
    private intNode head;

    // Constructor
    public LinkedList1()
    {
        head = null;
    }

    // Setter for head
    public void setHead(intNode h)
    {
        head = h;
    }

    // Getter for head
    public intNode getHead()
    {
        return head;
    }


    // Insert at last
    public void InsertLast(int d)
    {
        intNode newnode = new intNode(d);

        // If list is empty
        if(head == null)
        {
            head = newnode;
            return;
        }

        intNode iter = head;

        // Go to last node
        while(iter.getnext() != null)
        {
            iter = iter.getnext();
        }

        // Attach new node
        iter.setnext(newnode);
    }


    // Insert at first
    public void insertFirst(int d)
    {
        intNode newnode = new intNode(d);

        // If list is empty
        if(head == null)
        {
            head = newnode;
            return;
        }

        // New node points to old head
        newnode.setnext(head);

        // Head becomes new node
        head = newnode;
    }


    // Display linked list
    public void display()
    {
        if(head == null)
        {
            System.out.println("List is empty");
            return;
        }

        intNode iter = head;

        while(iter != null)
        {
            System.out.print(iter.getdata() + " -> ");
            iter = iter.getnext();
        }

        System.out.println("null");
    }


    // Delete first node
    public int deleteFirst()
    {
        if(head == null)
        {
            System.out.println("List is empty");
            return -1;
        }

        intNode deletable = head;

        int d = head.getdata();

        // Move head to second node
        head = head.getnext();

        // Remove link from deleted node
        deletable.setnext(null);

        return d;
    }

//insert byPos
public int insertbypos(int d, int pos) {
	intNode newnode = new intNode(d);
	if(head==  null) {
		head=newnode;
		return -999;
		
	}
	if(pos==1) {
		insertFirst(d);
		return d ;
	}
	intNode iter= head;
	for(int i=1; i<pos-1 && iter.getnext()!=null; i++)
		iter=iter.getnext();
	newnode.setnext(iter.getnext());
	iter.setnext(newnode);
	return d;
	
}
// DeleteLast
public int deleteLast() {
	if(head==null) {
		System.out.println("\n list is empty");
		return -999;
	}
	if(head.getnext()==null) {
		int d= head.getdata();
		head=null;
		return d;
	}
	intNode iter = head;
	int d;
	while(iter.getnext().getnext()!=null) 
		iter = iter.getnext();
		d= iter.getnext().getdata();
		iter.setnext(null);
		return d;
	}
public int deletebypos(int pos) {
	if(head ==null) {
		return -99;
		
	}
	if(pos==1) {
		return deleteFirst();
	}
	intNode iter=head;
	intNode deletable;
	int i,d;
	for( i=1; i<pos-1 && iter.getnext()!=null; i++) 
		iter= iter.getnext();
		if(iter.getnext()!=null);
		deletable = iter.getnext();
		iter.setnext(deletable.getnext());
		d= deletable.getdata();
		deletable =null;
		return d;
		
	}
    public void insertbefore(int d, int before) {
    	intNode newnode= new intNode(d);
    	if(head==null) {
    		System.out.println("empty...");
    		return;
    	}
    	if(head.getdata()==before) {
    		insertFirst(d);
    		return;
    	}
    	intNode iter = head;
    	while((iter.getnext()!=null) && (iter.getnext().getdata()!=before));
    	newnode.setnext(iter.getnext());
    	iter.setnext(newnode);
    }
    public void reverse() {
    	intNode curr, prev, next;
    	prev=null;
    	curr=head;
    	while(curr!=null) {
    		next=curr.getnext();
    		curr.setnext(prev);
    		prev=curr;
    		curr=next;
    	}
    	head=prev;
    }

	
}



    
   