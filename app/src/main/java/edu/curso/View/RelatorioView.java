package edu.curso.View;

import java.time.format.DateTimeFormatter;
import java.util.List;

import edu.curso.Controller.RelatorioController;
import edu.curso.Entity.Relatorio;
import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;

public class RelatorioView {

    RelatorioController controller = new RelatorioController();

    public BorderPane centralPane(){

        BorderPane pai = new BorderPane();

        VBox vbox = new VBox(20);
        HBox filtros = new HBox(15);

        Label titulo = new Label("Relatorios");
        Label subtitulo = new Label("Relatorio de atendimentos por periodo");

        Label txtInicio = new Label("Data inicial");
        Label txtFim = new Label("Data final");
        Label total = new Label("Total de atendimentos: 0");

        DatePicker inicio = new DatePicker();
        DatePicker fim = new DatePicker();

        Button gerar = new Button("Gerar relatorio");

        TableView<Relatorio> tabela = new TableView<>();

        TableColumn<Relatorio, String> medico = new TableColumn<>("Medico");
        TableColumn<Relatorio, String> paciente = new TableColumn<>("Paciente");
        TableColumn<Relatorio, String> problema = new TableColumn<>("Problema");
        TableColumn<Relatorio, String> data = new TableColumn<>("Data");

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        medico.setCellValueFactory(c ->
            new SimpleStringProperty(c.getValue().getMedico())
        );

        paciente.setCellValueFactory(c ->
            new SimpleStringProperty(c.getValue().getPaciente())
        );

        problema.setCellValueFactory(c ->
            new SimpleStringProperty(c.getValue().getProblema())
        );

        data.setCellValueFactory(c ->
            new SimpleStringProperty(c.getValue().getData().format(formato))
        );

        tabela.getColumns().add(medico);
        tabela.getColumns().add(paciente);
        tabela.getColumns().add(problema);
        tabela.getColumns().add(data);

        tabela.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tabela.setPlaceholder(new Label("Nenhum atendimento encontrado"));

        gerar.setOnAction(event -> {
            try {
                List<Relatorio> lista = controller.gerarRelatorio(
                    inicio.getValue(),
                    fim.getValue()
                );

                tabela.getItems().setAll(lista);

                total.setText("Total de atendimentos: " + lista.size());

            } catch (Exception e) {
                tabela.getItems().clear();
                total.setText("Total de atendimentos: 0");

                Alert alerta = new Alert(Alert.AlertType.ERROR);
                alerta.setHeaderText(null);
                alerta.setContentText(e.getMessage());
                alerta.showAndWait();
            }
        });

        titulo.setStyle(
            "-fx-font-family: Segoe UI;" +
            "-fx-font-size: 60px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #ffffff;"
        );

        subtitulo.setStyle(
            "-fx-font-size: 18px;" +
            "-fx-text-fill: #b3b3b3;"
        );

        txtInicio.setStyle("-fx-text-fill: #ffffff;");
        txtFim.setStyle("-fx-text-fill: #ffffff;");

        total.setStyle(
            "-fx-font-size: 18px;" +
            "-fx-text-fill: #ffffff;"
        );

        gerar.setStyle(
            "-fx-background-color: #07539f;" +
            "-fx-text-fill: #ffffff;" +
            "-fx-font-size: 14px;" +
            "-fx-padding: 8px 20px;" +
            "-fx-cursor: hand;"
        );

        filtros.setAlignment(Pos.CENTER_LEFT);

        filtros.getChildren().addAll(
            txtInicio, inicio, txtFim, fim, gerar
        );

        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: #141414;");

        VBox.setVgrow(tabela, Priority.ALWAYS);

        vbox.getChildren().addAll(
            titulo, subtitulo, filtros, total, tabela
        );

        pai.setCenter(vbox);

        return pai;
    }
}