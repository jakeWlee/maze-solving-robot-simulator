package finalProjectRobot;

import java.util.Random;

/**
 * @author Jake Lee
 * 5/2/2024
 *
 * PhaseRobot is a subclass of Robot.
 * It keeps track of the direction the robot is facing and 
 * moves through the maze by always trying to turn and move right
 * before any other direction just like the RightHandRobot. Randomly
 * while moving through the maze, it will phase through a wall inside
 * the maze borders.
 * 
 * Algorithm:
 * 1. Choose direction to move using right-hand process.
 * 2. Move to new cell if open or if it can phase, otherwise choose another direction.
 * 3. Set the robot in the new cell.
 * 4. Reset the old cell back to empty or a wall after moving. 
 */
public class PhaseRobot extends Robot{
	private int direction;
	private boolean phase;
	private boolean phase2;
	private boolean exitPhase;

	/**
	 * RightHandRobot constructor
	 * @param maze
	 */
	public PhaseRobot(Maze maze) {
		super(maze);
		direction = 2; //south
		phase = false;  //enter wall cell
		phase2 = false; //phase twice in a row
		exitPhase = false; //leaving wall cell
	}
	
	/**
	 * choose direction to move using right hand method
	 * (right, forward, left, backward)
	 * 
	 * 0 - North ^
	 * 1 - East  >
	 * 2 - South v
	 * 3 - West  <
	 * @return direction
	 */
	public int chooseMoveDirection(){
		if (direction == 2) { //previously facing South
			direction = wasSouth();
		}
		else if (direction == 3) { //previously facing West
			direction = wasWest();
		}
		else if (direction == 1) { //previously facing East
			direction = wasEast();
		}
		else if (direction == 0) { //previously facing North
			direction = wasNorth();
		}
		return direction;
	}
	
	/**
	 * moves the robot and returns true if the robot was moved
	 * @param direction
	 */
	public boolean move(int direction) {
		if (direction == 0) { //NORTH
			int newRow = getCurrentRow() - 1;
			changeCell("row", newRow);
			return true;
		}
		if (direction == 1) { //EAST
			int newCol = getCurrentCol() + 1;
			changeCell("col", newCol);
			return true;
		}
		if (direction == 2) { //SOUTH
			int newRow = getCurrentRow() + 1;
			changeCell("row", newRow);
			return true;
		}
		if (direction == 3) { //WEST
			int newCol = getCurrentCol() - 1;
			changeCell("col", newCol);
			return true;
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
		else {
			getMaze().setCell(getCurrentRow(), getCurrentCol(), ' ');
		}
		
		if (exitPhase) { //leave wall cell and reset to wall
			if (phase2) { //robot phases twice in a row
				phase = true;
				phase2 = false;
			}
			else {
				phase = false;
			}
			exitPhase = false;
			getMaze().setCell(getCurrentRow(), getCurrentCol(), '*');
		}
		if (phase) { //enter wall cell
			exitPhase = true;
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
	 * checks if the direction to be moved is open
	 * @param direction
	 * @return true or false if the new cell is open
	 */
	public boolean test(int direction) {
		if (direction == 0) { //NORTH
			int newRow = getCurrentRow() - 1;
			if (getMaze().openCell(newRow, getCurrentCol())) {
				return true;
			}
			else if (phaseChooser() == 0) {
				if (newRow > 0 && newRow < getMaze().getRows()-1) { //within row border walls
					if (phase) { //robot phases twice in a row
						phase2 = true;
					}
					else {
						phase = true;
					}
					return true;
				}
			}
		}
		if (direction == 1) { //EAST
			int newCol = getCurrentCol() + 1;
			if (getMaze().openCell(getCurrentRow(), newCol)) {
				return true;
			}
			else if (phaseChooser() == 0) {
				if (newCol > 0 && newCol < getMaze().getCols()-1) { //within column border walls
					if (phase) { //robot phases twice in a row
						phase2 = true;
					}
					else {
						phase = true;
					}
					return true;
				}
			}
		}
		if (direction == 2) { //SOUTH
			int newRow = getCurrentRow() + 1;
			if (getMaze().openCell(newRow, getCurrentCol())) {
				return true;
			}
			else if (phaseChooser() == 0) {
				if (newRow > 0 && newRow < getMaze().getRows()-1) { //within row border walls
					if (phase) { //robot phases twice in a row
						phase2 = true;
					}
					else {
						phase = true;
					}
					return true;
				}

			}
		}
		if (direction == 3) { //WEST
			int newCol = getCurrentCol() - 1;
			if (getMaze().openCell(getCurrentRow(), newCol)) {
				return true;
			}
			else if (phaseChooser() == 0) {
				if (newCol > 0 && newCol < getMaze().getCols()-1) { //within column border walls
					if (phase) { //robot phases twice in a row
						phase2 = true;
					}
					else {
						phase = true;
					}
					return true;
				}
			}
		}
		return false;
	}
	
	/**
	 * Right hand process if previous direction was north
	 * @return direction
	 */
	public int wasNorth() { //previously facing North
		int direction = -1;
		
		if (test(1)) { //try going East (right)
			direction = 1;
		}
		else if (test(0)) { //try going North (forward)
			direction = 0;
		}
		else if (test(3)) { //try going West (left)
			direction = 3;
		}
		else if (test(2)) { //try going South (backward)
			direction = 2;
		}
		return direction;
	}
	
	/**
	 * Right hand process if previous direction was south
	 * @return direction
	 */
	public int wasSouth() { //previously facing South
		int direction = -1;
		
		if (test(3)) { //try going West (right)
			direction = 3;
		}
		else if (test(2)) { //try going South (forward)
			direction = 2;
		}
		else if (test(1)) { //try going East (left)
			direction = 1;
		}
		else if (test(0)) { //try going North (backward)
			direction = 0;
		}
		return direction;
	}
	
	/**
	 * Right hand process if previous direction was east
	 * @return direction
	 */
	public int wasEast() { //previously facing East
		int direction = -1;
		
		if (test(2)) { //try going South (right)
			direction = 2;
		}
		else if (test(1)) { //try going East (forward)
			direction = 1;
		}
		else if (test(0)) { //try going North (left)
			direction = 0;
		}
		else if (test(3)) { //try going West (backward)
			direction = 3;
		}
		return direction;
	}
	
	/**
	 * Right hand process if previous direction was west
	 * @return direction
	 */
	public int wasWest() { //previously facing West
		int direction = -1;
	
		if (test(0)) { //try going North (right)
			direction = 0;
		}
		else if (test(3)) { //try going West (forward)
			direction = 3;
		}
		else if (test(2)) { //try going South (left)
			direction = 2;
		}
		else if (test(1)) { //try going East (backward)
			direction = 1;
		}
		return direction;
	}
	
	/**
	 * 0 = phase
	 * # > 0 = no phase
	 * 20% chance that robot phases
	 * @return leftRight
	 */
	public int phaseChooser() {
		Random random = new Random();
		int phase = random.nextInt(5);
		return phase;
	}
}
