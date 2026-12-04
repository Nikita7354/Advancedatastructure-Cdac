
public class intNode {
	    private int data;
	    private intNode last;       // self reference

	    // Default constructor
	    public intNode()
	    {
	        data = 0;
	        last = null;
	    }

	    // Parameterized constructor
	    public intNode(int d)
	    {
	        data = d;
	        last = null;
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
	        last = n;
	    }

	    // Getter for next
	    public intNode getnext()
	    {
	        return last;
	    }
	}
class Circularlist{
	private intNode last;
	
	public Circularlist() {
		last=null;
	}
	public void insertFirst(int d) {
		intNode newnode = new intNode(d);
		if(last==null) {
			last=newnode;
			last.setnext(last);
			return;
		}
		newnode.setnext(last.getnext());
		last.setnext(newnode);
		return;
	}
	public void display() {
		if(last==null) {
			System.out.println("empty...");
			return;
		}
		intNode iter = last.getnext();
		do {
			System.out.println(" "+ iter.getdata());
			iter= iter.getnext();
		}while(iter!=last.getnext());
		return;
		
	}
	
}





