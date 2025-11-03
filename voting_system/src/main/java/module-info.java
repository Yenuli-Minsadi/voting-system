module edu.voting_system {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.voting_system to javafx.fxml;
    exports edu.voting_system;
}