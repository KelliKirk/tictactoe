package tictactoe;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class TicTacToeApplication extends Application {

    private String currentPlayer = "X";
    private boolean gameEnded = false;
    private Button[][] buttons = new Button[3][3];

    @Override
    public void start(Stage window) {
        // Create the main layout
        BorderPane layout = new BorderPane();

        // Create the status label at the top
        Label statusLabel = new Label("Turn: X");
        statusLabel.setFont(Font.font("Monospaced", 20));
        layout.setTop(statusLabel);
        BorderPane.setAlignment(statusLabel, Pos.CENTER);
        BorderPane.setMargin(statusLabel, new Insets(10, 10, 10, 10));

        // Create the GridPane for the game board
        GridPane gridPane = new GridPane();
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(10, 10, 10, 10));

        // Create 9 buttons in a 3x3 grid
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                Button btn = new Button(" ");
                btn.setFont(Font.font("Monospaced", 40));
                btn.setPrefSize(100, 100);

                // Store references for checking win conditions
                buttons[row][col] = btn;

                // Create final variables for lambda expression
                final int currentRow = row;
                final int currentCol = col;

                // Add event handler
                btn.setOnAction((event) -> {
                    // Check if game has ended
                    if (gameEnded) {
                        return;
                    }

                    // Check if button is already taken
                    if (!btn.getText().trim().isEmpty()) {
                        return;
                    }

                    // Store the current player before changing turns
                    String player = currentPlayer;

                    // Place the symbol
                    btn.setText(player);

                    // Check for win condition
                    if (checkWin()) {
                        statusLabel.setText("The end!");
                        gameEnded = true;
                        return;
                    }

                    // Switch turns
                    if (currentPlayer.equals("X")) {
                        currentPlayer = "O";
                    } else {
                        currentPlayer = "X";
                    }

                    // Update status label
                    statusLabel.setText("Turn: " + currentPlayer);
                });

                gridPane.add(btn, col, row);
            }
        }

        layout.setCenter(gridPane);

        // Create the scene and show the window
        Scene scene = new Scene(layout);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        window.setScene(scene);
        window.setTitle("TicTacToe");
        window.show();
    }

    private boolean checkWin() {
        // Check rows
        for (int row = 0; row < 3; row++) {
            if (!buttons[row][0].getText().trim().isEmpty() &&
                    buttons[row][0].getText().equals(buttons[row][1].getText()) &&
                    buttons[row][1].getText().equals(buttons[row][2].getText())) {
                return true;
            }
        }

        // Check columns
        for (int col = 0; col < 3; col++) {
            if (!buttons[0][col].getText().trim().isEmpty() &&
                    buttons[0][col].getText().equals(buttons[1][col].getText()) &&
                    buttons[1][col].getText().equals(buttons[2][col].getText())) {
                return true;
            }
        }

        // Check diagonal (top-left to bottom-right)
        if (!buttons[0][0].getText().trim().isEmpty() &&
                buttons[0][0].getText().equals(buttons[1][1].getText()) &&
                buttons[1][1].getText().equals(buttons[2][2].getText())) {
            return true;
        }

        // Check diagonal (top-right to bottom-left)
        if (!buttons[0][2].getText().trim().isEmpty() &&
                buttons[0][2].getText().equals(buttons[1][1].getText()) &&
                buttons[1][1].getText().equals(buttons[2][0].getText())) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        launch(TicTacToeApplication.class);
    }
}