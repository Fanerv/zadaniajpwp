module org.example.zadaniajpwp {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.zadaniajpwp to javafx.fxml;
    exports org.example.zadaniajpwp;
}