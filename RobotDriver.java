public class RobotDriver {
    public static void main(String[] args) {
        B2b();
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
		
		
	}
}
