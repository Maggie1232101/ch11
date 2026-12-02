public class ClickCounter{
	private int clicks, maxClick;
	public ClickCounter(int a){
		maxClick = a;
		
	}
	public String toString(){
		return "Count: " + clicks + "/" + maxClick;
	}
	public void click(){
		if(clicks<maxClick){
			clicks++;
		}
	}
	public boolean isFull(){
		return clicks==maxClick;
	}
	public int getCount(){
		return clicks;
	}
	public void reset(){
		clicks = 0;
	}
	
	
	
}
