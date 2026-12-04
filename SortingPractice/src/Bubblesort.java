
public class Bubblesort {
	public static void main(String args[]) {
		int i, arr[]= {40,20,50,60,10,30}, temp ;
		for( i=arr.length-1; i>0; i--) {
			int flag=0;
			for(int j=0; j<i; j++) {
				if(arr[j]>arr[j+1]) {
				temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]= temp;
				flag=1;		
				
			}	
			}
		if(flag==0)break;
		}
		System.out.println("sorted array...");
		
		for(i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

}
