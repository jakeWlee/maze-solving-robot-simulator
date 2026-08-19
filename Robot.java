package finalProjectRobot;

/**
 * @author Jake Lee
 * 5/2/2024
 *
 * Robot class is the abstract super class for all robots.
 * Robot keeps track of it's location in the maze wants to find the maze exit.
 * Abstract methods defined are chooseMoveDirection() and move() meaning 
 * each specific robot chooses direction and moves in it's own way.
 */
public abstract class Robot{
	private Maze maze; //Note: the robot moves IN the maze; not a copy of the maze
	private int currentRow;
	private int currentCol;
	private char robotName; //simply an “R”.
	
	/**
	 * robot constructor
	 * @param maze
	 */
	public Robot (Maze maze) {
		this.maze = maze;
		currentRow = maze.getStartRow();
		currentCol = maze.getStartCol();
		robotName = 'R';
	}

	/**
	 * gets current row
	 * @return currentRow
	 */
	public int getCurrentRow() {
		return currentRow;
	}
	
	/**
	 * sets value of current row
	 * @param currentRow
	 */
	public void setCurrentRow(int currentRow) {
		this.currentRow = currentRow;
	}
	
	/**
	 * gets current column
	 * @return currentCol
	 */
	public int getCurrentCol() {
		return currentCol;
	}

	/**
	 * sets value of current column
	 * @param currentCol
	 */
	public void setCurrentCol(int currentCol) {
		this.currentCol = currentCol;
	}

	/**
	 * gets robot name
	 * @return robotName
	 */
	public char getRobotName() {
		return robotName;
	}
	
	/**
	 * sets the value of the robot name
	 * @param robotName
	 */
	public void setRobotName(char robotName) {
		this.robotName = robotName;
	}
	
	/**
	 * returns true if the robot arrived at the exit
	 * @return true/false value
	 */
	public boolean solved() {
		if(currentRow == maze.getExitRow()) {
			if(currentCol == maze.getExitCol()) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * gets maze
	 * @return maze
	 */
	public Maze getMaze() {
		return maze;
	}
	
	/**
	 * set maze
	 */
	public void setMaze(Maze inMaze) {
		maze = inMaze;
	}
	
	/**
	 * abstract method overridden in subclasses
	 */
	public abstract int chooseMoveDirection();
	
	/**
	 * abstract method overridden in subclasses
	 * @param direction
	 */
	public abstract boolean move(int direction);
}
