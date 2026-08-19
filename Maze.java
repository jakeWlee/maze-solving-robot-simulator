package finalProjectRobot;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * @author Jake Lee
 * 5/2/2024
 *
 * Maze contains the maze data from the input file.
 * Maze checks if a cell is open and can set things in a maze cell.
 * It also stores dead ends for the memory robot.
 */
public class Maze {
	private int numRows, numCols;
	private int startRow, startCol;
	private int exitRow, exitCol;
	private char[][] maze;
	
	/**
	 * constructor that reads the maze from the file
	 * @param filename
	 */
	public Maze (File filename) {
		Scanner infile;
		try {
			infile = new Scanner(filename);
			while (infile.hasNext()) {
				numRows = Integer.parseInt(infile.next());
				numCols = Integer.parseInt(infile.next());
				startRow = Integer.parseInt(infile.next());
				startCol = Integer.parseInt(infile.next());
				exitRow = Integer.parseInt(infile.next());
				exitCol = Integer.parseInt(infile.next());
				infile.nextLine();
				maze = new char[numRows][numCols];
				
				for (int rowCount = 0; rowCount < numRows; rowCount++) {
					String row = infile.nextLine();
					for (int colCount = 0; colCount < numCols; colCount++) {
						maze[rowCount][colCount] = row.charAt(colCount);;
					}
				}
			}
			infile.close();
		} catch (IOException e) {
			System.out.println("Exception: " + e.getMessage());
			System.exit(0);
	    }
	}
	
	/**
	 * get number of rows in maze
	 * @return numRows
	 */
	public int getRows() {
		return numRows;
	}
	
	/**
	 * get number of columns in maze
	 * @return numCols
	 */
	public int getCols() {
		return numCols;
	}
	
	/**
	 * get the row with the maze start
	 * @return startRow
	 */
	public int getStartRow() {
		return startRow;
	}
	
	/**
	 * get the column with the maze start
	 * @return startCol
	 */
	public int getStartCol() {
		return startCol;
	}
	
	/**
	 * get the row with the maze exit
	 * @return exitRow
	 */
	public int getExitRow() {
		return exitRow;
	}
	
	/**
	 * get the column with the maze exit
	 * @return exitCol
	 */
	public int getExitCol() {
		return exitCol;
	}
	
	/**
	 * get the character stored in this cell
	 * @param row
	 * @param col
	 * @return cell
	 */
	public char getCell(int row, int col) {
		char cell = maze[row][col];
		return cell;
	}

	/**
	 * determines if the cell is open
	 * @param row
	 * @param col
	 * @return open
	 */
	public boolean openCell(int row, int col) {
		if (row >= 0 && row < numRows) { //within row bounds
			if (col >= 0 && col < numCols) { //within column bounds
				char cell = maze[row][col];
				if (cell != '*') { //not a wall
					if (cell != 'D') { //not a dead end
						return true;
					}
				}
			}
		}
		return false;
	}
	
	/**
	 * set the value stored in this cell
	 * @param row
	 * @param col
	 * @param newCh
	 */
	public void setCell(int row, int col, char newCh) {
		maze[row][col] = newCh;
	}
	
	/**
	 * return maze as a string for output
	 * FINISH
	 */
	public String toString() {
		String mazeString = "";
		for (int rowCount = 0; rowCount < numRows; rowCount++) {
			for (int colCount = 0; colCount < numCols; colCount++) {
				mazeString = mazeString + maze[rowCount][colCount];
			}
			mazeString = mazeString + "\n";
		}
		return mazeString;
	}
	
	
	private ArrayList<int[]> deadends = new ArrayList<int[]>();
	
	/**
	 * adds dead ends to memory array list
	 * @param currentRow
	 * @param currentCol
	 */
	public void addDeadEnd(int currentRow, int currentCol) {
		deadends.add(new int[] {currentRow, currentCol});
	}
	
	/**
	 * checks memory for previous dead ends found
	 */
	public boolean notDeadEnd(int row, int col) {
		for (int[] d : deadends) {
			if (d[0] == row && d[1] == col) {
				return false;
			}
		}
		return true;
	}
	
	/**
	 * set dead ends from memory
	 */
	public void setDeadEndsInMaze() {
		for (int[] d : deadends) {
			setCell(d[0], d[1], 'D');
		}
	}
}
