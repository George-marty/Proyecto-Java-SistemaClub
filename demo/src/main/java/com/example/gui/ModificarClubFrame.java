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
import com.example.DAO.ClubDAO;
import com.example.modelo.Club;
import com.example.servicio.impl.ClubServicioImpl;

import java.awt.BorderLayout;

import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class ModificarClubFrame extends JFrame {
    private JComboBox<Club> cmbIdClub;
    private JTextField txtNombre;
    private JTextField txtSocios;
    private JComboBox<String> cmbActivo;
    private JTextField txtFechaFundacion;
    private JButton btnActualizar;
    private JButton btnVolver;

    public ModificarClubFrame() {
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Modificar Club");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void inicializarComponentes() {
        formularioClubModificar();
    }

    private void formularioClubModificar() {
        JPanel panelFormulario = new JPanel(new GridLayout(7, 2, 10, 10));
        panelFormulario.add(new JLabel("ID del Club:"));

        cmbIdClub = new JComboBox<>();
        cargarIdsClubes();
        panelFormulario.add(cmbIdClub);

        panelFormulario.add(new JLabel("Nuevo nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Socios:"));
        txtSocios = new JTextField();
        panelFormulario.add(txtSocios);

        panelFormulario.add(new JLabel("Activo:"));
        cmbActivo = new JComboBox<>(new String[] { "Activo", "No Activo" });
        panelFormulario.add(cmbActivo);

        panelFormulario.add(new JLabel("Fecha (dd/MM/yyyy):"));
        txtFechaFundacion = new JTextField();
        panelFormulario.add(txtFechaFundacion);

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

        cmbIdClub.addActionListener(e -> {rellenarModificado();});
        btnActualizar.addActionListener(e -> actualizarClub());
        btnVolver.addActionListener(e -> volver());
    }

    private void actualizarClub() {
        // 1. Validación unificada de campos vacíos o nulos al inicio (incluyendo el combo de selección)
        if (txtNombre.getText().trim().isEmpty() || 
            txtSocios.getText().trim().isEmpty() || 
            txtFechaFundacion.getText().trim().isEmpty() || 
            cmbIdClub.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos y seleccione un club válido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // 2. Extracción de datos de la interfaz
            Club clubSeleccionado = (Club) cmbIdClub.getSelectedItem();
            int idClub = clubSeleccionado.getIdClub();

            String nombre = txtNombre.getText().trim();
            String sociosTexto = txtSocios.getText().trim();
            String fechaFundacion = txtFechaFundacion.getText().trim();
            String seleccionActivo = (String) cmbActivo.getSelectedItem();

            // 3. Validación de negocio usando el servicio (mismo patrón que en guardarClub)
            ClubServicioImpl servicios = new ClubServicioImpl();
            servicios.validarClub(nombre, sociosTexto);

            // 4. Conversiones de tipos una vez superadas las validaciones
            int socios = Integer.parseInt(sociosTexto);
            boolean activo = seleccionActivo.equals("Activo");
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fechaFun = LocalDate.parse(fechaFundacion, formatter);

            // 5. Creación del objeto actualizado
            Club club = new Club(idClub, nombre, socios, activo, fechaFun);

            // 6. Ejecución en la BD a través del DAO
            ClubDAO clubDAO = new ClubDAO();
            boolean modificado = clubDAO.modificarClub(club);

            if (modificado) {
                JOptionPane.showMessageDialog(this, "Club modificado correctamente.");
                // limpiarFormulario(); // Opcional si deseas limpiar los campos tras actualizar
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo modificar. Verifique el ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (IllegalArgumentException e) {
            // Captura los errores de negocio personalizados del servicio (ej. cantidad de socios negativa, nombre vacío, etc.)
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } catch (DateTimeParseException e) {
            // Manejo específico para errores en el formato de la fecha
            JOptionPane.showMessageDialog(this, "La fecha ingresada no es válida (Formato requerido: dd/MM/yyyy)", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        } catch (Exception e) {
            // Manejo de errores imprevistos (base de datos, conexiones, etc.)
            JOptionPane.showMessageDialog(this, "Ocurrió un error al intentar modificar el club", "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void cargarIdsClubes() {
        cmbIdClub.removeAllItems();
        for (Club club : Main.listaClub) {
            cmbIdClub.addItem(club);
        }

    }

    private void rellenarModificado() {
        Club clubSeleccionado = (Club) cmbIdClub.getSelectedItem();
        if (clubSeleccionado == null) {
            return;
        }

        txtNombre.setText(clubSeleccionado.getNombre());
        txtSocios.setText(String.valueOf(clubSeleccionado.getSocios())); // Si socios es int

        if (clubSeleccionado.isActivo()) {
            cmbActivo.setSelectedItem("Activo");
        } else {
            cmbActivo.setSelectedItem("No Activo");
        }

        if (clubSeleccionado.getFechaFundacion() != null) {
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
            txtFechaFundacion.setText(clubSeleccionado.getFechaFundacion().format(formatter));
        }
    }

    private void volver() {
        this.dispose();
        AdministradorClubFrame admin = new AdministradorClubFrame();
        admin.setVisible(true);
    }
}