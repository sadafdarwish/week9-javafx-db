package snippet;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.*;
import java.time.LocalDate;

public class EmploymentApp extends Application {

    // one TextArea for the whole UI
    private TextArea outputArea;

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();

        // === RIGHT (output area for displaying records) ===
        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefWidth(250);
        root.setRight(outputArea);

        // === TOP IMAGE ===
        HBox northBox = new HBox();
        northBox.setAlignment(Pos.CENTER);
        northBox.setPadding(new Insets(10));
        ImageView imageView = new ImageView(
                new Image("https://upload.wikimedia.org/wikipedia/commons/7/7a/Basketball.png")
        );
        imageView.setFitWidth(100);
        imageView.setFitHeight(100);
        northBox.getChildren().add(imageView);
        root.setTop(northBox);

        // === BOTTOM DATE ===
        HBox southBox = new HBox();
        southBox.setAlignment(Pos.CENTER);
        southBox.setPadding(new Insets(10));
        Label dateLabel = new Label("Today's Date: " + LocalDate.now());
        southBox.getChildren().add(dateLabel);
        root.setBottom(southBox);

        // === CENTER FORM ===
        GridPane form = new GridPane();
        form.setPadding(new Insets(20));
        form.setVgap(10);
        form.setHgap(10);

        Label title = new Label("Employment Application Form");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        form.add(title, 0, 0, 2, 1);

        TextField firstName = new TextField();
        TextField lastName  = new TextField();
        TextField email     = new TextField();
        TextField position  = new TextField();

        form.add(new Label("First Name:"), 0, 1);
        form.add(firstName, 1, 1);
        form.add(new Label("Last Name:"), 0, 2);
        form.add(lastName, 1, 2);
        form.add(new Label("Email:"), 0, 3);
        form.add(email, 1, 3);
        form.add(new Label("Position Applied For:"), 0, 4);
        form.add(position, 1, 4);

        // Buttons
        HBox btnBox = new HBox(10);
        Button submitBtn = new Button("Submit");
        Button readBtn   = new Button("Read");
        btnBox.getChildren().addAll(submitBtn, readBtn);
        form.add(btnBox, 1, 5);

        root.setCenter(form);

        // === BUTTON ACTIONS ===

        // SUBMIT button → insert data
        submitBtn.setOnAction(e -> {
            String f  = firstName.getText().trim();
            String l  = lastName.getText().trim();
            String em = email.getText().trim();
            String p  = position.getText().trim();

            if (f.isEmpty() || l.isEmpty()) {
                showAlert("Validation", "First and last name are required!");
                return;
            }

            String sql = "INSERT INTO applicants (firstname, lastname, email, position) VALUES (?, ?, ?, ?)";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, f);
                ps.setString(2, l);
                ps.setString(3, em);
                ps.setString(4, p);

                ps.executeUpdate();
                showAlert("Success", "Application saved successfully!");

                // clear form
                firstName.clear();
                lastName.clear();
                email.clear();
                position.clear();

            } catch (SQLException ex) {
                ex.printStackTrace();
                showAlert("Database Error", ex.getMessage());
            }
        });

        // READ button → show all records in the right TextArea
        readBtn.setOnAction(e -> {
            outputArea.clear();
            String sql = "SELECT id, firstname, lastname, email, position FROM applicants";

            try (Connection conn = DBConnection.getConnection();
                 Statement st = conn.createStatement();
                 ResultSet rs = st.executeQuery(sql)) {

                boolean hasData = false;
                while (rs.next()) {
                    hasData = true;
                    outputArea.appendText(
                            rs.getInt("id") + " | " +
                            rs.getString("firstname") + " " +
                            rs.getString("lastname") + " | " +
                            rs.getString("email") + " | " +
                            rs.getString("position") + "\n"
                    );
                }

                if (!hasData) {
                    outputArea.setText("No records found.");
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
                showAlert("Database Error", ex.getMessage());
            }
        });

        // Scene setup
        Scene scene = new Scene(root, 850, 500);
        primaryStage.setTitle("Employment Application");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
