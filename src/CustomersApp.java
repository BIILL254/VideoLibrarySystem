import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class CustomersApp extends Application {

    @Override
    public void start(Stage stage) {

        Text nameLabel       = new Text("Name:");
        Text phoneLabel      = new Text("Phone:");
        Text emailLabel      = new Text("Email:");
        Text registeredLabel = new Text("Registered:");

        TextField nameField  = new TextField();
        TextField phoneField = new TextField();
        TextField emailField = new TextField();
        ComboBox<String> registeredCombo = new ComboBox<>();

        Button saveBtn   = new Button("Save Customer");
        Button removeBtn = new Button("Remove Customer");

        saveBtn.setMaxWidth(Double.MAX_VALUE);
        removeBtn.setMaxWidth(Double.MAX_VALUE);
        registeredCombo.setMaxWidth(Double.MAX_VALUE);

        GridPane gridPane = new GridPane();
        gridPane.setMinSize(500, 420);
        gridPane.setPadding(new Insets(30, 40, 30, 40));
        gridPane.setVgap(15);
        gridPane.setHgap(15);
        gridPane.setAlignment(Pos.CENTER);

        gridPane.add(nameLabel,       0, 0);
        gridPane.add(nameField,       1, 0);
        gridPane.add(phoneLabel,      0, 1);
        gridPane.add(phoneField,      1, 1);
        gridPane.add(emailLabel,      0, 2);
        gridPane.add(emailField,      1, 2);
        gridPane.add(saveBtn,         1, 3);
        gridPane.add(registeredLabel, 0, 4);
        gridPane.add(registeredCombo, 1, 4);
        gridPane.add(removeBtn,       1, 5);

        String btnStyle =
            "-fx-background-color: darkslateblue;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 13pt;" +
            "-fx-cursor: hand;";
        String labelStyle = "-fx-font: normal bold 16px 'serif';";

        saveBtn.setStyle(btnStyle);
        removeBtn.setStyle(btnStyle);
        nameLabel.setStyle(labelStyle);
        phoneLabel.setStyle(labelStyle);
        emailLabel.setStyle(labelStyle);
        registeredLabel.setStyle(labelStyle);
        gridPane.setStyle("-fx-background-color: BEIGE;");

        // SAVE CUSTOMER LOGIC
        saveBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            if (!name.isEmpty()) {
                // Store as "Name | Phone | Email" in combo for display
                String entry = name + " | " + phoneField.getText().trim();
                registeredCombo.getItems().add(entry);
                nameField.clear();
                phoneField.clear();
                emailField.clear();
            }
        });

        // REMOVE CUSTOMER LOGIC
        removeBtn.setOnAction(e -> {
            String selected = registeredCombo.getValue();
            if (selected != null) {
                registeredCombo.getItems().remove(selected);
                registeredCombo.setValue(null);
            }
        });

        Scene scene = new Scene(gridPane);
        stage.setTitle("Movie Library System - Customers");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}