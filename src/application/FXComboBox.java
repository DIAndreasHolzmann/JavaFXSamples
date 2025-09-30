package application;
import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
 
public class FXComboBox extends Application {
	
    public static void main(String[] args) {
        launch(args);
    }
      
    // Eingabefelder:
    // Final: KONSTANT, darf nicht geändert werden!
    
    final TextField subject = new TextField("");
    final ComboBox<String> emailComboBox = new ComboBox<String>();
    final ComboBox<String> priorityComboBox = new ComboBox<String>();
    final TextArea text = new TextArea ("");

    final Button button = new Button ("Senden");
    final Label notification = new Label ();

    
    @Override public void start(Stage stage) {
        stage.setTitle("ComboBoxSample");
      
        
        emailComboBox.getItems().addAll(
            "jacob.smith@example.com",
            "isabella.johnson@example.com",
            "ethan.williams@example.com",
            "emma.jones@example.com",
            "michael.brown@example.com"  
        );
        
        priorityComboBox.getItems().addAll(
            "Hoch",
            "Normal",
            "Niedrig"
        );   

        // Wert voreinstellen
        priorityComboBox.setValue("Normal");
        
        // Wert auslesen
        @SuppressWarnings("unused")
		String priority = priorityComboBox.getValue();
        
        // Binding
        StringProperty priorityProp =  new SimpleStringProperty();
        priorityProp.bindBidirectional(priorityComboBox.valueProperty());
        // Change Listener 
        priorityComboBox.valueProperty().addListener((event) -> priortyChanged());
        
        GridPane grid = new GridPane();
        grid.setVgap(4);
        grid.setHgap(10);
        grid.setPadding(new Insets(5, 5, 5, 5));
        
        grid.add(new Label("An: "), 0, 0);
        grid.add(emailComboBox, 1, 0);
        grid.add(new Label("Priorität: "), 2, 0);
        grid.add(priorityComboBox, 3, 0);
        grid.add(new Label("Betreff: "), 0, 1);
        grid.add(subject, 1, 1, 3, 1);            
        grid.add(text, 0, 2, 4, 1);
        grid.add(button, 0, 3);
        grid.add (notification, 1, 3, 3, 1);
        
        button.setOnAction( e -> sendenClick(e)); 
        
        Scene scene = new Scene(grid, 300,400);
        stage.setScene(scene);
        stage.show();
    }    
    
    
    private Object priortyChanged() {
		// TODO Auto-generated method stub
		return null;
	}


	private void sendenClick(ActionEvent e)  { 
    	// Überprüfung:
    	if (emailComboBox.getValue() != null && 
            ! emailComboBox.getValue().isEmpty() && 
            ! subject.getText().isEmpty()){
    		    String address = emailComboBox.getValue();
    			notification.setText("Nachricht gesendet an: " + address);   
    			emailComboBox.setValue(null);
        
    		if (priorityComboBox.getValue() != null && 
            !priorityComboBox.getValue().isEmpty()){
                priorityComboBox.setValue(null);
            }
    		// ...
    		// Senden ...
    		// Eingaben löschen
    		subject.clear();
    		text.clear();
    	} else {
    		notification.setText("Empfänger oder Betreff fehlt!"); 
    	}
    }
    
    
}
