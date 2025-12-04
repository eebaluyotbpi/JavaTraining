package bpi.activities;

public class Car {

	private String carName;
	private int carYear;
	private String carModel;
	private String carColor;
	
	//with Parameter
	public Car(String carName, int carYear, String carModel,String carColor) {
		this.carName = carName;
		this.carYear = carYear;
		this.carModel = carModel;
		this.carColor = carColor;
	} 
	//No Args
	public Car() {
		
	}
	public void setName(String carName) {
		this.carName = carName;
		
	}
	
	public String getName() {
		return carName;
	}
	
	public void setYear(int carYear) {
		this.carYear = carYear;
	}
	
	public int getYear() {
		return carYear;
	}
	
	public void setModel(String carModel) {
		this.carModel = carModel;
	}
	
	public String getModel() {
		return carModel;
	}
	
	public void setColor(String carColor) {
		this.carColor = carColor;
	}
	
	public String getColor() {
		return carColor;
	}
	
	public void getCarInfo() {
		System.out.println("====Car Details===");
		System.out.println("Car Model :" + this.carModel);
		System.out.println("Car Year :" + this.carYear);
		System.out.println("Car Name :" + this.carName);
		System.out.println("Car Color :" + this.carColor);
		
	}
	
	
//	public Car() {
//		this.carName = "Honda";
//		this.carYear = 2009;
//		this.carModel = "Accord";
//		this.carColor = "Grey";
//	}
	
	
	
	
	

}
