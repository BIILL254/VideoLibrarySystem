import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class GenresApp extends Application {

    @Override
    public void start(Stage stage) {

        // Step 1: Create label Name
        Text text1 = new Text("Name:");

        // Step 2: Create label Registered
        Text text2 = new Text("Registered:");

        // Step 3: Create TextField for name
        TextField textField1 = new TextField();

        // Step 4: Create ComboBox for Registered
        ComboBox<String> comboBox = new ComboBox<>();

        // Step 5: Create Buttons
        Button button1 = new Button("Save");
        Button button2 = new Button("Remove");

        // Make buttons fill full width
        button1.setMaxWidth(Double.MAX_VALUE);
        button2.setMaxWidth(Double.MAX_VALUE);

        // Step 6: Create GridPane
        GridPane gridPane = new GridPane();

        // Step 7: Set size
        gridPane.setMinSize(500, 350);

        // Step 8: Set padding
        gridPane.setPadding(new Insets(30, 40, 30, 40));

        // Step 9: Set vertical and horizontal gaps
        gridPane.setVgap(15);
        gridPane.setHgap(15);

        // Step 10: Set alignment
        gridPane.setAlignment(Pos.CENTER);

        // Step 11: Add nodes to the grid (column, row)
        gridPane.add(text1, 0, 0);
        gridPane.add(textField1, 1, 0);
        gridPane.add(button1, 1, 1);

        gridPane.add(text2, 0, 2);
        gridPane.add(comboBox, 1, 2);
        gridPane.add(button2, 1, 3);

        // Step 12: Style the nodes
        button1.setStyle(
            "-fx-background-color: darkslateblue;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 13pt;" +
            "-fx-cursor: hand;"
        );
        button2.setStyle(
            "-fx-background-color: darkslateblue;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 13pt;" +
            "-fx-cursor: hand;"
        );
        text1.setStyle("-fx-font: normal bold 16px 'serif';");
        text2.setStyle("-fx-font: normal bold 16px 'serif';");
        gridPane.setStyle("-fx-background-color: BEIGE;");
        comboBox.setMaxWidth(Double.MAX_VALUE);
        textField1.setMaxWidth(Double.MAX_VALUE);

        // ----- SAVE BUTTON LOGIC -----
        button1.setOnAction(e -> {
            String genreName = textField1.getText().trim();
            if (!genreName.isEmpty()) {
                comboBox.getItems().add(genreName);
                textField1.clear();
            }
        });

        // ----- REMOVE BUTTON LOGIC -----
        button2.setOnAction(e -> {
            String selected = comboBox.getValue();
            if (selected != null) {
                comboBox.getItems().remove(selected);
                comboBox.setValue(null);
            }
        });

        // Step B: Create the Scene
        Scene scene = new Scene(gridPane);

        // Step C: Set up the Stage
        stage.setTitle("Movie Library System - Genres");
        stage.setScene(scene);
        stage.show();
    }

    // Step D: Main method
    public static void main(String[] args) {
        launch(args);
    }
}