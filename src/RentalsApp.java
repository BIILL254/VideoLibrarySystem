import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class RentalsApp extends Application {

    @Override
    public void start(Stage stage) {

        Text customerLabel  = new Text("Customer:");
        Text genreLabel     = new Text("Genre:");
        Text moviesLabel    = new Text("Movies:");
        Text borrowedLabel  = new Text("Borrowed:");
        Text returnedLabel  = new Text("Returned:");

        ComboBox<String> customerCombo = new ComboBox<>();
        ComboBox<String> genreCombo    = new ComboBox<>();
        ComboBox<String> moviesCombo   = new ComboBox<>();
        ComboBox<String> borrowedCombo = new ComboBox<>();
        ComboBox<String> returnedCombo = new ComboBox<>();

        // Sample data
        customerCombo.getItems().addAll("Alice", "Bob", "Carol");
        genreCombo.getItems().addAll("Action", "Comedy", "Drama");
        moviesCombo.getItems().addAll("Movie A", "Movie B", "Movie C");

        Button saveRentalBtn  = new Button("Save Rental");
        Button returnMovieBtn = new Button("Return Movie");

        saveRentalBtn.setMaxWidth(Double.MAX_VALUE);
        returnMovieBtn.setMaxWidth(Double.MAX_VALUE);

        customerCombo.setMaxWidth(Double.MAX_VALUE);
        genreCombo.setMaxWidth(Double.MAX_VALUE);
        moviesCombo.setMaxWidth(Double.MAX_VALUE);
        borrowedCombo.setMaxWidth(Double.MAX_VALUE);
        returnedCombo.setMaxWidth(Double.MAX_VALUE);

        GridPane gridPane = new GridPane();
        gridPane.setMinSize(520, 520);
        gridPane.setPadding(new Insets(30, 40, 30, 40));
        gridPane.setVgap(15);
        gridPane.setHgap(15);
        gridPane.setAlignment(Pos.CENTER);

        gridPane.add(customerLabel,  0, 0);
        gridPane.add(customerCombo,  1, 0);
        gridPane.add(genreLabel,     0, 1);
        gridPane.add(genreCombo,     1, 1);
        gridPane.add(moviesLabel,    0, 2);
        gridPane.add(moviesCombo,    1, 2);
        gridPane.add(saveRentalBtn,  1, 3);
        gridPane.add(borrowedLabel,  0, 4);
        gridPane.add(borrowedCombo,  1, 4);
        gridPane.add(returnMovieBtn, 1, 5);
        gridPane.add(returnedLabel,  0, 6);
        gridPane.add(returnedCombo,  1, 6);

        String btnStyle =
            "-fx-background-color: darkslateblue;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 13pt;" +
            "-fx-cursor: hand;";
        String labelStyle = "-fx-font: normal bold 16px 'serif';";

        saveRentalBtn.setStyle(btnStyle);
        returnMovieBtn.setStyle(btnStyle);
        customerLabel.setStyle(labelStyle);
        genreLabel.setStyle(labelStyle);
        moviesLabel.setStyle(labelStyle);
        borrowedLabel.setStyle(labelStyle);
        returnedLabel.setStyle(labelStyle);
        gridPane.setStyle("-fx-background-color: BEIGE;");

        // SAVE RENTAL LOGIC
        saveRentalBtn.setOnAction(e -> {
            String movie = moviesCombo.getValue();
            if (movie != null) {
                borrowedCombo.getItems().add(movie);
                moviesCombo.setValue(null);
            }
        });

        // RETURN MOVIE LOGIC
        returnMovieBtn.setOnAction(e -> {
            String movie = borrowedCombo.getValue();
            if (movie != null) {
                borrowedCombo.getItems().remove(movie);
                borrowedCombo.setValue(null);
                returnedCombo.getItems().add(movie);
            }
        });

        Scene scene = new Scene(gridPane);
        stage.setTitle("Movie Library System - Rentals");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}