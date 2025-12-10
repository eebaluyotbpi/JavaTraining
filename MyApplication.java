package m2.activity.five;


public class MyApplication {

	public static void main(String[] args) {
		Program excel = new MSExcel("MS Excel");
		Program word = new MSWord("MS Word");
		
		//Run Program
		runProgram(excel);
		runProgram(word);
		
		//Check Program Status
		checkProgramStatus(excel);
		checkProgramStatus(word);
		
		//Stop Program
		stopProgram(excel);
		stopProgram(word);
		
		//Check Program Status
		checkProgramStatus(excel);
		checkProgramStatus(word);
		
//		
	}
	
	private static void runProgram(Program executableProgram) {
		
		executableProgram.run();
		
	}
	
	private static void stopProgram(Program executableProgram) {
		
		executableProgram.stop();
	}
	
	private static void checkProgramStatus(Program executableProgram) {
		
		if(executableProgram.getIsRunning() ) {
			
			System.out.println("Program " + executableProgram.getName() + " is running. ");
			
		} else {
			
			System.out.println("Program " + executableProgram.getName() + " is stopped. ");
		}
		
	}

}
