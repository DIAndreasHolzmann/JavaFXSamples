package application;
	


import java.util.function.UnaryOperator;

import javafx.application.Application;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ListChangeListener.Change;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;



public class FXMasterDetailView extends Application {
    // der Fensterinhalt
	private Scene mopedsScene;
	
	// das bearbeitete Moped
	private Moped selectedMoped;
	
	// Die Listenansicht
	private TableView<Moped> tableView;
	// Die Detailansicht
	private GridPane detailView;
	
	// Verwende ich um die aktuelle Aktion anzuzeigen
	private Text title;
	
	// Die Eingabefelder in der Detailansicht
	private TextField nameTextField ;
	private TextField baujahrTextField;
	private TextField psTextField;
	private TextField hubraumTextField;
	
	// Verwende ich um die Listenansicht zu deaktivieren, wenn ein Eintrag bearbeitet wird
	private VBox leftSide;
	
	
	
	
	// Eine Funktion um eine ObservableList(BeobachtbareListe) mit den Daten zu erstellen
	private ObservableList<Moped> readData () {	
		
		// Anpassen der Listendefinition um auf Änderungen in der Liste zu reagieren
		// Observable List mit Data Extractor:
		// => change callback reagiert AUCH auf Änderung der Elemente in der Liste
	    final ObservableList<Moped> l = FXCollections.observableArrayList(
	    		// Parameter: Data Extractor:  Observable Array 
	    		// Wird benötigt, um Änderungen innerhalb eines Objektes in der Liste
	    		// Zu erkennen: Lambda Ausdruck:
	    		// Für jeden Eintrag wird ein Array von Observable definiert
	    		// das mit den Properties des Objektes gebunden wird
	        	item -> new Observable[] { 
	        			// Aufzählen der Properties die dargestellt werden mit "," getrennt
	        				item.nameProperty(), 
	        				item.baujahrProperty(),
	        				item.hubraumProperty(), 
	        				item .psProperty() }
	        		);
	    
	    	   // Elemente hinzufügen
	           //  Werte aus der DB, Datei lesen
	           l.addAll(
	        		new Moped("Norton Manx", 1954, 53, 500),
	                new Moped("Moto Guzzi V8", 1957, 72, 500),
	                new Moped("BMW RS", 1953, 60, 500),
	                new Moped("Megola", 1924, 14, 640),
	                new Moped("B\u00F6hmerland", 1939, 24, 600)
	                );
	           
	           // Change Listener definieren um Änderungen in der Liste zu beobachten
	           //---------------------------------------------------------------------
	           // "? extends Moped" : bedeutet: eine Klasse die Moped ist oder von Moped ableitet
	           // der Listener erhält einen Parameter vom Typ: Change<? extends Moped> mit Namen c
	           // Lambda Ausdruck: für eine Änderung ist die im Lambd Ausdruck definierte Funktion auszuführen 
	           // Änderungen von bestehenden Einträgen
	           l.addListener( (Change<? extends Moped> c) -> {
	               while (c.next()) {   // Für jede Änderung
	            	   // Änderungen
	                  if (c.wasUpdated()) {  
	                	  int start = c.getFrom() ;
	                      int end = c.getTo() ;
	                      for (int i = start ; i < end ; i++) {
	                    	  Moped changedItem = c.getList().get(i);
	                          System.out.println("Element was updated to: " + changedItem );
	                      }
	                  }
	                  // gelöschte Einträge
	                  else if (c.wasRemoved()) {  
	                	  for (Moped removedItem : c.getRemoved()) {
	                		  System.out.println("Element: " + removedItem + " was removed");
	                	  }
	                  }
	                  // neue Einträge
	                  else if (c.wasAdded()) {
	                     for (Moped addedItem : c.getAddedSubList()) {
	                    	 System.out.println("Element: " + addedItem + " was added");
	                     }
	                  }
	              }
	          });
	     
	         return l;
    } 
	
