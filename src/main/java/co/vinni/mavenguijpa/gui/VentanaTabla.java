package co.vinni.mavenguijpa.gui;

import co.vinni.mavenguijpa.entidades.Animal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
/**
 * @Author Vinni - 2026
 */

public class VentanaTabla extends JDialog {

    public VentanaTabla(JFrame parent, List<Animal> animales) {
        super(parent, "Listado de Mascotas", true); // true para que sea modal
        setSize(600, 400);
        setLocationRelativeTo(parent);
        setLayout(null);

        // Definir columnas
        String[] columnas = {"Mascota", "Tipo", "Edad", "Dueño", "Cédula"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        // Llenar el modelo con la lista de animales y su relación con dueño
        for (Animal a : animales) {
            Object[] fila = {
                    a.getNombre(),
                    a.getTipo(),
                    a.getEdad(),
                    a.getDueno() != null ? a.getDueno().getNombreCompleto() : "Sin dueño",
                    a.getDueno() != null ? a.getDueno().getIdentificacion() : "N/A"
            };
            modelo.addRow(fila);
        }

        // Crear tabla y scroll
        JTable tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(20, 20, 540, 300);
        add(scroll);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(240, 330, 100, 30);
        btnCerrar.addActionListener(e -> dispose());
        add(btnCerrar);
    }
}
