package finalProjectRobot;

import java.util.Random;

/**
 * @author Jake Lee
 * 5/2/2024
 *
 * MemoryRobot is a subclass of Robot.
 * It keeps track of the direction the robot is facing and 
 * moves through the maze trying to turn left or right without bias.
 * If the MemoryRobot reaches a dead end in the maze, it marks
 * that spot in the maze and doesn't revisit it. Upon reset, the
 * robot remembers the previous dead ends and doesn't revisit those spots.
 *
 *  * Algorithm:
 * 1. Choose direction to move using look-ahead process (50-50 left or right).
 * 2. Move to new cell if open, otherwise choose another direction.
 * 3. If the robot moves backward, mark that cell as a dead end in the maze and don't revisit.
 * 4. Store the dead end location in the maze and continue to show it even when the program is reset.
 * 5. Set the robot in the new cell.
 * 6. Reset the old cell back to not having the robot in it after moving. 
 */
public class MemoryRobot extends Robot{
	private int direction;
	private boolean backward;
	
	/**
	 * look ahead robot constructor
	 * @param maze
	 */
	public MemoryRobot(Maze maze) {
		super(maze);
		direction = 2;
		backward = false;
	}

	/**
	 * chooses direction to move
	 * @return direction
	 */
	public int chooseMoveDirection(){
		getMaze().setDeadEndsInMaze();
		if (direction == 0) { //previously facing North
			direction = wasNorth();
		}
		else if (direction == 1) { //previously facing East
			direction = wasEast();
		}
		else if (direction == 2) { //previously facing South
			direction = wasSouth();
		}
		else if (direction == 3) { //previously facing West
			direction = wasWest();
		}
		return direction;
	}
	
	/**
	 * moves the robot and returns true if the robot was moved
	 * @param direction
	 */
	public boolean move(int direction) {
		if (backward) {
			if (getCurrentRow() == getMaze().getStartRow() && getCurrentCol() == getMaze().getStartCol()) {
				backward = false;
			}
			else {
				getMaze().setCell(getCurrentRow(), getCurrentCol(), 'D');
				getMaze().addDeadEnd(getCurrentRow(), getCurrentCol());
			}
		}
		if (direction == 0) { //NORTH
			int newRow = getCurrentRow() - 1;
			if (getMaze().openCell(newRow, getCurrentCol())) {
				changeCell("row", newRow);
				return true;
			}
		}
		if (direction == 1) { //EAST
			int newCol = getCurrentCol() + 1;
			if (getMaze().openCell(getCurrentRow(), newCol)) {
				changeCell("col", newCol);
				return true;
			}
		}
		if (direction == 2) { //SOUTH
			int newRow = getCurrentRow() + 1;
			if (getMaze().openCell(newRow, getCurrentCol())) {
				changeCell("row", newRow);
				return true;
			}
		}
		if (direction == 3) { //WEST
			int newCol = getCurrentCol() - 1;
			if (getMaze().openCell(getCurrentRow(), newCol)) {
				changeCell("col", newCol);
				return true;
			}
		}
		return false;
	}
	
	/**
	 * resets old cell and moves robot to new cell
	 * @param newValue
	 */
	private void changeCell(String rowORcol, int newValue) {
		//resets old cell
		if (getCurrentRow() == getMaze().getStartRow() && getCurrentCol() == getMaze().getStartCol()) {
			getMaze().setCell(getCurrentRow(), getCurrentCol(), 'S');
		}
		else if (backward){
			backward = false;
		}
		else {
			getMaze().setCell(getCurrentRow(), getCurrentCol(), ' ');
		}
		//changes new cell to hold robot
		if (rowORcol == "row") {
			setCurrentRow(newValue);
			getMaze().setCell(newValue, getCurrentCol(), getRobotName());
		}
		else if (rowORcol == "col") {
			setCurrentCol(newValue);
			getMaze().setCell(getCurrentRow(), newValue, getRobotName());
		}
	}
	
