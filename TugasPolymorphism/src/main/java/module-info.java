module com.example.tugaspolymorphism {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.tugaspolymorphism to javafx.fxml;
    exports com.example.tugaspolymorphism;
}