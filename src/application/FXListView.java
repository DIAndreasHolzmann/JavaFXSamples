package application;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class FXListView extends Application  {


    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("ListView Beispiel");

        ListView<String> listView = new ListView<String>();

        // Wieviele Zeilen können gleichzeitig gewählt werden
        listView.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        //listView.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        listView.getItems().add("VW");
        listView.getItems().add("Audi");
        listView.getItems().add("Porsche");

        Button button = new Button("View auslesen");
        button.setOnAction( _ -> { 
        	// Single Selection Mode
        	// Im Multi Mode wird mit den Methoden getSelectedIndex() und
        	// getSelectedItem() nur eine der gewählten Zeile angesprochen.
        	int idx =  listView.getSelectionModel().getSelectedIndex();
        	String sel = listView.getSelectionModel().getSelectedItem();
        	System.out.println("SINGLE: index = " + idx +  ", item = " + sel);
        	
        	// Multiple Selection Mode
        	// Abarbeitung im Multi Mode:
        	System.out.println("MULTI:");
            //==================================
            ObservableList<Integer> selectedIndices = 
            		listView.getSelectionModel().getSelectedIndices();
            for(Integer i : selectedIndices){
                System.out.println("ind = " + i );
            }
            
            ObservableList<String> selectedItems= listView.getSelectionModel().getSelectedItems();
            for (String s : selectedItems) {
            	System.out.println("Selected: " +  s);
            }
        });


        VBox vBox = new VBox(listView, button);

        Scene scene = new Scene(vBox, 200, 200);
        primaryStage.setScene(scene);
        primaryStage.show();


    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}
