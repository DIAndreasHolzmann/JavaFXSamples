module JavFXSamples {
	requires javafx.controls;
	requires javafx.media;
	requires javafx.web;
	
	opens application to javafx.graphics, javafx.fxml;
}
