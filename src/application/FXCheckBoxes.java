package application;
import javafx.application.Application;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.Scene; 
import javafx.scene.control.*; 
import javafx.scene.layout.*; 
import javafx.geometry.Insets;
import javafx.stage.Stage; 

public class FXCheckBoxes extends Application { 

	// launch the application 
	public void start(Stage s) 
	{ 
		// set title for the stage 
		s.setTitle("creating CheckBox and RadioBox"); 

		// create a tile pane 
		VBox cb = new VBox(10); 
		cb.setPadding(new Insets(10));
		
		CheckBox c = new CheckBox("green"); 
	
		c.setSelected(true);
		// Wert lesen
		@SuppressWarnings("unused")
		boolean valueCB = c.isSelected();
		
		// Binding
		BooleanProperty boolProp =  new SimpleBooleanProperty(true);
		boolProp.bindBidirectional(c.selectedProperty());
	
		


		// create a label 
		Label l1 = new Label("Check box"); 
		cb.getChildren().addAll(l1,c); 
		
		
		 // create a toggle group 
        ToggleGroup tg = new ToggleGroup();     
        // ##################################################################
        // create radiobuttons 
        RadioButton r1 = new RadioButton("male"); 
        RadioButton r2 = new RadioButton("female"); 
        RadioButton r3 = new RadioButton("others"); 
  
        // add radiobuttons to toggle group 
        r1.setToggleGroup(tg); 
        r2.setToggleGroup(tg); 
        r3.setToggleGroup(tg); 
        
		// add label 
        // create a label 
        Label l2 = new Label("Radio box"); 
        VBox rb =  new VBox(10);
        rb.setPadding(new Insets(10));
        rb.getChildren().addAll(l2,r1,r2,r3); 
        
        
        // Default Wert
        r1.setSelected(true);
        
        // Auslesen einer RadioBox
        @SuppressWarnings("unused")
		boolean value2 = r1.isSelected();
        
        
     		
			
        Label l3 = new Label("");
        VBox pane = new VBox(10);
        pane.getChildren().addAll(cb, rb, l3);
      	

        // Auslesen der ausgewählten RadioBox
        
        RadioButton rbSelected = (RadioButton)tg.getSelectedToggle(); 
        if (rbSelected != null) { 
        	// ...
        	l3.setText(rbSelected.getText() + " ist ausgewählt"); 
        }
           
        // add a change listener 
        tg.selectedToggleProperty().addListener( (_) -> onRadioChange(tg, l3) );
     
		// create a scene 
		Scene sc = new Scene(pane, 350, 200); 

		// set the scene 
		s.setScene(sc); 

		s.show(); 
	} 

	private void onRadioChange(ToggleGroup tg, Label l) {

        RadioButton rb = (RadioButton)tg.getSelectedToggle(); 

        if (rb != null) { 
            String s = rb.getText(); 

            // change the label 
            l.setText(s + " selected"); 
        } 
	}	
		
	public static void main(String args[]) 
	{ 
		// launch the application 
		launch(args); 
	} 
} 
