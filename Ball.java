

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import java.net.*;
import javafx.scene.layout.*;
import javafx.fxml.*;

/**
 * Write a description of JavaFX class Ball here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Ball extends Application
{
    // We keep track of the count, and label displaying the count:
    @FXML
    private Button ball;

    /**
     * The start method is the main entry point for every JavaFX application. 
     * It is called after the init() method has returned and after 
     * the system is ready for the application to begin running.
     *
     * @param  stage the primary stage for this application.
     */
    @Override
    public void start(Stage stage) throws java.io.IOException
    {
        ball = new Button();
        ball.setId("ball");
        URL url = getClass().getResource("ball.fxml");
        Pane pane = FXMLLoader.load(url);
        // JavaFX must have a Scene (window content) inside a Stage (window)
        Scene scene = new Scene(pane);
        stage.setTitle("Ball");
        stage.setScene(scene);
        ball.setOnAction(this::buttonClick);
        // Show the Stage (window)
        stage.show();
    }

    @FXML
    private void buttonClick(ActionEvent event)
    {
        // Counts number of button clicks and shows the result on a label
        System.out.println("hello");
    }
}
