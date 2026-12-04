
	public class LinkedListpractice1{	 
		 public static void main(String[] args)
		    {
		        LinkedList1 ll = new LinkedList1();

		        // Insert at last
		        ll.InsertLast(20);
		        ll.InsertLast(30);
		        ll.InsertLast(40);
		        ll.InsertLast(50);
		        ll.InsertLast(80);

		        System.out.println("After InsertLast:");
		        ll.display();

		        // Insert at first
		        ll.insertFirst(12);

		        System.out.println("After InsertFirst:");
		        ll.display();

		        // Delete first
		        int deleted = ll.deleteFirst();

		        System.out.println("Deleted element = " + deleted);

		        System.out.println("After DeleteFirst:");
		        ll.display();
		        
		        System.out.println("inserted by position");
		        int insertedvalue = ll.insertbypos(30, 2);
		        System.out.println( "inserted value=" + insertedvalue);
		        ll.display();
		        
		        System.out.println("deleted by Last");
		        ll.deleteLast();
		        ll.display();
		        
		        System.out.println("Deleted by pos");
		        ll.deletebypos(3);
		        ll.display();
		        
		        System.out.println("Inserted before....");
		        ll.insertbefore(25, 20);
		        ll.display();
		        System.out.println("reverse linkedlist..");
		        ll.reverse();
		        ll.display();
		        
		    }
		}
	


