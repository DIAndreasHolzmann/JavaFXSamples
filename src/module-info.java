module JavFXSamples {
	requires javafx.controls;
	
	opens test.application to javafx.graphics, javafx.fxml;
}
