

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddPatientView {

    public interface OnSaved { void afterSave(); }

    public static Node createView(OnSaved callback) {
        VBox root = new VBox(8);
        root.setPadding(new Insets(12));
        Label title = new Label("Add Patient");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField id = new TextField(); id.setPromptText("Patient ID (int)");
        TextField name = new TextField(); name.setPromptText("Full Name");
        TextField age = new TextField(); age.setPromptText("Age");
        TextField gender = new TextField(); gender.setPromptText("Gender");
        TextField contact = new TextField(); contact.setPromptText("Contact Number");
        TextField guardian = new TextField(); guardian.setPromptText("Guardian Name");
        TextField address = new TextField(); address.setPromptText("Address");

        Button save = new Button("Save");
        Label status = new Label();

        save.setOnAction(e -> {
            try (Connection c = DBConnection.getConnection();
                 PreparedStatement ps = c.prepareStatement(
                         "INSERT INTO Patient(patient_id, patient_name, age, gender, contact_number, guardian_name, address) VALUES (?, ?, ?, ?, ?, ?, ?)")) {

                ps.setInt(1, Integer.parseInt(id.getText().trim()));
                ps.setString(2, name.getText().trim());
                ps.setInt(3, Integer.parseInt(age.getText().trim()));
                ps.setString(4, gender.getText().trim());
                ps.setString(5, contact.getText().trim());
                ps.setString(6, guardian.getText().trim());
                ps.setString(7, address.getText().trim());
                ps.executeUpdate();
                status.setText("Saved successfully.");
                if (callback != null) callback.afterSave();
            } catch (Exception ex) {
                ex.printStackTrace();
                status.setText("Error: " + ex.getMessage());
            }
        });

        root.getChildren().addAll(title, id, name, age, gender, contact, guardian, address, save, status);
        return root;
    }
}