	/**
	 * checks if the next cell is open
	 * @param direction
	 * @return true or false if the new cell is open
	 */
	public boolean test(int direction) {
		if (direction == 0) { //NORTH
			int newRow = getCurrentRow() - 1;
			if (getMaze().openCell(newRow, getCurrentCol())) {
				if (getMaze().notDeadEnd(newRow, getCurrentCol())) {
					return true;
				}
			}
		}
		if (direction == 1) { //EAST
			int newCol = getCurrentCol() + 1;
			if (getMaze().openCell(getCurrentRow(), newCol)) {
				if (getMaze().notDeadEnd(getCurrentRow(), newCol)) {
					return true;
				}
			}
		}
		if (direction == 2) { //SOUTH
			int newRow = getCurrentRow() + 1;
			if (getMaze().openCell(newRow, getCurrentCol())) {
				if (getMaze().notDeadEnd(newRow, getCurrentCol())) {
					return true;
				}
			}
		}
		if (direction == 3) { //WEST
			int newCol = getCurrentCol() - 1;
			if (getMaze().openCell(getCurrentRow(), newCol)) {
				if (getMaze().notDeadEnd(getCurrentRow(), newCol)) {
					return true;
				}
			}
		}
		return false;
	}
	
	/**
	 * LookAhead process if previous direction was north
	 * @return direction
	 */
	public int wasNorth() { //previously facing North
		int direction = -1;
		int leftRight = LeftorRight();
		
		if (leftRight == 0) {
			if (test(3)) { //try going West (left)
				direction = 3;
			}
			else if (test(0)) { //try going North (forward)
				direction = 0;
			}
			else if (test(1)) { //try going East (right) after going West (left)
				direction = 1;
			}
			else { //try going South (backward)
				direction = 2;
				backward = true;
			}
		}
		else if (leftRight == 1) {
			if (test(1)) { //try going East (right)
				direction = 1;
			}
			else if (test(0)) { //try going North (forward)
				direction = 0;
			}
			else if (test(3)) { //try going West (left) after going East (right)
				direction = 3;
			}
			else { //try going South (backward)
				direction = 2;
				backward = true;
			}
		}			
		return direction;
	}
	
	/**
	 * LookAhead process if previous direction was south
	 * @return direction
	 */
	public int wasSouth() { //previously facing South
		int direction = -1;
		int leftRight = LeftorRight(); //randomly choose left or right first
		
		if (leftRight == 0) {
			if (test(1)) { //try going East (left)
				direction = 1;
			}
			else if (test(2)) { //try going South (forward)
				direction = 2;
			}
			else if (test(3)) { //try going West (right) after going East (left)
				direction = 3;
			}
			else { //try going North (backward)
				direction = 0;
				backward = true;
			}
		}
		else if (leftRight == 1) {
			if (test(3)) { //try going West (right)
				direction = 3;
			}
			else if (test(2)) { //try going South (forward)
				direction = 2;
			}
			else if (test(1)) { //try going East (left) after going West (right)
				direction = 1;
			}
			else { //try going North (backward)
				direction = 0;
				backward = true;
			}
		}
		return direction;
	}
	
	/**
	 * LookAhead process if previous direction was east
	 * @return direction
	 */
	public int wasEast() { //previously facing East
		int direction = -1;
		int leftRight = LeftorRight();
		
		if (leftRight == 0) {
			if (test(0)) { //try going North (left)
				direction = 0;
			}
			else if (test(1)) { //try going East (forward)
				direction = 1;
			}
			else if (test(2)) { //try going South (right) after going North (left)
				direction = 2;
			}
			else { //try going West (backward)
				direction = 3;
				backward = true;
			}
		}
		else if (leftRight == 1) {
			if (test(2)) { //try going South (right)
				direction = 2;
			}
			else if (test(1)) { //try going East (forward)
				direction = 1;
			}
			else if (test(0)){ //try going North (left) after going South (right)
				direction = 0;
			}
			else { //try going West (backward)
				direction = 3;
				backward = true;
			}
		}
		return direction;
	}
	
	/**
	 * LookAhead process if previous direction was west
	 * @return direction
	 */
	public int wasWest() { //previously facing West
		int direction = -1;
		int leftRight = LeftorRight();
		
		if (leftRight == 0) {
			if (test(2)) { //try going South (left)
				direction = 2;
			}
			else if (test(3)) { //try going West (forward)
				direction = 3;
			}
			else if (test(0)) { //try going North (right) after going South (left)
				direction = 0;
			}
			else { //try going East (backward)
				direction = 1;
				backward = true;
			}
		}
		else if (leftRight == 1) {
			if (test(0)) { //try going North (right)
				direction = 0;
			}
			else if (test(3)) { //try going West (forward)
				direction = 3;
			}
			else if (test(2)) { //try going South (left) after going North (right)
				direction = 2;
			}
			else { //try going East (backward)
				direction = 1;
				backward = true;
			}
		}	
		return direction;
	}
	
	/**
	 * Randomly choose to move left or right
	 * @return leftRight
	 */
	public int LeftorRight() {
		Random random = new Random();
		int leftRight = random.nextInt(2);
		return leftRight;
	}

}
