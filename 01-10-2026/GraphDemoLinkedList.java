package for_DSA;

import java.util.Scanner;

//class Edge;

class Vertex  
{
	int info; 
	Vertex nextVertex;  /*next vertex in the linked list of vertices*/
	Edge firstEdge;  /*first Edge of the adjacency list of this vertex*/
};

class Edge   
{
	Vertex destVertex;  /*Destination vertex of the Edge*/
	Edge nextEdge; /*next Edge of the adjacency list*/
};

class GraphLL {
  Vertex start;	
	
	GraphLL()
	{
		start = null;
	}
	
	void insertVertex(int u)
	{
		Vertex tmp,ptr;
		tmp = new Vertex();
		tmp.info = u;
		tmp.nextVertex = null;
		tmp.firstEdge = null;

		if(start == null)
		{
			start = tmp;
			return;
		}
		ptr = start;
		while(ptr.nextVertex!=null)
			ptr = ptr.nextVertex;
		ptr.nextVertex = tmp;
	}/*End of insertVertex()*/
	
	void deleteVertex(int u)
	{
		Vertex tmp,q;
		Edge p,temporary;
		if(start == null) 
		{
			System.out.print("No vertices to be deleted\n");
			return;
		}
		if(start.info == u)/* Vertex to be deleted is first vertex of list*/
		{
			tmp = start;
			start = start.nextVertex;  
		}
		else /* Vertex to be deleted is in between or at last */
		{
	        q = start;
			while(q.nextVertex != null)
			{
				if(q.nextVertex.info == u)     
					break;			
				q = q.nextVertex;
			}
			if(q.nextVertex==null)
			{
				System.out.print("Vertex not found\n");
				return;
			}
			else
			{ 
				tmp = q.nextVertex;
				q.nextVertex = tmp.nextVertex;
			}
		}
		/*Before freeing the node tmp, free all edges going from this vertex */ 
		p = tmp.firstEdge;	
		while(p!=null)
		{
			temporary = p;
			p = p.nextEdge; 
			temporary=null;
		}	
		tmp=null;
	}/*End of deleteVertex()*/
	
	void deleteIncomingEdges(int u)
	{
		Vertex ptr;
		Edge q,tmp;
		
		ptr = start;
		while(ptr!=null)
		{
			if(ptr.firstEdge == null)   /*Edge list for vertex ptr is empty*/
			{
				ptr = ptr.nextVertex;
				continue; /* continue searching in other Edge lists */ 
			}	
			
			if(ptr.firstEdge.destVertex.info == u)
			{
				tmp = ptr.firstEdge;
				ptr.firstEdge = ptr.firstEdge.nextEdge;  
				tmp=null;
				continue; /* continue searching in other Edge lists */
			}
			q = ptr.firstEdge;
			while(q.nextEdge!= null)
			{
				if(q.nextEdge.destVertex.info == u) 
				{
					tmp = q.nextEdge;
					q.nextEdge = tmp.nextEdge;
					tmp=null;
					continue;
				}
				q = q.nextEdge;
			}
			ptr = ptr.nextVertex;
		}/*End of while*/

	}/*End of deleteIncomingEdges()*/


	Vertex findVertex(int u)
	{
		Vertex ptr,loc;
		ptr = start;
		while(ptr!=null)
		{
			if(ptr.info == u )
			{
				loc = ptr;
				return loc;
			}
			else
				ptr = ptr.nextVertex;
		}
		loc = null;
		return loc;
	}/*End of findVertex()*/

	void insertEdge(int u,int v)
	{
		Vertex locu,locv;
		Edge ptr,tmp;

		locu = findVertex(u);
		locv = findVertex(v);

		if(locu == null )
		{
			System.out.print("Start vertex not present, first insert vertex \n");
			return;
		}
		if(locv == null )
		{
			System.out.print("End vertex not present, first insert vertex %d\n");
			return;
		}
		tmp = new Edge();
		tmp.destVertex = locv;
		tmp.nextEdge = null;

		if(locu.firstEdge == null)   
		{
			 locu.firstEdge = tmp;
	         return;
		}
		ptr = locu.firstEdge;
		while(ptr.nextEdge!=null)
			ptr = ptr.nextEdge;
		ptr.nextEdge = tmp;

	}/*End of insertEdge()*/

	void deleteEdge(int u,int v)
	{
		Vertex locu;
		Edge tmp,q;
		
		locu = findVertex(u);

		if(locu == null )
		{
			System.out.print("Start vertex not present\n");
			return;
		}
		if(locu.firstEdge == null)
		{
			System.out.print("Edge not present\n");
			return;
		}
	    
		if(locu.firstEdge.destVertex.info == v)
		{
			tmp = locu.firstEdge;
			locu.firstEdge = locu.firstEdge.nextEdge;  
			tmp=null;
			return;
		}
		q = locu.firstEdge;
		while(q.nextEdge != null)
		{
			if(q.nextEdge.destVertex.info == v)  
			{
				tmp = q.nextEdge;
				q.nextEdge = tmp.nextEdge;
				tmp = null;
				return;
			}
			q = q.nextEdge;
		}/*End of while*/
		
		System.out.print("This Edge not present in the graph\n");
	}/*End of deleteEdge()*/

	void display()
	{
		Vertex ptr;
		Edge q;

		ptr = start;
		while(ptr!=null)
		{
			System.out.print("     "+ptr.info);
			q = ptr.firstEdge;
			while(q!=null)
			{
				System.out.print("  "+q.destVertex.info);
				q = q.nextEdge;
			}
			System.out.print("\n");
			ptr = ptr.nextVertex;
		 }
	}/*End of display()*/
  
}

public class GraphDemoLinkedList {

	public static void main(String[] args) {
		int choice,u,origin,destin;
		GraphLL glst = new GraphLL();
		Scanner sc=new Scanner(System.in);
		do
		{
			System.out.print("1.Insert a Vertex\n");
			System.out.print("2.Insert an Edge\n");
			System.out.print("3.Delete a Vertex\n");
			System.out.print("4.Delete an Edge\n");
			System.out.print("5.Display\n");
			System.out.print("6.Exit\n");
			System.out.print("Enter your choice : ");
			choice = sc.nextInt();
				
			switch(choice)
			{
			 case 1:
				System.out.print("Enter a vertex to be inserted : ");
				u= sc.nextInt();
				glst.insertVertex(u);
				break;
			 case 2:
				System.out.print("Enter an Edge to be inserted : ");
				origin=sc.nextInt();
				destin = sc.nextInt();
				glst.insertEdge(origin,destin);
				break;
			 case 3:
				System.out.print("Enter a vertex to be deleted : ");
				u=sc.nextInt();
				/*This function deletes all edges coming to this vertex*/
				glst.deleteIncomingEdges(u);
				/*This function deletes the vertex from the vertex list*/
				glst.deleteVertex(u);
				break;
			 case 4:
				System.out.print("Enter an edge to be deleted : ");
				origin = sc.nextInt();
				destin = sc.nextInt();
				glst.deleteEdge(origin,destin);
				break;
			 case 5:
				glst.display();
				
				break;
			 case 6:
				break;
			 default:
				System.out.print("Wrong choice\n");
				break;
			 }/*End of switch*/
		}while(choice!=6);/*End of while*/

	}

}
