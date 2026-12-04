import java.util.Scanner;

public class cirqueue {
	private int arr[];
	private int front , rear;
	public cirqueue() {
		arr= new int[10];
		front = rear =-1;
	}
	public cirqueue(int s) {
		arr= new int[s];
		front = rear =-1;
	}
	public boolean isFull() {
		if((front==0 && rear==arr.length-1) || (front ==rear +1)) {
			return true;
		}else {
			return false;
		}
	}
		public void insert(int d) {
			if(isFull()){
				return ;
		}if(front==-1) {
			front=0;
		}
			if(rear==arr.length-1) {
			rear=0;
		}
			else {
			rear=rear+1;
			arr[rear]=d;
		}
	}
		public boolean isEmpty() {
			if(front ==-1) {
				return true;
			}else {
				return false;
			}
		}
		public int del() {
			if(isEmpty()) return -999;
			int d= arr[front];
			if(front==rear)
				front=rear=-1;
			else if(front==arr.length-1)
				front=0;
			else
				front=front+1;
		
		return d;
		}
		

}

	

