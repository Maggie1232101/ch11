public class RobotDriver {
    public static void main(String[] args) {
        Robot bob = new Robot("Bob", -4, 7);
        moveTo(bob,4,3);
        B2b();
        B2d();
    }
    public static void B2a() {
        Robot r = new Robot("Bolt", 2, 3);
        r.forward(4);
        r.turnRight();
        r.forward(3);
        r.turnRight();
        r.turnRight();
        r.turnRight();
        System.out.println(r);
        r.turnLeft();
        r.forward(10);
        Robot s = new Robot("Volt", 0, 0);
        System.out.println(r);
        System.out.println(r.distanceTo(s));
        System.out.println(r.getDistanceTravelled());
    }
    public static void B2b(){
		Robot rob = new Robot("Rob M", 0,0);
		
		for(int i = 0; i<4; i++){
			rob.forward(5);
			rob.turnRight();
		}
		System.out.println(rob);
		System.out.println(rob.getDistanceTravelled());
		
		
	}
	public static void moveTo(Robot r, int targetX, int targetY){
		if(r.getX()!=targetX){
			if(r.getX()<targetX){
				while(!r.getHeading().equals("E")){
					r.turnRight();
				}
				
			}else if(r.getX()>targetX){
				while(!r.getHeading().equals("W")){
					r.turnRight();
				}
			}
			while(r.getX()!=targetX){
					r.forward(1);
				}
		}
		if(r.getY()!=targetY){
			if(r.getY()<targetY){
				while(!r.getHeading().equals("N")){
					r.turnRight();
				}
			}
			else if(r.getY()>targetY){
				while(!r.getHeading().equals("S")){
					r.turnRight();
				}
			}
			while(r.getY()!=targetY){
					r.forward(1);
				}
		}
		System.out.println(r);
	}
	
	public static void B2d(){
		Robot origin = new Robot("origin",0,0);
		Robot bobbert = new Robot("bobbert",0,0);
		int x = 1;
		int moves = 0;
		while(bobbert.distanceTo(origin)<20){
			 bobbert.forward(x);
			 bobbert.turnRight();
			 x++;
			 moves++;
			 
		}
		System.out.println(bobbert + " moves: " + moves + " distance travelled: " + bobbert.getDistanceTravelled());
	}
	
}
