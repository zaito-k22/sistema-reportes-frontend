package com.universidad.reportes_client.ui;

import com.universidad.reportes_client.dto.ReporteDto;
import com.universidad.reportes_client.dto.UsuarioDto;
import com.universidad.reportes_client.dto.CrearReporteRequest;
import com.universidad.reportes_client.feign.ReportesClient;
import com.universidad.reportes_client.feign.UsuariosClient;
import org.springframework.stereotype.Component;

import javax.swing.*;
import java.awt.*;
import java.util.List;

@Component
public class MainFrame extends JFrame {
    
    private final ReportesClient reportesClient;
    private final UsuariosClient usuariosClient;
    
    private JComboBox<String> cmbUsuarios;
    private JTextArea txtDescripcion;
    private JComboBox<String> cmbPrioridad;
    private JComboBox<String> cmbEstado;
    private JComboBox<String> cmbUbicacion;
    private JTextArea txtResultados;
    private JButton btnListarReportes;
    private JButton btnCrearReporte;
    
    private List<UsuarioDto> usuarios;
    
    public MainFrame(ReportesClient reportesClient, UsuariosClient usuariosClient) {
        this.reportesClient = reportesClient;
        this.usuariosClient = usuariosClient;
        
        initComponents();
        cargarDatos();
    }
    
    private void initComponents() {
        setTitle("Sistema de Reportes Universitario - Cliente");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        
        // Panel superior - Crear reporte
        JPanel panelCrear = new JPanel(new GridBagLayout());
        panelCrear.setBorder(BorderFactory.createTitledBorder("Crear Nuevo Reporte"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Usuario
        gbc.gridx = 0; gbc.gridy = 0;
        panelCrear.add(new JLabel("Usuario:"), gbc);
        gbc.gridx = 1;
        cmbUsuarios = new JComboBox<>();
        panelCrear.add(cmbUsuarios, gbc);
        
        // Descripción
        gbc.gridx = 0; gbc.gridy = 1;
        panelCrear.add(new JLabel("Descripción:"), gbc);
        gbc.gridx = 1;
        txtDescripcion = new JTextArea(3, 20);
        txtDescripcion.setLineWrap(true);
        panelCrear.add(new JScrollPane(txtDescripcion), gbc);
        
        // Prioridad
        gbc.gridx = 0; gbc.gridy = 2;
        panelCrear.add(new JLabel("Prioridad:"), gbc);
        gbc.gridx = 1;
        cmbPrioridad = new JComboBox<>(new String[]{"1 - Baja", "2 - Media", "3 - Alta"});
        panelCrear.add(cmbPrioridad, gbc);
        
        // Estado
        gbc.gridx = 0; gbc.gridy = 3;
        panelCrear.add(new JLabel("Estado:"), gbc);
        gbc.gridx = 1;
        cmbEstado = new JComboBox<>(new String[]{"1 - Abierto", "2 - En Proceso", "3 - Resuelto"});
        panelCrear.add(cmbEstado, gbc);
        
        // Ubicación
        gbc.gridx = 0; gbc.gridy = 4;
        panelCrear.add(new JLabel("Ubicación:"), gbc);
        gbc.gridx = 1;
        cmbUbicacion = new JComboBox<>(new String[]{"1 - Campus Central", "2 - Campus Norte"});
        panelCrear.add(cmbUbicacion, gbc);
        
        // Botón crear
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        btnCrearReporte = new JButton("Crear Reporte");
        btnCrearReporte.addActionListener(e -> crearReporte());
        panelCrear.add(btnCrearReporte, gbc);
        
        add(panelCrear, BorderLayout.NORTH);
        
        // Panel central - Lista de reportes
        JPanel panelCentral = new JPanel(new BorderLayout());
        panelCentral.setBorder(BorderFactory.createTitledBorder("Reportes"));
        
        txtResultados = new JTextArea();
        txtResultados.setEditable(false);
        txtResultados.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panelCentral.add(new JScrollPane(txtResultados), BorderLayout.CENTER);
        
        btnListarReportes = new JButton("Actualizar Lista");
        btnListarReportes.addActionListener(e -> listarReportes());
        panelCentral.add(btnListarReportes, BorderLayout.SOUTH);
        
        add(panelCentral, BorderLayout.CENTER);
    }
    
    private void cargarDatos() {
        try {
            // Cargar usuarios
            usuarios = usuariosClient.listarUsuarios();
            cmbUsuarios.removeAllItems();
            for (UsuarioDto usuario : usuarios) {
                cmbUsuarios.addItem(usuario.getId() + " - " + usuario.getNombre());
            }
            
            // Cargar reportes iniciales
            listarReportes();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al cargar datos: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void listarReportes() {
        try {
            List<ReporteDto> reportes = reportesClient.listarReportes();
            
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("%-5s %-20s %-30s %-15s %-15s%n", 
                "ID", "Usuario", "Descripción", "Estado", "Prioridad"));
            sb.append("-".repeat(90)).append("\n");
            
            for (ReporteDto reporte : reportes) {
                String desc = reporte.getDescripcion();
                if (desc != null && desc.length() > 30) {
                    desc = desc.substring(0, 27) + "...";
                }
                
                sb.append(String.format("%-5d %-20s %-30s %-15s %-15s%n",
                    reporte.getId(),
                    reporte.getUsuarioNombre() != null ? reporte.getUsuarioNombre() : "Anónimo",
                    desc,
                    reporte.getEstadoNombre(),
                    reporte.getPrioridadNombre()));
            }
            
            txtResultados.setText(sb.toString());
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al listar reportes: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void crearReporte() {
        try {
            // Validar campos
            if (txtDescripcion.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "La descripción es obligatoria", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Obtener usuario seleccionado
            int usuarioIndex = cmbUsuarios.getSelectedIndex();
            if (usuarioIndex < 0) {
                JOptionPane.showMessageDialog(this, "Selecciona un usuario", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            UsuarioDto usuario = usuarios.get(usuarioIndex);
            
            // Crear request
            CrearReporteRequest request = new CrearReporteRequest();
            request.setDescripcion(txtDescripcion.getText().trim());
            request.setPrioridadId(cmbPrioridad.getSelectedIndex() + 1);
            request.setEstadoId(cmbEstado.getSelectedIndex() + 1);
            request.setUbicacionId(cmbUbicacion.getSelectedIndex() + 1);
            request.setAnonimo(false);
            
            // Crear reporte
            ReporteDto nuevo = reportesClient.crearReporte(usuario.getId(), request);
            
            JOptionPane.showMessageDialog(this, 
                "Reporte creado exitosamente con ID: " + nuevo.getId(), 
                "Éxito", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // Limpiar formulario
            txtDescripcion.setText("");
            
            // Actualizar lista
            listarReportes();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al crear reporte: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}

