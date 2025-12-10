package m2.activity.five;

public abstract class Program {
	
	private String name;
	private boolean isRunning = false;
	
	//No Args method
	public Program() {
		
	}
	
	public Program(String name) {
		this.name = name;
	}
	
	
	abstract void run();
	abstract void stop();
	
	
	//Set Name
	public void setName(String name) {
		this.name = name;
	}//End of Set Name
	//Get Name
	public String getName() {
		return name;
	}//End of Get Name
	
	//boolean running
	public boolean getIsRunning() {
		return isRunning;
	}// end of boolean running
	
	public void setIsRunning(boolean isRunning) {
		this.isRunning = isRunning;
	}
	
	

	
	
	
}
