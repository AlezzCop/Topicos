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

public class ConsultaVista extends JPanel {

    private final Color AZUL_PASTEL = new Color(167, 211, 243); 
    private final Color BLANCO_HUESO = new Color(250, 245, 235);
    private final Color AZUL_OSCURO = new Color(45, 70, 90);
    private final Color SOMBRA_RETRO = new Color(100, 140, 170);

    public JComboBox<String> comboConsultas;
    public JButton btnEjecutar;
    public JTable tablaResultados;
    public DefaultTableModel modeloTabla;
    public JTextArea txtDescripcion;

    public ConsultaVista() {

        setLayout(new BorderLayout(15, 15));
        setBackground(AZUL_PASTEL);

        JLabel lblTitulo = new JLabel("CONSULTAS SQL INEGI", JLabel.CENTER);
        lblTitulo.setFont(new Font("Courier New", Font.BOLD, 30));
        lblTitulo.setForeground(AZUL_OSCURO);
        lblTitulo.setBorder(new EmptyBorder(20, 10, 10, 10));
        
        JPanel panelSuperior = new JPanel();
        panelSuperior.setLayout(new BoxLayout(panelSuperior, BoxLayout.Y_AXIS));
        panelSuperior.setBackground(AZUL_PASTEL);
        
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelSuperior.add(lblTitulo);
        panelSuperior.add(Box.createVerticalStrut(15)); // Espacio

        // Selector y Botón
        JPanel panelControles = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        panelControles.setBackground(AZUL_PASTEL);

        comboConsultas = new JComboBox<>();
        comboConsultas.setPreferredSize(new Dimension(650, 40));
        comboConsultas.setFont(new Font("Monospaced", Font.PLAIN, 14));
        comboConsultas.setBackground(BLANCO_HUESO);
        comboConsultas.setForeground(AZUL_OSCURO);
        comboConsultas.setBorder(new LineBorder(AZUL_OSCURO, 2));
        
        llenarConsultas();

        // Botón 
        btnEjecutar = new RetroButton("EJECUTAR CONSULTA");

        panelControles.add(comboConsultas);
        panelControles.add(btnEjecutar);
        
        panelSuperior.add(panelControles);
        panelSuperior.add(Box.createVerticalStrut(15));
        
        add(panelSuperior, BorderLayout.NORTH);

        modeloTabla = new DefaultTableModel();
        tablaResultados = new JTable(modeloTabla);
        estilizarTablaRetro(tablaResultados);

        JScrollPane scroll = new JScrollPane(tablaResultados);
        scroll.getViewport().setBackground(BLANCO_HUESO);
        scroll.setBorder(BorderFactory.createLineBorder(AZUL_OSCURO, 3));
        
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(AZUL_PASTEL);
        panelTabla.setBorder(new EmptyBorder(0, 20, 0, 20)); // Márgenes laterales
        
        panelTabla.add(scroll, BorderLayout.CENTER);

        add(panelTabla, BorderLayout.CENTER);

        txtDescripcion = new JTextArea(4, 20);
        txtDescripcion.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtDescripcion.setBackground(BLANCO_HUESO);
        txtDescripcion.setForeground(AZUL_OSCURO);
        txtDescripcion.setEditable(false);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        
        JScrollPane areaDesc = new JScrollPane(txtDescripcion);
        areaDesc.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(AZUL_OSCURO, 2),
                "RESULTADO / LOG:",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Monospaced", Font.BOLD, 14),
                AZUL_OSCURO
        ));
        
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(AZUL_PASTEL);
        panelInferior.setBorder(new EmptyBorder(10, 20, 20, 20));
        panelInferior.add(areaDesc, BorderLayout.CENTER);

        add(panelInferior, BorderLayout.SOUTH);
    }

    private void llenarConsultas() {
        comboConsultas.addItem("1. ¿Cuántas localidades tiene el primer municipio de la entidad 25?");
        comboConsultas.addItem("2. ¿Cuántas mujeres viven en el municipio 4 de la entidad 20?");
        comboConsultas.addItem("3. Municipios cuyo nombre contiene 'OCOTLAN'");
        comboConsultas.addItem("4. ¿Cuántas localidades hay en las entidades 1, 4 y 5?");
        comboConsultas.addItem("5. Entidad con menos localidades");
        comboConsultas.addItem("6. Municipio con mayor población femenina");
        comboConsultas.addItem("7. Total de mujeres en el país");
        comboConsultas.addItem("8. Municipio con menor población masculina");
        comboConsultas.addItem("9. Entidad con menor cantidad de municipios");
        comboConsultas.addItem("10. Población 5 a 19 años");
        comboConsultas.addItem("11. Entidades con más de 5M entre 15 y 29 años");
        comboConsultas.addItem("12. Municipio con más adultos mayores");
        comboConsultas.addItem("13. Derechohabientes del IMSS en Oaxaca");
        comboConsultas.addItem("14. Top 3 entidades con más ISSSTE");
        comboConsultas.addItem("15. Población afrodescendiente por entidad");
        comboConsultas.addItem("16. Analfabetismo 15+ en Veracruz");
        comboConsultas.addItem("17. Localidades que empiezan con ATZOMPA");
        comboConsultas.addItem("18. ELIMINAR localidades 'ATZOMPA%'");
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
            setPreferredSize(new Dimension(200, 45)); 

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