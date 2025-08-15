import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class SudokuController {

    @FXML
    private GridPane gridPane;

    @FXML
    private Button solveButton;

    @FXML
    private Button newPuzzleButton;

    private TextField[][] cells = new TextField[9][9];
    private SudokuGenerator generator = new SudokuGenerator();
    private SudokuSolver solver = new SudokuSolver();
    private int[][] board;

    @FXML
    public void initialize() {
        // Create 9x9 TextFields
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                TextField tf = new TextField();
                tf.setPrefWidth(50);
                tf.setPrefHeight(50);
                tf.setStyle("-fx-font-size: 18; -fx-alignment: center;");
                cells[row][col] = tf;
                gridPane.add(tf, col, row);
            }
        }

        generateNewPuzzle();

        // Attach button actions
        if (solveButton != null) solveButton.setOnAction(e -> solvePuzzle());
        if (newPuzzleButton != null) newPuzzleButton.setOnAction(e -> generateNewPuzzle());
    }

    private void renderBoard() {
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] != 0) {
                    cells[row][col].setText(String.valueOf(board[row][col]));
                    cells[row][col].setEditable(false);
                } else {
                    cells[row][col].setText("");
                    cells[row][col].setEditable(true);
                }
            }
        }
    }

    private void solvePuzzle() {
        solver.solve(board);
        renderBoard();
    }

    private void generateNewPuzzle() {
        board = generator.generatePuzzle(35); // Medium difficulty
        renderBoard();
    }
}
