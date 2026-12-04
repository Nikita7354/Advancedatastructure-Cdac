
public abstract class Processor {
	public int data;
	public Processor() {}
	public Processor(int data) {
		super();
		this.data = data;
	}
void ShowData() {
	System.out.println("Data="+ data);
}
 abstract int process() ;

}
