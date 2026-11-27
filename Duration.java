public class Duration{
	private int h,m,s;
	public Duration(int hours, int minutes, int seconds){
		s = seconds%60;
		minutes+= seconds/60;
		m = minutes%60;
		h = minutes/60 + hours;
		
	}
	public Duration(int totalSeconds){
		s = totalSeconds%60;
		m = totalSeconds/60%60;
		h = totalSeconds/60/60;
		
	}
	
	public int getHours(){
		return h;
	}
	public int getMinutes(){
		return m;
	}
	public int getSeconds(){
		return s;
	}
	public int getTotalSeconds(){
		return s + m*60 + h*60*60;
	}
	
	public Duration add(Duration other){
		Duration n = new Duration (other.h +h, other.m+m, other.s+s);
		return n;
		
	}
	
	public void increment(int secs){
		s+=secs;
		if(s>60){
			m+=s/60;
			s= s%60;
			
			if(m>60){
				h+=m/60;
				m = m%60;
			}
		}
		
	}
	public boolean equals(Duration other){
		return other.m == m && other.s == s && other.h == h;
	}
	public String toString(){
		return String.format(h + ":%02d:%02d",m,s);
	}
	
	
}
