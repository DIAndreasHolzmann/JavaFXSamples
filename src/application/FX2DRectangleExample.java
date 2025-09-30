
package application;
	
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;


public class FX2DRectangleExample extends Application {

	@Override
	public void start(Stage stage) {
		// x=0, y=0, width=100, height=50, fill=LIGHTGRAY, stroke=null
		Rectangle rect1 = new Rectangle(100, 50, Color.LIGHTGRAY);

		// x=120, y=20, width=100, height=50, fill=WHITE, stroke=BLACK 
		Rectangle rect2 = new Rectangle(120, 20, 100, 50);
		rect2.setFill(Color.AQUA);
		rect2.setStroke(Color.BLACK);
		rect2.setArcWidth(10);
		rect2.setArcHeight(10);
	
		// Container für andere Elemente
		Pane root = new Pane();
		root.getChildren().addAll(rect1, rect2);
		Scene scene = new Scene(root);
		stage.setScene(scene);
		stage.setTitle("Using Rectangles");
		stage.show();
	}
	public static void main(String[] args) {
		launch(args);
	}
}

