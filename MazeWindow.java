package finalProjectRobot;

import javafx.animation.KeyFrame;
import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.animation.Timeline;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Menu;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.MenuBar;

import java.io.File;

/**
 * @author Sherri Weitl-Harms
 * @author Jake Lee
 * 5/2/2024
 *
 * MazeWindow will animate the Robot class moving through a Maze 
 * in a Javafx environment.
 * The robot will be "in" a Maze in a MazePane for JavaFX output. 
 * There is no "driver" class,
 * the start/stop and selection of maze and 
 * robot is all done through menus within MazeWindow.
 *
 * Algorithm:
 * 1. Create window, menus, and MazePane object
 * 3. Read a Maze into a MazePane and paint the maze
 * 4. Set the robot in the start position
 * 5. Animate movement
 */

public class MazeWindow extends Application {

    Stage stage;
    Maze maze;
    Robot robot;
    MazePane pane;
    Menu robotMenu;
    MenuItem RandomRobot;
    MenuItem RightHandRobot;
    MenuItem LeftHandRobot;
    MenuItem LookAheadRobot;
    MenuItem MemoryRobot;
    MenuItem PhaseRobot;
    Menu fileMenu;
    MenuItem Load;
    MenuItem Exit;
    Menu goMenu;
    MenuItem Run;
    MenuItem Reset;
    Menu helpMenu;
    MenuItem About;
    MenuItem Info;
    Timeline timeline;
    int height=300; //default - it is nice to adjust based on the maze size
    int width=400; //default - it is nice to adjust based on the maze size
    
    public static void main(String[] args)
    {
        // Launch the application.
        launch(args);
    }

    /**
     * (This method is complete already.)
     * "Main" method. Creates the menus, puts the painted maze and menu bar
     * into a VBox, and adjusts to the size of the maze
     * You can chose to add a help and about menus as well.
     * @param primaryStage - stage to display everything on
     */
    @Override
    public void start(Stage primaryStage) {
        stage=primaryStage;

        MenuBar bar=new MenuBar();

        fileMenu=BuildFileMenu();
        goMenu=BuildGoMenu();
        robotMenu=BuildRobotMenu();
        helpMenu=BuildHelpMenu();

        bar.getMenus().addAll(fileMenu, goMenu, robotMenu, helpMenu);

        pane=new MazePane();
        VBox box=new VBox(bar, pane);

        Scene scene=new Scene(box, width, height);
        stage.setScene(scene);
        stage.show();
        
        timeline = new Timeline(new KeyFrame(Duration.millis(50),
                event -> move()
        ));
        timeline.setCycleCount(Timeline.INDEFINITE);
    }

    /**
     * FINISH
     * Constructs a robot menu that chooses a robot class to
     * solve the maze
     * create and add menu items for each of your types of robots
     * set the action for each of the robot menu items - and set the robot in the maze
     * @return menu that chooses a robot class
     */
    private Menu BuildRobotMenu() {
        Menu robotmenu=new Menu("Robot");

        RandomRobot = new MenuItem("Random Robot");
        RightHandRobot = new MenuItem("Right-Hand Robot");
        LeftHandRobot = new MenuItem("Left-Hand Robot");
        LookAheadRobot = new MenuItem("Look-Ahead Robot");
        MemoryRobot = new MenuItem("Memory Robot");
        PhaseRobot = new MenuItem("Phase Robot");
        
        ObservableList<MenuItem> robots = robotmenu.getItems();
        robots.addAll(RandomRobot, RightHandRobot, LeftHandRobot, LookAheadRobot, MemoryRobot, PhaseRobot);
        
        RobotActionHandler robotHandler = new RobotActionHandler();
        RandomRobot.setOnAction(robotHandler);
        RandomRobot.setDisable(true);
        RightHandRobot.setOnAction(robotHandler);
        RightHandRobot.setDisable(true);
        LeftHandRobot.setOnAction(robotHandler);
        LeftHandRobot.setDisable(true);
        LookAheadRobot.setOnAction(robotHandler);
        LookAheadRobot.setDisable(true);
        MemoryRobot.setOnAction(robotHandler);
        MemoryRobot.setDisable(true);
        PhaseRobot.setOnAction(robotHandler);
        PhaseRobot.setDisable(true);
        
        return robotmenu;
    }
    
    /**
     * This class is for the action listener in the robot menu.
     */
    private class RobotActionHandler implements EventHandler<ActionEvent> {

