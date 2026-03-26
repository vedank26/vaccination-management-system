

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

public class AddTakesView {

    public interface OnSaved { void afterSave(); }

    public static Node createView(OnSaved callback) {
        VBox root = new VBox(8);
        root.setPadding(new Insets(12));
        Label title = new Label("Record Vaccination (Takes)");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField patientId = new TextField(); patientId.setPromptText("Patient ID (int)");
        TextField vaccineId = new TextField(); vaccineId.setPromptText("Vaccine ID (int)");
        TextField date = new TextField(); date.setPromptText("Vaccination Date (YYYY-MM-DD)");

        Button save = new Button("Save");
        Label status = new Label();

        save.setOnAction(e -> {
            try (Connection c = DBConnection.getConnection();
                 PreparedStatement ps = c.prepareStatement(
                         "INSERT INTO Takes (patient_id, vaccine_id, date_of_vaccination) VALUES (?, ?, ?)")) {

                ps.setInt(1, Integer.parseInt(patientId.getText().trim()));
                ps.setInt(2, Integer.parseInt(vaccineId.getText().trim()));
                ps.setDate(3, Date.valueOf(date.getText().trim()));
                ps.executeUpdate();
                status.setText("Saved successfully.");
                if (callback != null) callback.afterSave();
            } catch (Exception ex) {
                ex.printStackTrace();
                status.setText("Error: " + ex.getMessage());
            }
        });

        root.getChildren().addAll(title, patientId, vaccineId, date, save, status);
        return root;
    }
}
