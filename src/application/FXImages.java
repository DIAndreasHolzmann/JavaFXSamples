package application;
	
import java.io.File;

/*
 *  Einbinden von Bildern geht denkbar einfach:

 Image im = new Image("bart.png");
 ImageView v = new ImageView(im);


 Das Bild soll im src-Verzeichnis liegen. In diesem Beispiel liegt das Bild bart.png unter src/images.
 Ein ImageView kann, so wie jedes Steuerelement an jeder beliebigen Stelle in der Anwendung
 eingefügt werden. 

 Auch auf einen Button kann schnell ein Bild gesetzt werden:
 
 Image im1 = new Image("images/icons/accessories-calculator.png");
 Button b1 = new Button("");
 b1.setGraphic(new ImageView(im1));
  
a) Bildmodifikationen vor der Darstellung
 Es ist auch möglich, Modifikationen vorzunehmen, wie ein Bild eingebunden werden soll. So kann 
 man z.B. nur Teile eines Bildes einbinden:
 
 ImageView imageView = new ImageView(playImg);
 imageView.setFitWidth(300); 
 imageView.setFitHeight(300);
 imageView.setViewport(new Rectangle2D(20,20,10,10)); //x,y,breite,höhe
 
 
b) Hintergrundbild
 Ein Hintergrundbild kann auf jedes beliebiges Steuerelement oder Layout gesetzt werden:
 
 GridPane grid = new GridPane();
 Image im = new Image("images/bart.png");
 
 * Das sind die Parameter:
 * image: Das Bild
 * repeatX: Wird das Bild in X-Richtung wiederholt
 * repeatY: Wird das Bild in Y-Richtung wiederholt
 * position: Wo soll das Bild angezeigt werden
 * size: Wie groß soll das Hintergrundbild dargestellt werden:
 
 BackgroundImage bi = new BackgroundImage(im, BackgroundRepeat.REPEAT,BackgroundRepeat.NO_REPEAT, 
 BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
 grid.setBackground(new Background(bi));
 */


import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;


public class FXImages extends Application {
	@Override
	public void start(Stage primaryStage) {
		try {	
			String path = "bin/img/bart.png";
			File img =  new File(path);
			String mediaPath = img.toURI().toURL().toString();
			System.out.println(mediaPath);
			
			Image im = new Image("file:./bin/img/file.png");
			
			System.out.println(im.getUrl());
			ImageView v = new ImageView(im);
			v.setFitHeight(100);
			v.setFitWidth(100);
		
			
		
			GridPane root = new GridPane();
			root.setHgap(10);
			root.setVgap(10);
			root.add(v, 0, 0);
			Scene scene = new Scene(root,400,700);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
			primaryStage.setTitle("Bilder einbinden");
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