       @Override
       public void handle(javafx.event.ActionEvent e) {

          if (e.getSource() == RandomRobot) { //notes apply for each condition
        	  robot = new RandomRobot(maze); //create specific robot based on menu choice
        	  pane.setRobotInMaze(robot); //set robot in pane
        	  pane.paint();
        	  Run.setDisable(false); //allow program to run after file is loaded and robot is chosen
          }
          else if (e.getSource() == RightHandRobot) {
        	  robot = new RightHandRobot(maze);
        	  pane.setRobotInMaze(robot);
        	  pane.paint();
        	  Run.setDisable(false);
          }
          else if (e.getSource() == LeftHandRobot) {
        	  robot = new LeftHandRobot(maze);
        	  pane.setRobotInMaze(robot);
        	  pane.paint();
        	  Run.setDisable(false);
          }
          else if (e.getSource() == LookAheadRobot) {
        	  robot = new LookAheadRobot(maze);
        	  pane.setRobotInMaze(robot);
        	  pane.paint();
        	  Run.setDisable(false);
          }
          else if (e.getSource() == MemoryRobot) {
        	  robot = new MemoryRobot(maze);
        	  pane.setRobotInMaze(robot);
        	  pane.paint();
        	  Run.setDisable(false);
          }
          else if (e.getSource() == PhaseRobot) {
        	  robot = new PhaseRobot(maze);
        	  pane.setRobotInMaze(robot);
        	  pane.paint();
        	  Run.setDisable(false);
          }
       }
    }

    /**
     * FINISH
     * Constructs a menu and sets the action for running a robot and resetting the maze.
     * that allows the user to 
     * run the robot in the maze - which sets up the timeline animation 
     * and calls the move method below when selected (if a robot and a maze are set)
     * menu item to reset the maze - start the robot back at the starting position.
     * @return functional goMenu with animation ready to go when "run" is selected
     * Be sure to verify that a maze and a robot have been selected.
     */
    private Menu BuildGoMenu() {
         Menu goMenu=new Menu("Go");
         
         Run = new MenuItem("Run");
         Run.setDisable(true);
         Reset = new MenuItem("Reset");
         Reset.setDisable(true);
         
         goMenu.getItems().addAll(Run, Reset);
         
         GoActionHandler goHandler = new GoActionHandler();
         Run.setOnAction(goHandler);
         Reset.setOnAction(goHandler);
         
         return goMenu;
      }
    
    /**
     * This class is for the action listener in the go menu.
     */
    private class GoActionHandler implements EventHandler<ActionEvent> {

       @Override
       public void handle(javafx.event.ActionEvent e) {

          if (e.getSource() == Run) {
        	  timeline.play();
        	  Run.setDisable(true);
          }
          else if (e.getSource() == Reset) {
        	  Run.setDisable(false);
        	  Reset.setDisable(true);
        	  resetMaze();
          }
       }
    }

    /**
     * FINISH
     * Constructs a menu for the load and exit commands.
     * @return constructed file menu that loads a maze from a file (use JFileChooser to select the file).
     * You may want to adjust the stage size based on the maze size.
     * and a menu item that allows the user to exit the program
     */
    private Menu BuildFileMenu() {
        Menu fileMenu=new Menu("File");
        Load = new MenuItem("Load Maze");
        Exit = new MenuItem("Exit");
        
        fileMenu.getItems().addAll(Load, new SeparatorMenuItem(), Exit);
        
        FileActionHandler fileHandler = new FileActionHandler();
        Load.setOnAction(fileHandler);
        Exit.setOnAction(fileHandler);
 
        return fileMenu;
     }
    
    /**
     * This class is for the action listener in the file menu.
     */
    private class FileActionHandler implements EventHandler<ActionEvent> {

       @Override
       public void handle(javafx.event.ActionEvent e) {

          if (e.getSource() == Exit) {
        	  System.exit(0);
          }
          else if (e.getSource() == Load) {
        	FileChooser fileChooser;
      		try{
      			fileChooser = new FileChooser();
                fileChooser.setInitialDirectory(new File("./"));

                File result = fileChooser.showOpenDialog(null);
                if (result == null){
                    showInfoDialog("You did not select a file.");
                    return;
                }
      			
      			maze = new Maze(result); //create maze
      			pane.setMaze(maze); //set maze in pane
      			
      			height = (int) pane.getMazeHeight(); //change height based on maze
      			width = (int) pane.getMazeWidth(); //change width based on maze
      			stage.setHeight(height); //set new height
      			stage.setWidth(width); //set new width
      			
      			pane.paint();
      			
      			RandomRobot.setDisable(false);  //allow robots to be chosen after file is loaded
      			RightHandRobot.setDisable(false);
      			LeftHandRobot.setDisable(false);
      			LookAheadRobot.setDisable(false);
      			MemoryRobot.setDisable(false);
      			PhaseRobot.setDisable(false);
      			
      		} catch (Exception ex)
      		{
      			System.err.println("Exception: " + ex.getMessage());
      			System.exit(0);
      		}
          }
       }
    }
    
