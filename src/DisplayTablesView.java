

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DisplayTablesView {

    public static Node createPatientsView() {
        VBox root = new VBox(8);
        root.setPadding(new Insets(12));
        Label heading = new Label("Patients");
        heading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TableView<ObservableList<String>> table = new TableView<>();
        table.setPrefHeight(600);

        String[] cols = {"patient_id","patient_name","age","gender","contact_number","guardian_name","address"};
        for (int i = 0; i < cols.length; i++) {
            final int idx = i;
            TableColumn<ObservableList<String>, String> col = new TableColumn<>(cols[i]);
            col.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().get(idx)));
            table.getColumns().add(col);
        }

        ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT patient_id, patient_name, age, gender, contact_number, guardian_name, address FROM Patient")) {

            while (rs.next()) {
                ObservableList<String> row = FXCollections.observableArrayList();
                row.add(String.valueOf(rs.getInt(1)));
                row.add(rs.getString(2));
                row.add(String.valueOf(rs.getInt(3)));
                row.add(rs.getString(4));
                row.add(rs.getString(5));
                row.add(rs.getString(6));
                row.add(rs.getString(7));
                data.add(row);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        table.setItems(data);
        root.getChildren().addAll(heading, table);
        return root;
    }

    public static Node createCentresView() {
        VBox root = new VBox(8);
        root.setPadding(new Insets(12));
        Label heading = new Label("Health Centres");
        heading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TableView<ObservableList<String>> table = new TableView<>();
        String[] cols = {"centre_id","centre_name","centre_address","contact_number"};
        for (int i = 0; i < cols.length; i++) {
            final int idx = i;
            TableColumn<ObservableList<String>, String> col = new TableColumn<>(cols[i]);
            col.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().get(idx)));
            table.getColumns().add(col);
        }

        ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT centre_id, centre_name, centre_address, contact_number FROM HealthCentre")) {
            while (rs.next()) {
                ObservableList<String> r = FXCollections.observableArrayList();
                r.add(String.valueOf(rs.getInt(1)));
                r.add(rs.getString(2));
                r.add(rs.getString(3));
                r.add(rs.getString(4));
                data.add(r);
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        root.getChildren().addAll(heading, table);
        return root;
    }

    public static Node createVaccinesView() {
        VBox root = new VBox(8);
        root.setPadding(new Insets(12));
        Label heading = new Label("Vaccine Inventory");
        heading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TableView<ObservableList<String>> table = new TableView<>();
        String[] cols = {"vaccine_id","vaccine_name","dose_number","cost","vaccine_expiry_date"};
        for (int i = 0; i < cols.length; i++) {
            final int idx = i;
            TableColumn<ObservableList<String>, String> col = new TableColumn<>(cols[i]);
            col.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().get(idx)));
            table.getColumns().add(col);
        }
        ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT vaccine_id, vaccine_name, dose_number, cost, vaccine_expiry_date FROM Vaccine")) {
            while (rs.next()) {
                ObservableList<String> r = FXCollections.observableArrayList();
                r.add(String.valueOf(rs.getInt(1)));
                r.add(rs.getString(2));
                r.add(String.valueOf(rs.getInt(3)));
                r.add(String.valueOf(rs.getBigDecimal(4)));
                r.add(rs.getDate(5) != null ? rs.getDate(5).toString() : "");
                data.add(r);
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        root.getChildren().addAll(heading, table);
        return root;
    }

    public static Node createVisitsView() {
        VBox root = new VBox(8);
        root.setPadding(new Insets(12));
        Label heading = new Label("Visits");
        heading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TableView<ObservableList<String>> table = new TableView<>();
        String[] cols = {"visit_id","patient_id","centre_id","date_of_visit"};
        for (int i = 0; i < cols.length; i++) {
            final int idx = i;
            TableColumn<ObservableList<String>, String> col = new TableColumn<>(cols[i]);
            col.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().get(idx)));
            table.getColumns().add(col);
        }

        ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT visit_id, patient_id, centre_id, date_of_visit FROM Visits")) {
            while (rs.next()) {
                ObservableList<String> r = FXCollections.observableArrayList();
                r.add(String.valueOf(rs.getInt(1)));
                r.add(String.valueOf(rs.getInt(2)));
                r.add(String.valueOf(rs.getInt(3)));
                r.add(rs.getDate(4) != null ? rs.getDate(4).toString() : "");
                data.add(r);
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        root.getChildren().addAll(heading, table);
        return root;
    }

    public static Node createTakesView() {
        VBox root = new VBox(8);
        root.setPadding(new Insets(12));
        Label heading = new Label("Vaccinations (Takes)");
        heading.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TableView<ObservableList<String>> table = new TableView<>();
        String[] cols = {"take_id","patient_id","vaccine_id","date_of_vaccination"};
        for (int i = 0; i < cols.length; i++) {
            final int idx = i;
            TableColumn<ObservableList<String>, String> col = new TableColumn<>(cols[i]);
            col.setCellValueFactory(param -> new javafx.beans.property.SimpleStringProperty(param.getValue().get(idx)));
            table.getColumns().add(col);
        }

        ObservableList<ObservableList<String>> data = FXCollections.observableArrayList();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT take_id, patient_id, vaccine_id, date_of_vaccination FROM Takes")) {
            while (rs.next()) {
                ObservableList<String> r = FXCollections.observableArrayList();
                r.add(String.valueOf(rs.getInt(1)));
                r.add(String.valueOf(rs.getInt(2)));
                r.add(String.valueOf(rs.getInt(3)));
                r.add(rs.getDate(4) != null ? rs.getDate(4).toString() : "");
                data.add(r);
            }
        } catch (Exception ex) { ex.printStackTrace(); }
        table.setItems(data);
        root.getChildren().addAll(heading, table);
        return root;
    }

    public static Node createAllTabs() {
        TabPane tp = new TabPane();
        Tab t1 = new Tab("Patients", createPatientsView()); t1.setClosable(false);
        Tab t2 = new Tab("Centres", createCentresView()); t2.setClosable(false);
        Tab t3 = new Tab("Vaccines", createVaccinesView()); t3.setClosable(false);
        Tab t4 = new Tab("Visits", createVisitsView()); t4.setClosable(false);
        Tab t5 = new Tab("Takes", createTakesView()); t5.setClosable(false);
        tp.getTabs().addAll(t1,t2,t3,t4,t5);
        return tp;
    }
}
