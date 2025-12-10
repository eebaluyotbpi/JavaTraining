
package m2.activity.five;
public class MSExcel extends Program {
	
	public MSExcel(String name) {
		this.setName(name);
	}
	
	@Override
	public void run() {
		String message = "Opening MS Excel...";
     	this.setIsRunning(true); //change the set is running to true
		
		System.out.println(message);
	}
	
	@Override
	public void stop() {
		String message = "Stopping MS Excel...";
      //missing
		this.setIsRunning(false); // change the setis runnong to false
		System.out.println(message);
	}
}
