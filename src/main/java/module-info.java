module com.example.tictactoe {
    requires javafx.controls;
    requires javafx.fxml;

    exports tictactoe;
    opens tictactoe to javafx.graphics, javafx.fxml;
}