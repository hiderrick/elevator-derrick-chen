import java.util.Scanner;

class Elevator {
    private int curFloor;
    private boolean direction; // true: up | false: down
    private int maxFloor = 19;
    private int minFloor = 1;
    private Scanner scanner;

    public Elevator() {
        this.curFloor = 1; 
        this.direction = true; // true: up | false: down
        this.scanner = new Scanner(System.in);
    }

    public void displayStatus() {
        String directionDisplay = direction ? "UP" : "DOWN";
        System.out.println("Current floor " + curFloor + " | Direction: " + directionDisplay);
    }

    public boolean getUserDirection() {
        System.out.print("Do you want to go UP or DOWN? (U/D): ");
        String input = scanner.nextLine().trim().toUpperCase();
        
        return input.equals("U");
    }

    public int getTargetFloor() {
        System.out.print("What floor do you want to go to? (1 to 19): ");
        String input = scanner.nextLine().trim();
        // correct type
        int targetFloor;
        try {
            targetFloor = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Error! Invalid floor format");
            return getTargetFloor();
        }
        
        // correct range
        if (targetFloor < minFloor || targetFloor > maxFloor) {
            System.out.println("Floor out of range (1-19)");
            return getTargetFloor();
        }
        
        return targetFloor;
    }

    // Move elevator to target floor
    public void moveToFloor(int targetFloor) {
        if (targetFloor == curFloor) {
            System.out.println("You are already on floor " + curFloor);
            return;
        }
        


        direction = targetFloor > curFloor; // sets direction
        
        System.out.println("Elevator moving " + (direction ? "UP" : "DOWN") + " to floor " + targetFloor);
        
        // sims movement
        int startFloor = curFloor;
        int step = direction ? 1 : -1;
        
        for (int floor = startFloor + step; floor != targetFloor + step; floor += step) {
            try {
                Thread.sleep(555); // sims real time
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println("Current floor " + floor);
        }
        
        curFloor = targetFloor;
        System.out.println("Arrived at floor " + curFloor);
    }

    /// main
    public void runSimulation() {
        System.out.println("Welcome! This elevator has floors 1 to 19");
        
        while (true) {
            System.out.println("-------------------------------------");
            displayStatus();
            
            boolean userWantsUp = getUserDirection(); // gets direction
            int targetFloor = getTargetFloor(); // gets floor
            moveToFloor(targetFloor);
            
            // repeat?
            System.out.print("\nDo you want to use the elevator again? (Y/N): ");
            String continueChoice = scanner.nextLine().trim().toUpperCase();
        }
        
        scanner.close();
    }
}
