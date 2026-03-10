package co.vinni.mavenguijpa.gui;

import co.vinni.mavenguijpa.entidades.Animal;
import co.vinni.mavenguijpa.entidades.Dueno;
import co.vinni.mavenguijpa.entidades.TipoAnimal;
import co.vinni.mavenguijpa.servicios.AnimalServicio;
import co.vinni.mavenguijpa.servicios.DuenoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.util.List;

/**
 * @Author Vinni - 2026
 */
@Component
public class Ventana extends javax.swing.JFrame {

    //@Autowired
    private final AnimalServicio animalServicio;
    private final DuenoServicio duenoServicio;

    private Dueno duenoExistente;

    private JTextField txtNombreMascota, txtEdad, txtNombreDueno, txtCedula;
    private JComboBox<String> comboTipo;
    private JButton btnGuardar;

    public Ventana(AnimalServicio animalServicio, DuenoServicio duenoServicio) {
        this.animalServicio = animalServicio;

        initComponents();
        this.duenoServicio = duenoServicio;
    }
    @SuppressWarnings("unchecked")
    private void initComponents() {
        this.setTitle("Gestion Animal");
        setTitle("Registro de Mascota");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        // Inicialización y posicionamiento
        txtNombreMascota = new JTextField();
        txtNombreMascota.setBounds(160, 30, 180, 25);
        add(txtNombreMascota);

        comboTipo = new JComboBox<>(new String[]{"Perro", "Gato", "Otro"});
        comboTipo.setBounds(160, 70, 180, 25);
        add(comboTipo);

        txtEdad = new JTextField();
        txtEdad.setBounds(160, 110, 180, 25);
        add(txtEdad);

        txtCedula = new JTextField();
        txtCedula.setBounds(160, 170, 180, 25);
        add(txtCedula);

        txtNombreDueno = new JTextField();
        txtNombreDueno.setBounds(160, 210, 180, 25);
        txtNombreDueno.setEditable(false);
        add(txtNombreDueno);
        // Etiquetas (se mantienen locales porque no se procesan)
        JLabel lblM = new JLabel("Mascota:"); lblM.setBounds(30, 30, 120, 25); add(lblM);
        JLabel lblT = new JLabel("Tipo:"); lblT.setBounds(30, 70, 120, 25); add(lblT);
        JLabel lblE = new JLabel("Edad:"); lblE.setBounds(30, 110, 120, 25); add(lblE);
        JLabel lblC = new JLabel("Cédula:"); lblC.setBounds(30, 170, 120, 25); add(lblC);
        JLabel lblD = new JLabel("Dueño nombre:"); lblD.setBounds(30, 210, 140, 25); add(lblD);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(90, 280, 120, 30);
        btnGuardar.setEnabled(false);
        add(btnGuardar);

        // Invocación del método almacenar mediante el evento clic
        btnGuardar.addActionListener(e -> almacenar());

        JButton btnVer = new JButton("Ver Datos");
        btnVer.setBounds(230, 280, 120, 30); // Debajo del botón guardar
        add(btnVer);

        btnVer.addActionListener(e -> {
            // Obtenemos la lista del servicio y abrimos el diálogo
            List<Animal> lista = animalServicio.consultarTodos();
            VentanaTabla dialog = new VentanaTabla(this, lista);
            dialog.setVisible(true);
        });

        txtCedula.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusLost(java.awt.event.FocusEvent evt) {
                buscarDueno();
            }
        });
        // coloca accion a cada campo para validar que no esten vacios.
        txtNombreMascota.getDocument().addDocumentListener(vListener);
        txtEdad.getDocument().addDocumentListener(vListener);
        txtNombreDueno.getDocument().addDocumentListener(vListener);
        txtCedula.getDocument().addDocumentListener(vListener);

    }
    private void almacenar() {
        String nombreM = txtNombreMascota.getText();
        String tipoM = (String) comboTipo.getSelectedItem();
        String edadM = txtEdad.getText();
        String nombreD = txtNombreDueno.getText();
        String cedulaD = txtCedula.getText();

        if (nombreM.isEmpty() || nombreD.isEmpty() || nombreD.isEmpty() || cedulaD.isEmpty() ) {
            JOptionPane.showMessageDialog(this, "Por favor completa los nombres.");
            return;
        }
        Animal animal = Animal
                .builder()
                .nombre(nombreM)
                .tipo(TipoAnimal.valueOf(tipoM.toUpperCase()))
                .edad(Integer.parseInt(edadM))
                .build();
        Dueno dueno = Dueno
                .builder()
                .nombreCompleto(nombreD)
                .identificacion(Long.parseLong(cedulaD))
                .build();

        if(animalServicio.registrarAnimalConDueno(animal, dueno).getId() >0 ) {
            JOptionPane.showMessageDialog(this, "Almacenado ");
            this.limpiar();
        }else {
            JOptionPane.showMessageDialog(this, "No se almacenó.");
        }


    }

    private void limpiar() {
        this.txtNombreMascota.setText("");
        this.txtEdad.setText("");
        this.txtNombreDueno.setText("");
        this.txtCedula.setText("");
        txtNombreDueno.setEditable(false);
    }

    private void buscarDueno() {
        String identificacion = txtCedula.getText().trim();

        if (!identificacion.isEmpty()) {
            duenoExistente = duenoServicio.consultarPorIdentificacion(Long.parseLong(identificacion));

            if (duenoExistente != null) {
                txtNombreDueno.setText(duenoExistente.getNombreCompleto());
                txtNombreDueno.setEditable(false);
                JOptionPane.showMessageDialog(this, "Dueño encontrado.");
            } else {
                txtNombreDueno.setEditable(true);
                txtNombreDueno.setText("");
                txtNombreDueno.requestFocus();
            }
        }
    }
    private void validarCampos() {
        boolean mascotaOk = !txtNombreMascota.getText().trim().isEmpty();
        boolean edadOk = !txtEdad.getText().trim().isEmpty();
        boolean duenoOk = !txtNombreDueno.getText().trim().isEmpty();
        boolean cedulaOk = !txtCedula.getText().trim().isEmpty();

        // El botón solo se activa si todos los campos tienen texto
        btnGuardar.setEnabled(mascotaOk && edadOk && duenoOk && cedulaOk);
    }
    DocumentListener vListener = new DocumentListener() {
        @Override public void insertUpdate(DocumentEvent e) { validarCampos(); }
        @Override public void removeUpdate(DocumentEvent e) { validarCampos(); }
        @Override public void changedUpdate(DocumentEvent e) { validarCampos(); }
    };
}
