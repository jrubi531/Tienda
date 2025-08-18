package views;

import javax.swing.*;
import paneles.pannelBuscador;
import paneles.pannelProductos;
import control.TiendaFecher;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainViews extends JFrame {

    private pannelBuscador panelBuscador;
    private pannelProductos panelProductos;

    public MainViews() {
        this.setTitle("Dashboard Tienda");
        this.setSize(800, 500);

        this.setLayout(new BorderLayout());

        panelBuscador = new pannelBuscador();
        panelProductos = new pannelProductos();

        // Panel buscador a la izquierda
        this.add(panelBuscador, BorderLayout.WEST);

        // Panel productos al centro (ocupando el resto del espacio)
        this.add(panelProductos, BorderLayout.CENTER);

        // Acción del botón buscar
        panelBuscador.setActionBuscar((ActionEvent e) -> {
            String url = "https://fakestoreapi.com/products"; // API Fake Store
            String resultados = TiendaFecher.obtenerProductos(url);
            System.out.println("Resultados API: \n" + resultados); // Consola
            panelProductos.mostrarProductos(resultados); // Mostrar en JTextArea
        });
    }
}
