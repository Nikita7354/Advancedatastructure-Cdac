
public class SelectionSort {
public static void main(String args[]) {
	int i, j, temp, min;
	int arr[]= {10, 20, 80, 70, 50, 40, 30,100};
	for(i=0; i<arr.length-1; i++) {
		min =i;
		for(j=i+1; j<arr.length; j++) {
			if(arr[min]>arr[j]) {
				min=j;
			}
		}
			if(min!=i) {
				temp=arr[min];
				arr[min]=arr[i];
				arr[i]=temp;
			}
	}
		
System.out.println("sorted array...");
		
		for(i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
	}
}
}