    /**
     * Creates the Help menu along with its various options
     * @return helpM A JMenuItem for "Help"
     */
    private Menu BuildHelpMenu(){
        //Create the menu
        Menu helpM = new Menu("_Help");

        //The items in the menu
        About = new MenuItem("About");
        Info = new MenuItem("Program Information");

        // Add the items with a separator
        helpM.getItems().addAll(About, new SeparatorMenuItem(), Info);

        //Create the listener for the options in the help menu.
        HelpList listener = new HelpList();
        About.setOnAction(listener);
        Info.setOnAction(listener);

        return helpM;
    }
    
    /**
     * This class is for the action listener in the help menu.
     * @author GrantPerson
     *
     */
    private class HelpList implements EventHandler<javafx.event.ActionEvent> {
        @Override
        public void handle(javafx.event.ActionEvent e) {
            //If the About MiniTextEditor is clicked
            if(e.getSource() == About){
                //Prompt to show help menu.
                HelpMenu();
            }
            else{
                //Any other action (i.e Licensing Info), prints it's this method.
                InfoMenu();
            }
        }
    }
    
    /**
     * This is for printing the help menu.
     */
    private void HelpMenu() {
        //Displays this message
        showInfoDialog("In this program, a robot goes through a maze trying to find the exit.\n\n"+
        
        				"Colors:\n"+
        				"Start - light blue\n"+
        				"Exit - green\n"+
        				"Robot - red\n"+
        				"Maze Wall - blue\n"+
        				"Dead End - yellow\n\n"+
        				
        				"Steps:\n"+
        				"1. Load a maze. (File -> Load Maze)\n"+
        				"2. Choose robot. (Robot -> 'RandomRobot')\n"+
        				"3. Run the program. (Go -> Run)\n"+
        				"4. Watch robot go through maze.\n"+
        				"5. Reset the maze. (Go -> Reset)\n"+
        				"6. Repeat with same or different maze and robots.\n\n"+
        				
        				"Robot Descriptions:\n"+
        				"Random Robot: moves randomly\n"+
        				"Right-Hand Robot: prefers moving right and forward\n"+
        				"Left-Hand Robot: prefers moving left and forward\n"+
        				"Look-Ahead Robot: marks dead ends and doesn't revisit them; no left/right preference\n"+
        				"Memory Robot: marks dead ends and remembers them after reset;  no left/right preference\n"+
        				"Phase Robot: right hand robot that can randomly phase through walls\n\n"+
        				
        				"Notes:\n"+
        				"- Maze files separate from this program. Files must be in correct format for program to work.");
    }
    
    /**
     * This is for printing the information menu
     */
    private void InfoMenu(){
        //This statement is shown
        showInfoDialog("Robot Maze Program\n\nAuthors: Sherri Harms, Jake Lee\nEdition: 4.0\nDate: 05/02/2024");
    }

    /**
     * (This method is complete already.)
     * Paints the movement of the robot through the Maze
     * Assumes the chooseMoveDirection and move methods for each robot
     * operate on an int value for the direction
     */
    public void move(){
        int direction = robot.chooseMoveDirection();
        robot.move(direction);
        
        pane.paint();

        if(robot.solved()) {
            timeline.stop();
            Reset.setDisable(false);
        }
        	
    }
    
    /**
     * resets the robot in the maze to the start
     */
    public void resetMaze() {
    	maze.setCell(robot.getCurrentRow(), robot.getCurrentCol(), 'X'); //resets end cell to not have robot in it
    	Reset.setDisable(true); //reset button not available
    	robot.setCurrentRow(maze.getStartRow()); //place robot back at start row
    	robot.setCurrentCol(maze.getStartCol()); //place robot back at start col
    	pane.paint();
    }
    
    /**
     * Creates a simple alert pop-up to display a once-off message
     * @param message The message to display
     */
    private void showInfoDialog(String message){
        Alert a = (new Alert(Alert.AlertType.INFORMATION, message, ButtonType.OK));
        a.getDialogPane().setMinHeight(Region.USE_PREF_SIZE); // stretch box to show all of message
        a.show();
    }
}
