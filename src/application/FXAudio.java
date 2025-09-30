package application;

import java.io.File;
import java.net.MalformedURLException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class FXAudio extends Application {

	private AudioClip audioClip;
	 
	
	public static void main(String[] args) {
		Application.launch(args);
	}
	
	
	@Override
	public void start(Stage stage) throws MalformedURLException {
		Button playBtn = new Button("Play");
		Button stopBtn = new Button("Stop");
        // Load a sound file
		File mediaFile =  new File("C:\\Windows\\Media\\Alarm01.wav");	
	    // erzeuge den URL-Pfad:
		// Url-Pfad: file:/C:/Windows/Media/Alarm01.wav
		String mediaPath = mediaFile.toURI().toURL().toString();
		audioClip = new AudioClip(mediaPath);

		// Set event handlers for buttons
		// use the parameter name _ to for parameter that is not used
		playBtn.setOnAction( _ -> audioClip.play());
		stopBtn.setOnAction( _ -> audioClip.stop());
		
		// HBOX Constructor with spacing and children
		HBox hbox = new HBox(5, playBtn, stopBtn);
		hbox.setStyle("-fx-padding: 10;");
		
		Text msg = new Text(mediaPath);
		VBox root = new VBox(5, msg, hbox);
		Scene scene = new Scene(root);
		stage.setScene(scene);
		stage.setTitle("Playing Short Audio Clips");
		stage.show();
	}
}
