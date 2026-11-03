package com.example.gui;
//Cruz Martin Jorge
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import com.example.Main;
import com.example.DAO.ActividadDAO;
import com.example.modelo.Actividad;

import com.example.servicio.impl.ActividadServicioImpl;

import java.awt.BorderLayout;
import java.awt.GridLayout;

public class ModificarActividadFrame extends JFrame {
    private JComboBox<Actividad> cmbIdActividad;
    private JTextField txtNombre; 
    private JTextField txtCupos;
    private JComboBox<String> cmbDisponible;
    private JTextField txtFechaInicio;
    private JButton btnActualizar;
    private JButton btnVolver;

    public ModificarActividadFrame() {
        configurarVentana();
        inicializarComponentes();
        
    }

    private void configurarVentana() {
        setTitle("Modificar Actividad"); 
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        formularioActividadModificar();
        
    }
    private void formularioActividadModificar(){
        JPanel panelFormulario = new JPanel(new GridLayout(6, 2, 10, 10)); // Ajustado a 6 filas según los campos

        panelFormulario.add(new JLabel("ID de la Actividad:"));
        cmbIdActividad = new JComboBox<>();
        panelFormulario.add(cmbIdActividad);
        cargarIdActividad();
        panelFormulario.add(new JLabel("Nuevo nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Cupo:"));
        txtCupos = new JTextField();
        panelFormulario.add(txtCupos);

        panelFormulario.add(new JLabel("Disponible:"));
        cmbDisponible = new JComboBox<>(new String[] {"Disponible", "No Disponible"});
        panelFormulario.add(cmbDisponible);

        panelFormulario.add(new JLabel("Fecha (dd/MM/yyyy):"));
        txtFechaInicio = new JTextField();
        panelFormulario.add(txtFechaInicio);

        btnActualizar = new JButton("Actualizar");
        btnVolver = new JButton("Volver");
        JPanel panelBotones = new JPanel();
        panelBotones.add(btnActualizar);
        panelBotones.add(btnVolver);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.add(panelFormulario, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
        JLabel lblFirma = new JLabel("Cruz Martin Jorge", SwingConstants.CENTER);
        add(lblFirma, BorderLayout.SOUTH);
        add(panelPrincipal);
        
        cmbIdActividad.addActionListener(e -> {rellenarModificado();});
        btnActualizar.addActionListener(e -> actualizarActividad());
        btnVolver.addActionListener(e -> volver());
    }

    private void actualizarActividad() {
        // 1. Validación unificada de campos vacíos o nulos al inicio
        if (cmbIdActividad.getSelectedItem() == null || 
            txtNombre.getText().trim().isEmpty() || 
            txtCupos.getText().trim().isEmpty() || 
            txtFechaInicio.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos y seleccione un ID", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // 2. Extracción de datos de la interfaz
            Actividad actividadSeleccionada = (Actividad) cmbIdActividad.getSelectedItem();
            int idActividad = actividadSeleccionada.getIdActividad();
            
            String nombre = txtNombre.getText().trim();
            String cuposTexto = txtCupos.getText().trim();
            String fechaInicio = txtFechaInicio.getText().trim();
            String seleccion = (String) cmbDisponible.getSelectedItem();
            
            // 3. Validación de negocio usando el servicio (mismo patrón que en guardar)
            ActividadServicioImpl servicios = new ActividadServicioImpl();
            servicios.validarActividad(nombre, cuposTexto); // Valida texto antes de convertir
            
            // 4. Conversiones de tipos y parseos
            int cupos = Integer.parseInt(cuposTexto);
            boolean disponible = seleccion.equals("Disponible");
            
            final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaIni = LocalDate.parse(fechaInicio, FORMATTER);

            // 5. Creación del objeto actualizado
            Actividad actividadModificada = new Actividad(idActividad, nombre, cupos, disponible, fechaIni);

            // 6. Ejecución en la BD a través del DAO
            ActividadDAO actividadDAO = new ActividadDAO();
            boolean modificado = actividadDAO.modificarActividad(actividadModificada);

            if (modificado) {
                JOptionPane.showMessageDialog(this, "Actividad modificada correctamente.");
                limpiarFormulario();
                cargarIdActividad(); 
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo modificar. Verifique el ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (IllegalArgumentException e) {
            // Captura los errores personalizados de validación de negocio del servicio
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } catch (DateTimeParseException e) {
            // Manejo específico para errores en el formato de la fecha
            JOptionPane.showMessageDialog(this, "La fecha ingresada no es válida (Formato requerido: dd/MM/yyyy)", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } catch (Exception e) {
            // Manejo de errores imprevistos generales
            JOptionPane.showMessageDialog(this, "Ocurrió un error al intentar modificar la actividad", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void volver() {
        this.dispose();
        
        AdministradorActividadFrame administradorActividadFrame = new AdministradorActividadFrame();
        administradorActividadFrame.setVisible(true);
        
    }

    private void cargarIdActividad() {
        cmbIdActividad.removeAllItems();
        for (Actividad actividad : Main.listaActividad) {
            cmbIdActividad.addItem(actividad);
        }
    }

    private void rellenarModificado() {
        Actividad actividadSeleccionado = (Actividad) cmbIdActividad.getSelectedItem();
        if (actividadSeleccionado == null) {
            return;
        }

        txtNombre.setText(actividadSeleccionado.getNombre());
        txtCupos.setText(String.valueOf(actividadSeleccionado.getCupo())); // Si socios es int

        if (actividadSeleccionado.isDisponible()) {
            cmbDisponible.setSelectedItem("Disponible");
        } else {
            cmbDisponible.setSelectedItem("No Disponible");
        }

        if (actividadSeleccionado.getFechaInicio() != null) {
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
            txtFechaInicio.setText(actividadSeleccionado.getFechaInicio().format(formatter));
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtCupos.setText("");
        cmbDisponible.setSelectedIndex(0);
        txtFechaInicio.setText("");
    }
}