import java.util.Scanner;

public class Graphdemo {

		public static void main(String[] args) {
			int choice,origin,destin;
			myGraph g=new myGraph(5);
			g.create_graph();
			Scanner sc=new Scanner(System.in);
			
			{
				System.out.print("1.Insert an edge\n");
				System.out.print("2.Delete an edge\n");
				System.out.print("3.Display\n");
				System.out.print("4.Exit\n");
				System.out.print("Enter your choice : ");
				choice = sc.nextInt();

				switch(choice)
				{
				 case 1:
					System.out.print("Enter an edge to be inserted : ");
					origin = sc.nextInt();
					destin = sc.nextInt();
					g.insert_edge(origin,destin);
					break;
				 case 2:
					System.out.print("Enter an edge to be deleted : ");
					origin = sc.nextInt();
					destin = sc.nextInt();
					g.del_edge(origin,destin);
					break;
				 case 3:
					g.display();
					break;
				 case 4:
					break;
				 default:
					System.out.print("Wrong choice\n");
					break;
				 }/*End of switch*/
			}while(choice!=4);/*End of while*/
	        sc.close();
		}

	
	}




