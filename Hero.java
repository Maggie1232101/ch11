public class Hero{
	private int  HP, pow, maxHP;
	private static int heroCount;
	
	private String heroName;
	public Hero(String name, int maxHp, int power){
		heroName = name;
		maxHP=maxHp;
		HP=maxHp;
		pow=power;
		heroName = name;
		heroCount++;
	}
	
	public String getName(){
		return heroName;
	}
	public int getHp(){
		return HP;
	}
	public int getPower(){
		return pow;
	}
	
	public static int getHeroCount(){
		return heroCount;
	}
	
	public boolean isDefeated(){
		return HP==0;
	}
	
	public void takeDamage(int amount){
		if(HP-amount<0){
			HP = 0;
		}
		else{
			HP-=amount;
		}
	}
	
	public void heal(int amount){
		if(!isDefeated()){
			
		
		if(HP+amount>maxHP){
			HP = maxHP;
			
		}
		else{
			HP+=amount;
		}
	}
		
	}
	public boolean attack(Hero target){
		if(HP>0){
		if(target.isDefeated() || target.heroName.equals(heroName)){
			return false;
		}
		else{
			target.takeDamage(pow);
			return true;
		}
	}
	else{
		return false;
	}
	}
	public String toString(){
		if(HP>0){
			return heroName + " [HP " + HP + "/" + maxHP + "]";
		}
		else{
			return heroName + " [DEFEATED]";
		}
	}
	
}
