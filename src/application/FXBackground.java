package application;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.Pane;

public class FXBackground extends Application {

    @Override
    public void start(Stage primaryStage) {
    	
        Image image = new Image("background.jpg"); // Ersetzen Sie durch Ihren Bildpfad
        
        BackgroundImage backgroundImage = new BackgroundImage(
        		image, 
        		BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT,
                BackgroundPosition.DEFAULT, 
                /*
                 * Parameters:
    			 * width - The width. Cannot be less than 0, except for the value of AUTO.
                 * height - The height. Cannot be less than 0, except for the value of AUTO.
                 * widthAsPercentage - Whether the width is to be interpreted as a percentage
                 * heightAsPercentage - Whether the height is to be interpreted as a percentage
                 * contain - Whether the image should be sized to fit within the Region maximally
                 * cover - Whether the image should be sized to "cover" the Region 
                 */
                new BackgroundSize (BackgroundSize.DEFAULT.getWidth(), 
                					BackgroundSize.DEFAULT.getHeight(), 
                					true, true, false, false)
                );

        Pane pane = new Pane();
        pane.setBackground(new Background(backgroundImage));

        // Fügen Sie dem Pane noch weitere Elemente hinzu
        pane.getChildren().add(new Button("Button"));

        Scene scene = new Scene(pane, 800, 600); // Ersetzen Sie die Dimensionen

        primaryStage.setTitle("Hintergrundbild");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}