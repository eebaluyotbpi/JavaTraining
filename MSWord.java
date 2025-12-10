package m2.activity.five;

public class MSWord extends Program {
	
	public MSWord(String name) {
		this.setName(name);
	}
	
	@Override
	public void run() {
		System.out.println("Opening MS Word...");
		return;
	}
	
	@Override
	public void stop() {
		System.out.println("Stopping MS Word...");
      return;
	}
}
