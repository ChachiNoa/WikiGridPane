package com.example.wikigrindpane;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        /* Elementos usados:
        GridPane -> Creamos una tabla
        setGridLinesVisible -> Esto es para ver las lineas de la tabla
        setAlignment -> La alineacion interna de los elementos de la tabla
        setHgap -> Espacio entre Columnas
        setVgap -> Espacio entre Filas
        setPadding -> Padding (Margen interno) para los elementos de la tabla en general
        ** GridPane.setMargin(titulo, new Insets(2,2,2,2)); -> Margen para un elemento específico de la tabla
        **GridPane.setColumnSpan(titulo, 4); -> Poner un elemento que ocupe x columnas
        **GridPane.setRowSpan(titulo, 4); -> Poner un elemento que ocupe x filas
        add -> Añadir un elemento a la tabla
         */

        GridPane grid = new GridPane();
        grid.setGridLinesVisible(true);
        Scene scene = new Scene(grid,600,300); //Crear una escena organizada por celdas
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(5);
        grid.setVgap(2);
        grid.setPadding(new Insets(25,25,25,25));

        Label titulo = new Label("GrindPane");
        titulo.setFont(new Font(30));
        Label L1 = new Label("Primero ");
        Label L2 = new Label("Segundo ");
        Label L3 = new Label("Tercero ");
        Label L4 = new Label("Cuarto ");

        grid.add(titulo, 0,0,3,1); //Donde quiero que empieze, cuantas columnas y cuantas filas ocupa
        grid.add(L1,0,1);
        grid.add(L2,1,2);
        grid.add(L3,2,3);
        grid.add(L4,3,4);

        stage.setScene(scene);
        stage.setTitle("WikiGrindPane");
        stage.setScene(scene);
        stage.show();
    }

}
