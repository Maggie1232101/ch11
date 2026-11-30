public class DiceLab{
	public static void main(String[] args){
		B1a();
		B1b();
		B1c();
		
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
		Die[] dice = new Die[5];
		for(int i = 0; i<5; i++){
			dice[i] = new Die(6);
		}
		boolean yahtzee = false;
		int rolls = 0;
		int same = -1;
		while(same != 4){
			same = 0;
			for(int i = 0; i<5; i++){
				dice[i].roll();
				
			}
			for(int i = 1; i<5; i++){
				if(dice[i].getValue()==dice[i-1].getValue()){
					same++;
				}
			}
			rolls++;
		}
		for(int i = 0; i<5; i++){
			System.out.print(dice[i].getValue() + ", ");
			
		}
		System.out.println(rolls);
	}
	public static void B1c(){
		Die d20 = new Die(20);
		Die ad6 = new Die(6);
		Die bd6 = new Die(6);
		int d20Over15 = 0;
		int d6Over15 = 0;
		for(int i = 0; i<10000; i++){
			if(d20.roll()>=15){
				d20Over15++;
			}
			if(ad6.roll()+bd6.roll()>=15){
				d6Over15++;
			}
			
		}
		if(d20Over15>d6Over15){
			System.out.println("D20 is more likely to roll over 15");
		}
		else{
			System.out.println("D6 is more likely to roll over 15");
		}
		
		int d20Over9 = 0;
		int d6Over9 = 0;
		for(int i = 0; i<10000; i++){
			if(d20.roll()>=9){
				d20Over9++;
			}
			if(ad6.roll()+bd6.roll()>=9){
				d6Over9++;
			}
			
		}
		
		if(d20Over9>d6Over9){
			System.out.println("D20 is more likely to roll over 9");
		}
		else{
			System.out.println("D6 is more likely to roll over 9");
		}
		
	}
	
	
}
