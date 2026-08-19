package finalProjectRobot;

import java.util.Random;

/**
 * @author Jake Lee
 * 5/2/2024
 *
 * RandomRobot is a subclass of Robot.
 * It randomly selects one of the four directions it can legally 
 * move and then attempts to move there.
 * 
 * Algorithm:
 * 1. Choose direction to move randomly.
 * 2. Move to new cell if open, otherwise choose another direction.
 * 3. Set the robot in the new cell.
 * 4. Reset the old cell back to empty after moving. 
 */
public class RandomRobot extends Robot{
	
	/**
	 * random robot constructor
	 * @param maze
	 */
	public RandomRobot(Maze maze) {
		super(maze);
	}

	/**
	 * chooses random direction to move
	 * @return direction
	 */
	public int chooseMoveDirection(){
		Random random = new Random();
		int direction = random.nextInt(4);
		return direction;
	}
	
	/**
	 * moves the robot and returns true if the robot was moved
	 * @param direction
	 */
	public boolean move(int direction) {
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
	
}
