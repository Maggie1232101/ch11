public class VirtualPet {
    private int hunger, happiness;
    private String name;

    public VirtualPet(String Name) {
        hunger = 5;
        happiness = 5;
        name = Name;
    }
    public VirtualPet(String Name, int hu, int ha) {
        hunger = hu;
        happiness = ha;
        name = Name;
    }
    
    public int getHunger(){
		return hunger;
	}
	public int getHappiness(){
		return happiness;
	}
	
	public String getName(){
		return name;
	}
	
	public void feed(){
		if(hunger-3<0){
			hunger = 0;
		}
		else{
			hunger-= 3;
		}
	}
	
	public void play(){
		if(happiness+2>10){
			happiness = 10;
		}
		else{
			happiness+=2;
		}
		if(hunger!=10){
			hunger++;
		}
	}
    
    public boolean isHappy(){
		return happiness>=7 && hunger<=4;
	}
	
	public String toString(){
		return name + "(hunger " + hunger + ", happiness " + happiness + ")";
	}
    
    
}
