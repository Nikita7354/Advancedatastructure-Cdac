
public class InssertionSort {
	public static void main(String[] args) {
		int i, j, k;
		int arr[]= {0,40,12,6,90,45,67,100,23};
		for(i=1; i<arr.length; i++) {
			k=arr[i];
			for(j=i-1; j>=0 && k<arr[j]; j--)
				arr[j+1]=arr[j];
			arr[j+1]=k;
		}
System.out.println("sorted array...");
		
		for(i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
	}
		
	}

}
