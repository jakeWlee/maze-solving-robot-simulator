package finalProjectRobot;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Circle;

import javafx.scene.layout.Pane;

/**
 * @author Sherri WeitlHarms
 * @author Jake Lee
 * 4/8/2024
  *
 * MazePane "holds" a Robot and Maze for MazeWindow. 
 * It paints the maze and robot into a GUI, 
 * which is a graphical upgrade from System.out.print statements 
 * of the old driver program.
 */
public class MazePane extends Pane{
    private Maze inMaze;
    private Robot robotInMaze;
    private int mazeHeight;
    private int mazeWidth;
    private final double rectSide=30;//size of each square
    Circle robotImg; // the robot is simply drawn as a circle
    final double radius=7.0; //size of the robot circle

    /**
     * Constructor for MazePane
     * @param maze input Maze
     * @param robot input Robot
     */
    public MazePane(Maze maze, Robot robot){
        inMaze = maze;
        robotInMaze=robot;
        mazeHeight = (int)(inMaze.getRows()*rectSide+95);//add a cushion of pixels
        mazeWidth =  (int)(inMaze.getCols()*rectSide+25); //add a cushion of pixels
    }

    /**
     * Default constructor, will be used more than the other one.
     * inMaze and robotInMaze will be initialized in MazeWindow.
     */
    public MazePane(){
    	mazeHeight=200;//default value
    	mazeWidth=200; //default value
    	
    }

    /**
     * FINISH
     * paint() performs most of the work for MazePane. 
     * It's the primary reason to have
     * a MazePane object, instead of System.out.print
     * be sure to verify that the maze is not null before painting
     * its rows and cols
     * verify the robot is not null before painting it on top of the grid
     */
    public void paint()       
    {
    	int x = 30;
    	int y = 30;
    	if (inMaze == null) {
    		System.out.println("Maze is empty.");
    	}
    	else {
    		getChildren().clear();
    		for (int i = 0; i < inMaze.getRows(); i = i + 1) {
    			for (int j = 0; j < inMaze.getCols(); j = j + 1) {
    				Rectangle r1 = new Rectangle(x*j+x, y*i+y, rectSide, rectSide);
    				//r1.setStroke(Color.BLACK);
    				if (inMaze.getCell(i, j) == '*') {
    					r1.setFill(Color.BLUE);
    				}
    				if (inMaze.getCell(i, j) == ' ') {
    					r1.setFill(Color.WHITE);
    				}
    				if (inMaze.getCell(i, j) == 'S') {
    					r1.setFill(Color.CORNFLOWERBLUE);
    				}
    				if (inMaze.getCell(i, j) == 'X') {
    					r1.setFill(Color.GREENYELLOW);
    				}
    				if (inMaze.getCell(i, j) == 'R') {
    					r1.setFill(Color.RED);
    				}
    				if (inMaze.getCell(i, j) == 'D') {
    					if(robotInMaze.solved()) {
    						r1.setFill(Color.WHITE);
    						inMaze.setCell(i, j, ' ');
    					}
    					r1.setFill(Color.YELLOW);
    				}
    				getChildren().add(r1);
    			}
    		}
    	}
    }

    /**
     * FINISH 
     * calculate and return the height based on maze size
     */
    protected double getMazeHeight(){
    	mazeHeight = (int)(inMaze.getRows()*rectSide+165);
    	return mazeHeight;
    	}
  
    /**
     * FINISH 
     * calculate and return the width based on maze size
     */
    protected double getMazeWidth(){
    	mazeWidth = (int)(inMaze.getCols()*rectSide+95);
    	return mazeWidth;
    	}
    
    /** Initializes inMaze outside of the constructor
     * you may want to adjust the pane height and width based on the maze sizes
     * @param newMaze initializes inMaze to a Maze object
     */
    public void setMaze(Maze newMaze){
        inMaze=newMaze;
    }

    /**
     * Initializes robotInMaze outside of the constructor
     * @param newRobot initializes robotInMaze to a Robot object
     */
    public void setRobotInMaze(Robot newRobot){
        robotInMaze=newRobot;
    }
}
