module org.example.csc325javafxproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.csc325javafxproject to javafx.fxml;
    exports org.example.csc325javafxproject;
}