/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.vista;

/**
 *
 * @author kimye
 */
import com.general.modelo.Localidades;
import com.general.modelo.LocalidadesDAO;
import com.general.controlador.LocalidadesController;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class LocalidadesVista extends JFrame {

    // PALETA DE COLORES
    private final Color AZUL_PASTEL = new Color(167, 211, 243);
    private final Color BLANCO_HUESO = new Color(250, 245, 235);
    private final Color AZUL_OSCURO = new Color(45, 70, 90);
    private final Color SOMBRA_RETRO = new Color(100, 140, 170);
    private int idLocalidadOriginal = -1;
    public JTable tablaLocalidades;
    public DefaultTableModel modelo;
    public JTextField txtIdEntidad, txtIdMunicipio, txtIdLocalidad, txtNomLoc, txtLongitud, txtLatitud, txtAltitud,
            txtPobTot, txtPobFem, txtPobMas;
    public JButton btnInsertar, btnActualizar, btnBorrar;

    private final String[] columnas = {
            "IDENTIDAD", "IDMUNICIPIO", "IDLOCALIDAD", "NOM_LOC",
            "LONGITUD", "LATITUD", "ALTITUD", "POBTOT", "POBFEM", "POBMAS"
    };

    public LocalidadesVista() {
        setTitle("INEGI - Localidades");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(AZUL_PASTEL);
        setJMenuBar(MenuGenerator.createMenuBar(this));

        // 1. ENCABEZADO
        JLabel lblTitulo = new JLabel("LOCALIDADES", JLabel.CENTER);
        lblTitulo.setFont(new Font("Courier New", Font.BOLD, 30));
        lblTitulo.setForeground(AZUL_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(20, 10, 10, 10));
        add(lblTitulo, BorderLayout.NORTH);

        // 2. TABLA
        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaLocalidades = new JTable(modelo);
        estilizarTablaRetro(tablaLocalidades); // estilo visual

        JScrollPane scroll = new JScrollPane(tablaLocalidades);
        scroll.getViewport().setBackground(BLANCO_HUESO);
        scroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));

        // Panel contenedor para márgenes
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(AZUL_PASTEL);
        panelTabla.setBorder(new EmptyBorder(0, 0, 0, 20));
        panelTabla.add(scroll, BorderLayout.CENTER);

        add(panelTabla, BorderLayout.CENTER);

        // 3. PANEL DE CAMPOS
        JPanel panelCamposInterno = new JPanel(new GridLayout(10, 2, 8, 8));
        panelCamposInterno.setBackground(AZUL_PASTEL);
        panelCamposInterno.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Inicializar campos con Helper
        txtIdEntidad = agregarCampoRetro(panelCamposInterno, "IDENTIDAD:");
        txtIdMunicipio = agregarCampoRetro(panelCamposInterno, "IDMUNICIPIO:");
        txtIdLocalidad = agregarCampoRetro(panelCamposInterno, "IDLOCALIDAD:");
        txtNomLoc = agregarCampoRetro(panelCamposInterno, "NOM_LOC:");
        txtLongitud = agregarCampoRetro(panelCamposInterno, "LONGITUD:");
        txtLatitud = agregarCampoRetro(panelCamposInterno, "LATITUD:");
        txtAltitud = agregarCampoRetro(panelCamposInterno, "ALTITUD:");
        txtPobTot = agregarCampoRetro(panelCamposInterno, "POBTOT:");
        txtPobFem = agregarCampoRetro(panelCamposInterno, "POBFEM:");
        txtPobMas = agregarCampoRetro(panelCamposInterno, "POBMAS:");

        // Wrapper con título y borde
        JPanel panelFormWrapper = new JPanel(new BorderLayout());
        panelFormWrapper.setBackground(AZUL_PASTEL);
        panelFormWrapper.setBorder(new EmptyBorder(0, 20, 0, 10));

        JLabel lblDatos = new JLabel("DATOS DE LOCALIDAD", SwingConstants.CENTER);
        lblDatos.setFont(new Font("Monospaced", Font.BOLD, 16));
        lblDatos.setForeground(AZUL_OSCURO);
        lblDatos.setBorder(new EmptyBorder(0, 0, 10, 0));

        // Scroll
        JScrollPane scrollCampos = new JScrollPane(panelCamposInterno);
        scrollCampos.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));
        scrollCampos.setPreferredSize(new Dimension(320, 0));

        panelFormWrapper.add(lblDatos, BorderLayout.NORTH);
        panelFormWrapper.add(scrollCampos, BorderLayout.CENTER);

        add(panelFormWrapper, BorderLayout.WEST);

        // 4. PANEL DE BOTONES
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        panelBotones.setBackground(AZUL_PASTEL);

        // Instanciar botones personalizados
        btnInsertar = new RetroButton("INSERTAR");
        btnActualizar = new RetroButton("ACTUALIZAR");
        btnBorrar = new RetroButton("BORRAR");

        panelBotones.add(btnInsertar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnBorrar);
        panelBotones.add(Box.createHorizontalStrut(20));

        add(panelBotones, BorderLayout.SOUTH);

        LocalidadesDAO dao = new LocalidadesDAO();
        new LocalidadesController(this, dao);
        // EVENTOS
        tablaLocalidades.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tablaLocalidades.getSelectedRow();
                if (fila >= 0) {
                    for (int i = 0; i < columnas.length; i++) {
                        Object v = modelo.getValueAt(fila, i);
                        String txt = v == null ? "" : v.toString();
                        switch (i) {
                            case 0:
                                txtIdEntidad.setText(txt);
                                break;
                            case 1:
                                txtIdMunicipio.setText(txt);
                                break;
                            case 2:
                                txtIdLocalidad.setText(txt);
                                break;
                            case 3:
                                txtNomLoc.setText(txt);
                                break;
                            case 4:
                                txtLongitud.setText(txt);
                                break;
                            case 5:
                                txtLatitud.setText(txt);
                                break;
                            case 6:
                                txtAltitud.setText(txt);
                                break;
                            case 7:
                                txtPobTot.setText(txt);
                                break;
                            case 8:
                                txtPobFem.setText(txt);
                                break;
                            case 9:
                                txtPobMas.setText(txt);
                                break;
                        }
                    }
                }
            }
        });
    }

    // HELPERS
    private JTextField agregarCampoRetro(JPanel panel, String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Monospaced", Font.BOLD, 12));
        label.setForeground(AZUL_OSCURO);

        JTextField campo = new JTextField();
        campo.setFont(new Font("Monospaced", Font.PLAIN, 12));
        campo.setBackground(BLANCO_HUESO);
        campo.setForeground(Color.BLACK);
        campo.setCaretColor(AZUL_OSCURO);
        // Borde grueso + padding
        campo.setBorder(new CompoundBorder(
                new LineBorder(AZUL_OSCURO, 2),
                new EmptyBorder(4, 4, 4, 4)));

        panel.add(label);
        panel.add(campo);
        return campo;
    }

    private void estilizarTablaRetro(JTable tabla) {
        tabla.setBackground(BLANCO_HUESO);
        tabla.setForeground(AZUL_OSCURO);
        tabla.setFont(new Font("Monospaced", Font.PLAIN, 12));
        tabla.setRowHeight(25);
        tabla.setGridColor(AZUL_OSCURO);
        tabla.setShowGrid(true);
        // Ajustar columnas
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JTableHeader header = tabla.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row,
                        column);
                lbl.setBackground(AZUL_OSCURO);
                lbl.setForeground(BLANCO_HUESO);
                lbl.setFont(new Font("Courier New", Font.BOLD, 12));
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setBorder(BorderFactory.createLineBorder(BLANCO_HUESO, 1));
                return lbl;
            }
        });
    }

    // MÉTODOS
    public void mostrarLocalidades(List<Localidades> lista) {
        SwingUtilities.invokeLater(() -> {
            modelo.setRowCount(0);
            for (Localidades l : lista) {
                Object[] fila = new Object[] {
                        l.getIDENTIDAD(), l.getIDMUNICIPIO(), l.getIDLOCALIDAD(), l.getNOM_LOC(),
                        l.getLONGITUD(), l.getLATITUD(), l.getALTITUD(),
                        l.getPOBTOT(), l.getPOBFEM(), l.getPOBMAS()
                };
                modelo.addRow(fila);
            }
        });
    }

    public Localidades getLocalidadFromForm() {
        try {
            int idE = txtIdEntidad.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtIdEntidad.getText().trim());
            int idM = txtIdMunicipio.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtIdMunicipio.getText().trim());
            int idL = txtIdLocalidad.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtIdLocalidad.getText().trim());
            String nom = txtNomLoc.getText().trim();
            String lon = txtLongitud.getText().trim();
            String lat = txtLatitud.getText().trim();
            int alt = txtAltitud.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtAltitud.getText().trim());
            int pobt = txtPobTot.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtPobTot.getText().trim());
            int pobf = txtPobFem.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtPobFem.getText().trim());
            int pobm = txtPobMas.getText().trim().isEmpty() ? 0 : Integer.parseInt(txtPobMas.getText().trim());
            return new Localidades(idE, idM, idL, nom, lon, lat, alt, pobt, pobf, pobm);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Formato numérico inválido en alguno de los campos.",
                    "Formato inválido", JOptionPane.WARNING_MESSAGE);
            return null;
        }
    }

    public Localidades getSelectedFromTable() {
        int fila = tablaLocalidades.getSelectedRow();
        if (fila < 0)
            return null;
        try {
            int idE = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
            int idM = Integer.parseInt(modelo.getValueAt(fila, 1).toString());
            int idL = Integer.parseInt(modelo.getValueAt(fila, 2).toString());
            String nom = modelo.getValueAt(fila, 3) == null ? "" : modelo.getValueAt(fila, 3).toString();
            String lon = modelo.getValueAt(fila, 4) == null ? "" : modelo.getValueAt(fila, 4).toString();
            String lat = modelo.getValueAt(fila, 5) == null ? "" : modelo.getValueAt(fila, 5).toString();
            int alt = modelo.getValueAt(fila, 6) == null ? 0 : Integer.parseInt(modelo.getValueAt(fila, 6).toString());
            int pobt = modelo.getValueAt(fila, 7) == null ? 0 : Integer.parseInt(modelo.getValueAt(fila, 7).toString());
            int pobf = modelo.getValueAt(fila, 8) == null ? 0 : Integer.parseInt(modelo.getValueAt(fila, 8).toString());
            int pobm = modelo.getValueAt(fila, 9) == null ? 0 : Integer.parseInt(modelo.getValueAt(fila, 9).toString());

            return new Localidades(idE, idM, idL, nom, lon, lat, alt, pobt, pobf, pobm);
        } catch (Exception ex) {
            return null;
        }
    }

    public void limpiarCampos() {
        txtIdEntidad.setText("");
        txtIdMunicipio.setText("");
        txtIdLocalidad.setText("");
        txtNomLoc.setText("");
        txtLongitud.setText("");
        txtLatitud.setText("");
        txtAltitud.setText("");
        txtPobTot.setText("");
        txtPobFem.setText("");
        txtPobMas.setText("");
        idLocalidadOriginal = -1;

    }

    // BOTÓN PERSONALIZADO
    class RetroButton extends JButton {
        private boolean isHovered = false;

        public RetroButton(String text) {
            super(text);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setForeground(AZUL_OSCURO);
            setFont(new Font("Monospaced", Font.BOLD, 14));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(130, 45));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    isHovered = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    isHovered = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();
            int arc = 20;
            int shadowOffset = 4;

            g2.setColor(SOMBRA_RETRO);
            g2.fillRoundRect(shadowOffset, shadowOffset, width - shadowOffset, height - shadowOffset, arc, arc);

            if (isHovered) {
                g2.setColor(Color.WHITE);
                g2.translate(1, 1);
            } else {
                g2.setColor(BLANCO_HUESO);
            }

            g2.fillRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);

            g2.setColor(AZUL_OSCURO);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);

            super.paintComponent(g2);
        }
    }
}