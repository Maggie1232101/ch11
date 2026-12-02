public class Temperature{
	private double temp;
	public Temperature(double a){
		temp = a; 
	}
	public static Temperature fromFahrenheit(double a){
		Temperature t = new Temperature(0);
		t.temp = (a-32)*5/9;
		return t;
	}
	public String toString(){
		return temp + " C";
	}
	public double getCelsius(){
		return temp;
	}
	public double getFahrenheit(){
		return temp*9/5 + 32;
	}
	public boolean isFreezing(){
		return temp<=0;
	}
	public boolean warmerThan(Temperature a){
		return temp>a.temp;
	}
	public boolean equals(Temperature a){
		return temp == a.temp;
	}
	public void warm(double a){
		temp += a;
	}
	
}
