

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DashboardView {

    public static Node createView() {
        VBox root = new VBox(12);
        root.setPadding(new Insets(16));

        Label title = new Label("Dashboard");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        HBox stats = new HBox(20);
        stats.setPadding(new Insets(8));
        Label totalPatients = new Label("Total Patients: Loading...");
        Label totalVaccinations = new Label("Vaccinations: Loading...");
        Label vaccineTypes = new Label("Vaccine Types: Loading...");
        stats.getChildren().addAll(totalPatients, totalVaccinations, vaccineTypes);

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement()) {

            ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM Patient");
            if (rs.next()) totalPatients.setText("Total Patients: " + rs.getInt(1));

            rs = st.executeQuery("SELECT COUNT(*) FROM Takes");
            if (rs.next()) totalVaccinations.setText("Vaccinations: " + rs.getInt(1));

            rs = st.executeQuery("SELECT COUNT(*) FROM Vaccine");
            if (rs.next()) vaccineTypes.setText("Vaccine Types: " + rs.getInt(1));

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        root.getChildren().addAll(title, stats, new Label("Use the sidebar to add or view records."));
        return root;
    }
}
