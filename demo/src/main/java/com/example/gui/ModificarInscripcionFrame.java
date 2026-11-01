package com.example.gui;
//Cruz Martin Jorge
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import com.example.Main;
import com.example.DAO.InscripcionDAO;
import com.example.modelo.Actividad;
import com.example.modelo.Club;
import com.example.modelo.Inscripcion;
import com.example.servicio.impl.InscripcionServicioImpl;

import java.awt.BorderLayout;
import java.awt.GridLayout;

public class ModificarInscripcionFrame extends JFrame {
    private JComboBox<Inscripcion> cmbIdInscripcion;
    private JComboBox<Club> cmbClub;
    private JComboBox<Actividad> cmbActividad;
    private JTextField txtPrecio;
    private JButton btnActualizar;
    private JButton btnVolver;

    public ModificarInscripcionFrame() {
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Modificar Inscripción");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        formularioInscripcionModificacion();
        cargarInscripciones();
        cargarClubes();
        cargarActividades();
    }

    private void formularioInscripcionModificacion() {
        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 10, 10));

        panelFormulario.add(new JLabel("Seleccionar Inscripción:"));
        cmbIdInscripcion = new JComboBox<>();

        panelFormulario.add(cmbIdInscripcion);

        panelFormulario.add(new JLabel("Nuevo Club:"));
        cmbClub = new JComboBox<>();

        panelFormulario.add(cmbClub);

        panelFormulario.add(new JLabel("Nueva Actividad:"));
        cmbActividad = new JComboBox<>();

        panelFormulario.add(cmbActividad);

        panelFormulario.add(new JLabel("Nuevo Precio:"));
        txtPrecio = new JTextField();
        panelFormulario.add(txtPrecio);

        btnActualizar = new JButton("Actualizar");
        btnVolver = new JButton("Volver");

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnActualizar);
        panelBotones.add(btnVolver);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        add(panelPrincipal);
        JLabel lblFirma = new JLabel("Cruz Martin Jorge", SwingConstants.CENTER);
        add(lblFirma, BorderLayout.SOUTH);
        cmbIdInscripcion.addActionListener(e -> autocompletarDatos());

        btnActualizar.addActionListener(e -> actualizarInscripcion());
        btnVolver.addActionListener(e -> volver());
    }

    private void cargarInscripciones() {
        cmbIdInscripcion.removeAllItems();
        for (Inscripcion inscripcion : Main.listaInscripcion) {
            cmbIdInscripcion.addItem(inscripcion);
        }
    }

    private void cargarClubes() {
        cmbClub.removeAllItems();
        for (Club club : Main.listaClub) {
            cmbClub.addItem(club);
        }
    }

    private void cargarActividades() {
        cmbActividad.removeAllItems();
        for (Actividad actividad : Main.listaActividad) {
            cmbActividad.addItem(actividad);
        }
    }

    private void autocompletarDatos() {
        Inscripcion seleccionada = (Inscripcion) cmbIdInscripcion.getSelectedItem();
        if (seleccionada != null) {

            txtPrecio.setText(String.valueOf(seleccionada.getPrecios()));

        }
    }

    private void actualizarInscripcion() {
        // 1. Validación unificada de campos vacíos o nulos al inicio
        if (txtPrecio.getText().trim().isEmpty() || cmbIdInscripcion.getSelectedItem() == null || cmbClub.getSelectedItem() == null || cmbActividad.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos y seleccione las opciones válidas", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            String precioTexto = txtPrecio.getText().trim();

            // 2. Extracción de los elementos seleccionados
            Inscripcion inscripcionSel = (Inscripcion) cmbIdInscripcion.getSelectedItem();
            int idInscripcion = inscripcionSel.getIdInscripcion();

            Club clubSeleccionado = (Club) cmbClub.getSelectedItem();
            Actividad actividadSeleccionada = (Actividad) cmbActividad.getSelectedItem();

            // 3. Validación de negocio usando el servicio (mismo patrón que en guardar)
            InscripcionServicioImpl servicios = new InscripcionServicioImpl();
            servicios.validarInscripcion(precioTexto);

            int nuevoPrecio = Integer.parseInt(precioTexto);

            // 4. Creación del objeto actualizado
            Inscripcion inscripcionActualizada = new Inscripcion();
            inscripcionActualizada.setIdInscripcion(idInscripcion);
            inscripcionActualizada.setClub(clubSeleccionado);
            inscripcionActualizada.setActividad(actividadSeleccionada);
            inscripcionActualizada.setPrecios(nuevoPrecio);

            // 5. Ejecución en la BD a través del DAO
            InscripcionDAO inscripcionDAO = new InscripcionDAO();
            boolean modificado = inscripcionDAO.modificarInscripcion(inscripcionActualizada);

            if (modificado) {
                JOptionPane.showMessageDialog(this, "Inscripción modificada correctamente.");
                // limpiarFormulario(); // Opcional si deseas limpiar los campos tras modificar
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo modificar la inscripción. Verifique los datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (IllegalArgumentException e) {
            // Manejo de errores de validación del servicio
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } catch (Exception e) {
            // Manejo de errores imprevistos (conexión, parsing numérico, etc.)
            JOptionPane.showMessageDialog(this, "Ocurrió un error al intentar modificar la inscripción", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void volver() {
        this.dispose();
        AdministradorInscripcionFrame admin = new AdministradorInscripcionFrame();
        admin.setVisible(true);
    }
}