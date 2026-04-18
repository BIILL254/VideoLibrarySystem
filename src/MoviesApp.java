import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class MoviesApp extends Application {

    @Override
    public void start(Stage stage) {

        Text genreLabel     = new Text("Genres:");
        Text nameLabel      = new Text("Name:");
        Text registeredLabel = new Text("Registered:");

        ComboBox<String> genreCombo      = new ComboBox<>();
        TextField nameField              = new TextField();
        ComboBox<String> registeredCombo = new ComboBox<>();

        // Pre-load some sample genres (in real app these come from GenresApp)
        genreCombo.getItems().addAll("Action", "Comedy", "Drama", "Horror");

        Button saveBtn   = new Button("Save Movie");
        Button removeBtn = new Button("Remove Movie");

        saveBtn.setMaxWidth(Double.MAX_VALUE);
        removeBtn.setMaxWidth(Double.MAX_VALUE);
        genreCombo.setMaxWidth(Double.MAX_VALUE);
        registeredCombo.setMaxWidth(Double.MAX_VALUE);

        GridPane gridPane = new GridPane();
        gridPane.setMinSize(500, 400);
        gridPane.setPadding(new Insets(30, 40, 30, 40));
        gridPane.setVgap(15);
        gridPane.setHgap(15);
        gridPane.setAlignment(Pos.CENTER);

        gridPane.add(genreLabel,      0, 0);
        gridPane.add(genreCombo,      1, 0);
        gridPane.add(nameLabel,       0, 1);
        gridPane.add(nameField,       1, 1);
        gridPane.add(saveBtn,         1, 2);
        gridPane.add(registeredLabel, 0, 3);
        gridPane.add(registeredCombo, 1, 3);
        gridPane.add(removeBtn,       1, 4);

        String btnStyle =
            "-fx-background-color: darkslateblue;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 13pt;" +
            "-fx-cursor: hand;";
        String labelStyle = "-fx-font: normal bold 16px 'serif';";

        saveBtn.setStyle(btnStyle);
        removeBtn.setStyle(btnStyle);
        genreLabel.setStyle(labelStyle);
        nameLabel.setStyle(labelStyle);
        registeredLabel.setStyle(labelStyle);
        gridPane.setStyle("-fx-background-color: BEIGE;");

        // SAVE MOVIE LOGIC
        saveBtn.setOnAction(e -> {
            String movieName = nameField.getText().trim();
            if (!movieName.isEmpty()) {
                registeredCombo.getItems().add(movieName);
                nameField.clear();
            }
        });

        // REMOVE MOVIE LOGIC
        removeBtn.setOnAction(e -> {
            String selected = registeredCombo.getValue();
            if (selected != null) {
                registeredCombo.getItems().remove(selected);
                registeredCombo.setValue(null);
            }
        });

        Scene scene = new Scene(gridPane);
        stage.setTitle("Movie Library System - Movies");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}