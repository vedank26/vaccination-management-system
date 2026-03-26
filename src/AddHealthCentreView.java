

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddHealthCentreView {

    public interface OnSaved { void afterSave(); }

    public static Node createView(OnSaved callback) {
        VBox root = new VBox(8);
        root.setPadding(new Insets(12));
        Label title = new Label("Add Health Centre");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField id = new TextField(); id.setPromptText("Centre ID (int)");
        TextField name = new TextField(); name.setPromptText("Centre Name");
        TextField address = new TextField(); address.setPromptText("Address");
        TextField contact = new TextField(); contact.setPromptText("Contact Number");
        Button save = new Button("Save");
        Label status = new Label();

        save.setOnAction(e -> {
            try (Connection c = DBConnection.getConnection();
                 PreparedStatement ps = c.prepareStatement("INSERT INTO HealthCentre (centre_id, centre_name, centre_address, contact_number) VALUES (?, ?, ?, ?)")) {
                ps.setInt(1, Integer.parseInt(id.getText().trim()));
                ps.setString(2, name.getText().trim());
                ps.setString(3, address.getText().trim());
                ps.setString(4, contact.getText().trim());
                ps.executeUpdate();
                status.setText("Saved successfully.");
                if (callback != null) callback.afterSave();
            } catch (Exception ex) {
                ex.printStackTrace();
                status.setText("Error: " + ex.getMessage());
            }
        });

        root.getChildren().addAll(title, id, name, address, contact, save, status);
        return root;
    }
}
