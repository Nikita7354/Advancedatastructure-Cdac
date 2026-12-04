
public class Factorial extends Processor {

	@Override
	int process() {
		int fact=1;
		for(int i=0; i<=data; i++) {
		fact= fact*i;
		}
		return fact;
		
		
	}
	

}
