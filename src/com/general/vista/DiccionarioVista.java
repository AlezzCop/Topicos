/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.vista;

/**
 *
 * @author kimye
 */
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DiccionarioVista extends JPanel {

    private final Color AZUL_PASTEL = new Color(167, 211, 243); 
    private final Color BLANCO_HUESO = new Color(250, 245, 235);
    private final Color AZUL_OSCURO = new Color(45, 70, 90);
    private final Color SOMBRA_RETRO = new Color(100, 140, 170);

    public JTable tablaDiccionario;
    public DefaultTableModel modelo;

    public JTextField txtMnemonico, txtIndicador, txtDescripcion, txtRangos, txtLongitud;
    public JButton btnInsertar, btnActualizar, btnEliminar;

    public DiccionarioVista() {

        setLayout(new BorderLayout(15, 15));
        setBackground(AZUL_PASTEL);

        JLabel lblTitulo = new JLabel("DICCIONARIO DE DATOS", JLabel.CENTER);
        lblTitulo.setFont(new Font("Courier New", Font.BOLD, 30));
        lblTitulo.setForeground(AZUL_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(20, 10, 10, 10));
        add(lblTitulo, BorderLayout.NORTH);

        String[] columnas = {"MNEMONICO", "INDICADOR", "DESCRIPCION", "RANGOS", "LONGITUD"};
        modelo = new DefaultTableModel(columnas, 0) {
            @Override 
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tablaDiccionario = new JTable(modelo);
        estilizarTablaRetro(tablaDiccionario); 

        JScrollPane scroll = new JScrollPane(tablaDiccionario);
        scroll.getViewport().setBackground(BLANCO_HUESO);
        scroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));

        
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(AZUL_PASTEL);
        panelTabla.setBorder(new EmptyBorder(0, 0, 0, 20));
        panelTabla.add(scroll, BorderLayout.CENTER);

        add(panelTabla, BorderLayout.CENTER);
        
        tablaDiccionario.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
        int fila = tablaDiccionario.getSelectedRow();
        if (fila >= 0) {
            txtMnemonico.setText(tablaDiccionario.getValueAt(fila, 0).toString());
            txtIndicador.setText(tablaDiccionario.getValueAt(fila, 1).toString());
            txtDescripcion.setText(tablaDiccionario.getValueAt(fila, 2).toString());
            txtRangos.setText(tablaDiccionario.getValueAt(fila, 3).toString());
            txtLongitud.setText(tablaDiccionario.getValueAt(fila, 4).toString());
        }
    }
});

        JPanel panelCampos = new JPanel();
        panelCampos.setLayout(new BoxLayout(panelCampos, BoxLayout.Y_AXIS));
        panelCampos.setBackground(AZUL_PASTEL);
        panelCampos.setBorder(new EmptyBorder(0, 20, 0, 10));
        panelCampos.setPreferredSize(new Dimension(300, 0));

        txtMnemonico = crearCampoRetro();
        txtIndicador = crearCampoRetro();
        txtDescripcion = crearCampoRetro();
        txtRangos = crearCampoRetro();
        txtLongitud = crearCampoRetro();

        agregarCampoAlPanel(panelCampos, "MNEMÓNICO:", txtMnemonico);
        agregarCampoAlPanel(panelCampos, "INDICADOR:", txtIndicador);
        agregarCampoAlPanel(panelCampos, "DESCRIPCIÓN:", txtDescripcion);
        agregarCampoAlPanel(panelCampos, "RANGOS:", txtRangos);
        agregarCampoAlPanel(panelCampos, "LONGITUD:", txtLongitud);

        add(panelCampos, BorderLayout.WEST);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        panelBotones.setBackground(AZUL_PASTEL);

        btnInsertar = new RetroButton("INSERTAR");
        btnActualizar = new RetroButton("ACTUALIZAR");
        btnEliminar = new RetroButton("ELIMINAR");
       

        panelBotones.add(btnInsertar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(Box.createHorizontalStrut(20)); 
        

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void agregarCampoAlPanel(JPanel panel, String labelText, JTextField campo) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Monospaced", Font.BOLD, 14));
        label.setForeground(AZUL_OSCURO);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(campo);
        panel.add(Box.createVerticalStrut(15));
    }

    private JTextField crearCampoRetro() {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txt.setBackground(BLANCO_HUESO);
        txt.setForeground(Color.BLACK);
        txt.setCaretColor(AZUL_OSCURO);
        // Borde grueso + padding
        txt.setBorder(new CompoundBorder(
            new LineBorder(AZUL_OSCURO, 2), 
            new EmptyBorder(5, 5, 5, 5)
        ));
        txt.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        txt.setAlignmentX(Component.LEFT_ALIGNMENT);
        return txt;
    }

    private void estilizarTablaRetro(JTable tabla) {
        tabla.setBackground(BLANCO_HUESO);
        tabla.setForeground(AZUL_OSCURO);
        tabla.setFont(new Font("Monospaced", Font.PLAIN, 13));
        tabla.setRowHeight(28); 
        tabla.setGridColor(AZUL_OSCURO);
        tabla.setShowGrid(true);
        
        JTableHeader header = tabla.getTableHeader();
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                lbl.setBackground(AZUL_OSCURO);
                lbl.setForeground(BLANCO_HUESO);
                lbl.setFont(new Font("Courier New", Font.BOLD, 14));
                lbl.setHorizontalAlignment(SwingConstants.CENTER);
                lbl.setBorder(BorderFactory.createLineBorder(BLANCO_HUESO, 1));
                return lbl;
            }
        });
    }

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
            setPreferredSize(new Dimension(140, 45));

            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e) { isHovered = true; repaint(); }
                @Override public void mouseExited(MouseEvent e) { isHovered = false; repaint(); }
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

            // Sombra
            g2.setColor(SOMBRA_RETRO);
            g2.fillRoundRect(shadowOffset, shadowOffset, width - shadowOffset, height - shadowOffset, arc, arc);

            // Botón
            if (isHovered) {
                g2.setColor(Color.WHITE);
                g2.translate(1, 1);
            } else {
                g2.setColor(BLANCO_HUESO);
            }
            
            g2.fillRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);

            // Borde
            g2.setColor(AZUL_OSCURO);
            g2.setStroke(new BasicStroke(2));
            g2.drawRoundRect(0, 0, width - shadowOffset, height - shadowOffset, arc, arc);

            super.paintComponent(g2);
        }
    }
}