	// Erzeuge Detailansicht für das Bearbeiten eines Mopeds
	private GridPane createMopedDetailView() {
		   
	     GridPane grid = new GridPane();
	     grid.setAlignment(Pos.CENTER);
	     grid.setHgap(10);
	     grid.setVgap(10);
	     grid.setPadding(new Insets(25));
	     
	     title = new Text("Details:");
	     title.setFont(Font.font("Tahoma", FontWeight.NORMAL, 20));
	     grid.add(title, 0, 0, 2, 1);
	     
	     // Input fields
	     Label nameLabel = new Label("Name:");
	     grid.add(nameLabel, 0, 1);
	     nameTextField = new TextField();
	     grid.add(nameTextField, 1, 1);
	    
	     // Beispiel für Überwachung der Eingabe bei Zahlenfeldern
	     UnaryOperator<TextFormatter.Change> filter = change -> {
	    	 String text = change.getText();
	    	 // Als EIngabe sind nur Zahlen erlaubt
	    	 if (text.matches("[0-9]*")) {
	    	     return change;
	    	 }
	    	 return null;
	     };
	   
	     // Input fields
	     Label baujahrLabel = new Label("Baujahr:");
	     grid.add(baujahrLabel, 0, 2);
	     baujahrTextField = new TextField();
	     TextFormatter<String> baujahrTextFormatter = new TextFormatter<>(filter);
	     baujahrTextField.setTextFormatter(baujahrTextFormatter);
	     grid.add(baujahrTextField, 1, 2);
	     
	     // Input fields
	     Label psLabel = new Label("PS:");
	     grid.add(psLabel, 0, 3);
	     psTextField = new TextField();
	     TextFormatter<String> psTextFormatter = new TextFormatter<>(filter);
	     psTextField.setTextFormatter(psTextFormatter);
	     grid.add(psTextField, 1, 3);
	   
	    	
	     // Input fields
	     Label hubraumLabel = new Label("Hubraum:");
	     grid.add(hubraumLabel, 0, 4);
	     hubraumTextField = new TextField();
	     // Eingabeüberwachung hinzufügen
	     TextFormatter<String> hubraumTextFormatter = new TextFormatter<>(filter);
	     hubraumTextField.setTextFormatter(hubraumTextFormatter);
	     grid.add(hubraumTextField, 1, 4);
	     
	     // Buttons zum Speichern und Abbrechen der Änderungen
	     Button cancelbtn = new Button("Abbruch");
	     cancelbtn.setOnAction(_ -> { onCancelClicked(); } );
	     grid.add(cancelbtn, 0, 5);
	     
	     Button savebtn = new Button("Speichern");
	     savebtn.setOnAction(_ -> { onSaveButtomClicked();} );
	     HBox hbBtn = new HBox(10);
	     hbBtn.setAlignment(Pos.BOTTOM_RIGHT);
	     hbBtn.getChildren().add(savebtn);
	     grid.add(hbBtn, 1, 5);
	     
	     return grid;
	}
	

/**
 * Creates a TableView for displaying Moped objects.
 *
 * @return a TableView configured to display Moped objects with columns for name, year of manufacture, horsepower, and engine displacement.
 */
	@SuppressWarnings("unchecked")
	private TableView<Moped> createMopedTableView() {
	
		// Für eine Tabellenansicht wird TableView verwendet
		TableView<Moped> view = new TableView<>();
		
		// Für jede angezeigte Spalte wird eine TableColumn erzeut
		TableColumn<Moped, String> nameCol = new TableColumn<Moped, String>("Name");
		// Das Property aus der Moped Klasse wird ausgewählt
	    nameCol.setCellValueFactory( p -> {return p.getValue().nameProperty();});
	    // Binden der Breite der Spalte
	    nameCol.prefWidthProperty().bind(view.widthProperty().multiply(0.45));

	    TableColumn<Moped, Integer> bjCol = new TableColumn<Moped, Integer>("Baujahr");
	    // Bei Zahlen, Boolschen Werten, Zeichen noch "asObject()" anhängen !!!
	    bjCol.setCellValueFactory( p -> {return p.getValue().baujahrProperty().asObject();});  
	    bjCol.prefWidthProperty().bind(view.widthProperty().multiply(0.2));
	       
	    TableColumn<Moped, Integer> psCol = new TableColumn<Moped, Integer>("PS");  
	    psCol.setCellValueFactory( p -> { return p.getValue().psProperty().asObject();});
	    psCol.prefWidthProperty().bind(view.widthProperty().multiply(0.1));
	  
	    TableColumn<Moped, Integer> ccmCol = new TableColumn<Moped, Integer>("Hubraum");
	    ccmCol.setCellValueFactory( p -> {return p.getValue().hubraumProperty().asObject();});
	    ccmCol.prefWidthProperty().bind(view.widthProperty().multiply(0.25));
	   
	    view.getColumns().addAll(nameCol, bjCol, psCol, ccmCol);
	    view.setItems(readData());
	        
	    view.setOnMouseClicked( e -> {
	        	if (e.getClickCount() > 1) {
	        		onTableDoubleClick();
	        	}
	        });
	 
		return view;
	}
	
