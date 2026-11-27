public class DiceLab{
	public static void main(String[] args){
		B1a();
		
		
		
	}
	public static void B1a(){
		Die d1 = new Die(6);
		Die d2 = new Die(6);
		double sevens = 0;
		for(int i = 0; i<1000; i++){
			if(d1.roll() + d2.roll() == 7){
				sevens++;
			}
			
		}
		double percent = 100*sevens/1000;
		System.out.println(percent + "%");
	}
	public static void B1b(){
		
	}
	public static void B1c(){
		
	}
	
	
}
