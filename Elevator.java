public class Elevator {
    private int level, floorsTravelled, top;
    public Elevator(int topFloor) {
        level = 1;
        floorsTravelled = 0;
        top = topFloor;
    }

    public int getCurrentFloor() {
        return level;
    }
    public int getFloorsTravelled() {
        return floorsTravelled;
    }

    public boolean goTo(int floor) {
        if (floor <= top && floor >= 1 && floor != level) {
            
            floorsTravelled += Math.abs(level - floor);
            level = floor;
            return true;
        } else {
            return false;
        }
    }
    public String toString() {
        return "floor " + level + " of " + top;
    }
}
