package application;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class FX2DZellen extends Application {
	public static void main(String[] args) {
		Application.launch(args);
	}

	@Override
	public void start(Stage stage) {
		

		Pane fl1 = new Pane();
		
		Ellipse c2 = new Ellipse(
				fl1.getWidth() / 2, 
				fl1.getHeight() / 2, 
				fl1.getWidth() / 2 - 10, 
				fl1.getHeight() / 2 - 10);
		 // Ursprung an die Mitte der Zelle binden
		c2.centerXProperty().bind(fl1.widthProperty().divide(2));
		c2.centerYProperty().bind(fl1.heightProperty().divide(2));
		  
		// Größe an die Zellengröße binden
		c2.radiusXProperty().bind(fl1.widthProperty().divide(2).subtract(10));        
		c2.radiusYProperty().bind(fl1.heightProperty().divide(2).subtract(10)); 
		  
		// Rahmen und Farben setzen
		c2.setStroke(Color.BLACK);
		c2.setStrokeWidth(2);
		c2.setFill(Color.YELLOW);
		
		Rectangle rect1 = new Rectangle(0, 0, fl1.getWidth(), fl1.getHeight());
		// Größe an die Zellengröße binden
		rect1.widthProperty().bind(fl1.widthProperty());        
		rect1.heightProperty().bind(fl1.heightProperty()); 				
		rect1.setFill(Color.BLUE);
		
		fl1.getChildren().add(rect1);
		fl1.getChildren().add(c2);
		
		Scene scene = new Scene(fl1);
		stage.setScene(scene);
		stage.setTitle("Zelle");
		stage.show();	
	}

}
