module com.example.wikigrindpane {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.wikigrindpane to javafx.fxml;
    exports com.example.wikigrindpane;
}