public class VendingMachine{
	private static int totalSold = 0;
	private int left, price, credit, sold;
	private String snack;
	public VendingMachine(String str, int a, int b){
		left = a;
		price = b;
		snack = str;
		credit = 0;
		sold = 0;
		
	}
	
	public String toString(){
		return snack + ": " + left + " left @ " + price + "c, credit " + credit + "c";
	}
	public boolean insert(int a){
		if(!this.isSoldOut()){
			credit += a;
			return true;
		}else{
			
			return false;
		}
	}
	public int purchase(){
		
		if(credit<price || left==0){
			return -1;
		}
		else{
			credit -= price;
			int res = credit;
			left--;
			sold++;
			credit = 0;
			totalSold++;
			return res;
		}
	}
	public int cancel(){
		int a = credit;
		credit = 0;
		return a; 
	}
	public boolean isSoldOut(){
		return left==0;
	}
	public static int getTotalSold(){
		return totalSold;
	}
	public int getCredit(){
		return credit;
	}
	
	
}
