package com.example.wikigrindpane;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {

        /* Elementos usados:
        GridPane -> Creamos una tabla
        setGridLinesVisible -> Esto es para ver las lineas de la tabla
        setAlignment -> La alineacion interna de los elementos de la tabla
        setHgap -> Espacio entre Columnas
        setVgap -> Espacio entre Filas
        setPadding -> Padding (Margen interno) para los elementos de la tabla en general
        setMaxSize -> Asignarle un tamaño predeterminado automáticamente
        add -> Añadir un elemento a la tabla

        GridPane.setMargin(titulo, new Insets(2,2,2,2)); -> Margen para un elemento específico de la tabla
        GridPane.setColumnSpan(titulo, 4); -> Poner un elemento que ocupe x columnas
        GridPane.setRowSpan(titulo, 4); -> Poner un elemento que ocupe x filas
         */

        GridPane grid = new GridPane();
        grid.setGridLinesVisible(true);
        Scene scene = new Scene(grid,600,300); //Crear una escena organizada por celdas
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(5);
        grid.setVgap(2);
        grid.setPadding(new Insets(25,25,25,25));
        grid.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        // Para que las columnas se expandan
        for (int i = 0; i < 4; i++) {
            ColumnConstraints cc = new ColumnConstraints(); //Crear columnas con comportamientos
            cc.setHgrow(Priority.ALWAYS); //La columna debe de ocupar todo el espacio posible
            cc.setPercentWidth(100.0 / 5); //El porcentaje que debe ocupar la comulma (20%)
            grid.getColumnConstraints().add(cc); //Añades la columna con su configuración
        }

        // Para que las filas se expandan
        for (int i = 0; i < 7; i++) {
            RowConstraints rc = new RowConstraints(); //Crear filas con comportamientos
            rc.setVgrow(Priority.ALWAYS); //La fila debe de ocupar todo el espacio posible
            rc.setPercentHeight(100.0 / 7); //El porcentaje que debe ocupar la comulma (~15%)
            grid.getRowConstraints().add(rc); //Añades la fila con su configuración
        }

        Label titulo = new Label("GrindPane");
        titulo.setFont(new Font(30));
        Label L1 = new Label("Primero (0,1)");
        Label L2 = new Label("Segundo (1,2)");
        Label L3 = new Label("Tercero (2,3)");
        Label L4 = new Label("Cuarto (0,1)");
        Label L5 = new Label("E\nj\ne\nm\np\nl\no\ns ");
        L5.setFont(Font.font("Verdana", FontWeight.BOLD,12));
        Label Interactivo = new Label("\nInteractivo\n ");
        Interactivo.setStyle("-fx-font-size: 20; -fx-background-color: lightgray; -fx-alignment: center;");
        Interactivo.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

        grid.add(titulo, 0,0);
        GridPane.setColumnSpan(titulo, 3);
        grid.add(L1,0,1);
        grid.add(L2,1,2);
        grid.add(L3,2,3);
        grid.add(L4,3,4);
        grid.add(L5,4,0);
        GridPane.setRowSpan(L5, 5);
        grid.add(Interactivo,0,5,5,2 ); //Donde quiero que empieze, cuantas columnas y cuantas filas ocupa

        //Un interruptor para alternar el color de esa parte de la celda
        final boolean [] interruptor= {false};
        grid.setOnMouseClicked(e -> {
            if (interruptor[0]) {
                Interactivo.setStyle("-fx-font-size: 20; -fx-background-color: lightgray; -fx-alignment: center;");
            } else {
                Interactivo.setStyle("-fx-font-size: 20; -fx-background-color: red; -fx-alignment: center;");
            }
            interruptor[0] = !interruptor[0];
        });

        stage.setScene(scene);
        stage.setTitle("WikiGrindPane");
        stage.setScene(scene);
        stage.show();
    }

}