	public Scene createMopedsScene() {
		// Zusammensetzen der Teile 
        tableView =  createMopedTableView();
        tableView.setPrefWidth(400);
        detailView = createMopedDetailView();
        detailView.setDisable(true);
   
        Button deletebtn = new Button("Löschen");
	    deletebtn.setOnAction(_ -> { onDeleteButtomClicked();} );

	    Button addbtn = new Button("Neu");
	    addbtn.setOnAction(_ -> { onAddButtomClicked();} );
        HBox tableBottom =  new HBox(10);
        
        tableBottom.getChildren().add(addbtn);
        tableBottom.getChildren().add(deletebtn);
        
        leftSide =  new VBox(10);
        leftSide.getChildren().add(tableView);
        leftSide.getChildren().add(tableBottom);
        leftSide.paddingProperty().set(new Insets(10));
        
        HBox box =  new HBox();
        box.getChildren().add(leftSide);
        box.getChildren().add(detailView);
       
		Scene scene = new Scene(box);
		return scene; 
	}
	
    public void onTableDoubleClick() {
    	// check the table's selected item and get selected item
    	if (tableView.getSelectionModel().getSelectedItem() != null) {
    		// Wir merken uns das ausgewählte Moped
    		selectedMoped = tableView.getSelectionModel().getSelectedItem();
    		if (selectedMoped != null) {
    			title.setText("Ändern");
    			nameTextField.setText(selectedMoped.getName());
    			baujahrTextField.setText(""+selectedMoped.getBaujahr());
    			psTextField.setText(""+selectedMoped.getPs());
    			hubraumTextField.setText(""+selectedMoped.getHubraum());
    			detailView.setDisable(false);
    			leftSide.setDisable(true);
    		}
    	}
   }
   
   
    public void onDeleteButtomClicked() {
	   Moped sel = tableView.getSelectionModel().getSelectedItem();
	   if (sel != null) {
		   // Conf
		   tableView.getItems().remove(sel);
	   }
   }
   
   
   public void onAddButtomClicked() {
	   selectedMoped = null;
	   title.setText("Neu");
	   detailView.setDisable(false);
	   leftSide.setDisable(true);   
	   
   }
   
   // Speichern
   public void onSaveButtomClicked() {
	   if (selectedMoped !=  null) {
		   // Wir schreiben die Änderungen ins gemerkte Moped zurück.
		   // Nicht in das aktuell ausgewählte Moped!
  		   selectedMoped.setName(nameTextField.getText());
  		   int val = Integer.parseUnsignedInt(baujahrTextField.getText());
  		   selectedMoped.setBaujahr(val);
  		   val = Integer.parseUnsignedInt(psTextField.getText());
  		   selectedMoped.setPs(val);
  		   val = Integer.parseUnsignedInt(hubraumTextField.getText());
  		   selectedMoped.setHubraum(val);
  	 	} else {
  	 		Moped newItem =  new Moped();
  	 		newItem.setName(nameTextField.getText());
  	 		int val = Integer.parseUnsignedInt(baujahrTextField.getText());
  	 		newItem.setBaujahr(val);
  	 		val = Integer.parseUnsignedInt(psTextField.getText());
  	 		newItem.setPs(val);
  	 		val = Integer.parseUnsignedInt(hubraumTextField.getText());
  	 		newItem.setHubraum(val);
  	 		tableView.getItems().add(newItem);
   
  	 	} 
	   // Felder löschen und Tabellenansicht aktivieren
	   onCancelClicked();
   }
   
   // Abbrechen der Änderung
   public void onCancelClicked() {
	   nameTextField.clear();
	   baujahrTextField.clear();
	   psTextField.clear();
	   hubraumTextField.clear();
	   selectedMoped = null;
	   detailView.setDisable(true);
	   leftSide.setDisable(false);
	   title.setText("Detail");
   }
   
    @Override
   public void start(Stage stage) {
       stage.setTitle("Mopeds");
       stage.setWidth(700);
       stage.setHeight(300);
       
       // create the different scenes
       mopedsScene = createMopedsScene();
       
       // Read data
       tableView.setItems( readData() );
       
       // show one of them
       stage.setScene(mopedsScene);
       stage.show(); 
   }
   
   public static void main(String[] args) {
        launch(args);
    }
} 