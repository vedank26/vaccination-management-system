

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;

public class AddVaccineView {

    public interface OnSaved { void afterSave(); }

    public static Node createView(OnSaved callback) {
        VBox root = new VBox(8);
        root.setPadding(new Insets(12));
        Label title = new Label("Add Vaccine");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField id = new TextField(); id.setPromptText("Vaccine ID (int)");
        TextField name = new TextField(); name.setPromptText("Vaccine Name");
        TextField dose = new TextField(); dose.setPromptText("Dose Number (int)");
        TextField cost = new TextField(); cost.setPromptText("Cost (decimal)");
        TextField expiry = new TextField(); expiry.setPromptText("Expiry Date (YYYY-MM-DD)");

        Button save = new Button("Save");
        Label status = new Label();

        save.setOnAction(e -> {
            try (Connection c = DBConnection.getConnection();
                 PreparedStatement ps = c.prepareStatement(
                         "INSERT INTO Vaccine (vaccine_id, vaccine_name, dose_number, cost, vaccine_expiry_date) VALUES (?, ?, ?, ?, ?)")) {

                ps.setInt(1, Integer.parseInt(id.getText().trim()));
                ps.setString(2, name.getText().trim());
                ps.setInt(3, Integer.parseInt(dose.getText().trim()));
                ps.setDouble(4, Double.parseDouble(cost.getText().trim()));
                ps.setDate(5, Date.valueOf(expiry.getText().trim()));
                ps.executeUpdate();
                status.setText("Saved successfully.");
                if (callback != null) callback.afterSave();
            } catch (Exception ex) {
                ex.printStackTrace();
                status.setText("Error: " + ex.getMessage());
            }
        });

        root.getChildren().addAll(title, id, name, dose, cost, expiry, save, status);
        return root;
    }
}
