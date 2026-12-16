package lk.ijse.first_sem_final_project.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.util.List;

/**
 * Rebuilds the report table from scratch so that
 *  - every column of the report is shown,
 *  - all columns have the same width,
 *  - nothing is cut ("A...", "16 De...") because each column has a safe minimum width.
 *
 * Each row is a String[] with one value per header.
 */
public final class ReportTableHelper {

    private ReportTableHelper() {}

    public static void fill(TableView<String[]> table, String[] headers, List<String[]> rows) {
        table.getColumns().clear();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setFixedCellSize(44);
        table.setPlaceholder(new Label("No records found for this period"));

        for (int i = 0; i < headers.length; i++) {
            final int idx = i;
            TableColumn<String[], String> col = new TableColumn<>(headers[i]);

            // same preferred width on every column + constrained policy = equal columns
            col.setPrefWidth(100);
            col.setMinWidth(110);
            col.setSortable(false);
            col.setReorderable(false);
            col.setStyle("-fx-alignment: CENTER;");

            col.setCellValueFactory(cd -> new SimpleStringProperty(
                    idx < cd.getValue().length && cd.getValue()[idx] != null ? cd.getValue()[idx] : ""));

            table.getColumns().add(col);
        }

        table.getItems().setAll(rows);
    }
}