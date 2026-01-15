package Backtracking;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class InterfazNReinasCompleta extends JFrame {
    private static final int N = 8; // Tamaño fijo del tablero según la guía
    private List<int[][]> todasSoluciones;
    private int solucionActual = 0;
    private final int TAMANO_CELDA = 70;
    private final Color COLOR_CLARO = new Color(240, 217, 181);
    private final Color COLOR_OSCURO = new Color(181, 136, 99);
    
    private JPanel panelTablero;
    private JLabel labelInfo;
    private JLabel lblSolActual; // Referencia directa para actualizar
    private JButton btnAnterior, btnSiguiente;

    public InterfazNReinasCompleta() {
        setTitle("Problema de las " + N + "-Reinas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Buscar todas las soluciones
        todasSoluciones = new ArrayList<>();
        buscarTodasSoluciones();
        
        if (todasSoluciones.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "No se encontraron soluciones para N = " + N, 
                "Sin soluciones", 
                JOptionPane.WARNING_MESSAGE);
            System.exit(0);
        }
        
        inicializarComponentes();
        configurarVentana();
    }
    
    private void inicializarComponentes() {
        // Panel principal con BorderLayout
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(new Color(245, 245, 245));
        
        // Panel superior para información
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBackground(new Color(230, 230, 230));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        labelInfo = new JLabel();
        labelInfo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        actualizarInformacion();
        panelSuperior.add(labelInfo);
        
        // Panel central para el tablero (con GridBagLayout para centrar)
        JPanel panelCentral = new JPanel(new GridBagLayout());
        panelCentral.setBackground(new Color(255, 255, 255));
        
        panelTablero = new PanelTablero();
        panelTablero.setPreferredSize(new Dimension(N * TAMANO_CELDA, N * TAMANO_CELDA));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(20, 20, 20, 20); // Márgenes para centrado perfecto
        panelCentral.add(panelTablero, gbc);
        
        // Panel inferior para controles
        JPanel panelInferior = new JPanel();
        panelInferior.setBackground(new Color(240, 240, 240));
        panelInferior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        btnAnterior = new JButton("◀ Anterior");
        btnAnterior.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnAnterior.setEnabled(false);
        btnAnterior.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (solucionActual > 0) {
                    solucionActual--;
                    actualizarInterfaz();
                }
            }
        });
        
        btnSiguiente = new JButton("Siguiente ▶");
        btnSiguiente.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        if (todasSoluciones.size() > 1) {
            btnSiguiente.setEnabled(true);
        } else {
            btnSiguiente.setEnabled(false);
        }
        btnSiguiente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (solucionActual < todasSoluciones.size() - 1) {
                    solucionActual++;
                    actualizarInterfaz();
                }
            }
        });
        
        // Botón para imprimir solución en consola
        JButton btnImprimir = new JButton("Imprimir en Consola");
        btnImprimir.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnImprimir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                imprimirSolucionConsola();
            }
        });
        
        // Botón para mostrar información del algoritmo
        JButton btnInfo = new JButton("ℹ️ Información");
        btnInfo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btnInfo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarInformacionAlgoritmo();
            }
        });
        
        panelInferior.add(btnAnterior);
        panelInferior.add(Box.createHorizontalStrut(10));
        panelInferior.add(btnSiguiente);
        panelInferior.add(Box.createHorizontalStrut(20));
        panelInferior.add(btnImprimir);
        panelInferior.add(Box.createHorizontalStrut(10));
        panelInferior.add(btnInfo);
        
        // Panel de estadísticas en el lado derecho
        JPanel panelEstadisticas = crearPanelEstadisticas();
        
        // Agregar paneles al principal
        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(panelCentral, BorderLayout.CENTER);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);
        panelPrincipal.add(panelEstadisticas, BorderLayout.EAST);
        
        add(panelPrincipal);
    }
    
    private JPanel crearPanelEstadisticas() {
        JPanel panelEstadisticas = new JPanel();
        panelEstadisticas.setLayout(new BoxLayout(panelEstadisticas, BoxLayout.Y_AXIS));
        panelEstadisticas.setBackground(new Color(250, 250, 250));
        panelEstadisticas.setBorder(BorderFactory.createTitledBorder("Información del Problema"));
        panelEstadisticas.setPreferredSize(new Dimension(220, 0));
        
        JLabel lblTitulo = new JLabel("Problema de las " + N + "-Reinas");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblTotal = new JLabel("Total soluciones: " + todasSoluciones.size());
        lblTotal.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblTotal.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblN = new JLabel("Tamaño del tablero: " + N + "x" + N);
        lblN.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblN.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lblTecnica = new JLabel("Técnica: Backtracking");
        lblTecnica.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblTecnica.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Crear la etiqueta de solución actual y guardar referencia
        lblSolActual = new JLabel("Solución actual: " + (solucionActual + 1));
        lblSolActual.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSolActual.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Separador
        JSeparator separador = new JSeparator(SwingConstants.HORIZONTAL);
        separador.setAlignmentX(Component.LEFT_ALIGNMENT);
        separador.setMaximumSize(new Dimension(200, 5));
        
        // Descripción del problema
        JTextArea txtDescripcion = new JTextArea();
        txtDescripcion.setText("Colocar " + N + " reinas en un tablero de " + N + "x" + N + " sin que se amenacen entre sí.");
        txtDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        txtDescripcion.setEditable(false);
        txtDescripcion.setBackground(new Color(250, 250, 250));
        txtDescripcion.setAlignmentX(Component.LEFT_ALIGNMENT);
        txtDescripcion.setMaximumSize(new Dimension(200, 60));
        
        panelEstadisticas.add(Box.createVerticalStrut(10));
        panelEstadisticas.add(lblTitulo);
        panelEstadisticas.add(Box.createVerticalStrut(10));
        panelEstadisticas.add(lblTotal);
        panelEstadisticas.add(Box.createVerticalStrut(5));
        panelEstadisticas.add(lblN);
        panelEstadisticas.add(Box.createVerticalStrut(5));
        panelEstadisticas.add(lblTecnica);
        panelEstadisticas.add(Box.createVerticalStrut(5));
        panelEstadisticas.add(lblSolActual);
        panelEstadisticas.add(Box.createVerticalStrut(10));
        panelEstadisticas.add(separador);
        panelEstadisticas.add(Box.createVerticalStrut(10));
        panelEstadisticas.add(txtDescripcion);
        panelEstadisticas.add(Box.createVerticalGlue());
        
        return panelEstadisticas;
    }
    
    private void configurarVentana() {
        pack(); // Ajusta el tamaño automáticamente según los componentes
        setLocationRelativeTo(null); // Centra la ventana en la pantalla
        setResizable(true);
        setMinimumSize(new Dimension(800, 600)); // Tamaño mínimo para buena visualización
        setVisible(true);
    }
    
    private void actualizarInterfaz() {
        panelTablero.repaint();
        actualizarInformacion();
        actualizarBotones();
        actualizarEstadisticas();
    }
    
    private void actualizarInformacion() {
        labelInfo.setText(String.format(
            "Solución %d de %d para N = %d (Tablero %dx%d)", 
            solucionActual + 1, 
            todasSoluciones.size(), 
            N,
            N,
            N
        ));
    }
    
    private void actualizarBotones() {
        btnAnterior.setEnabled(solucionActual > 0);
        btnSiguiente.setEnabled(solucionActual < todasSoluciones.size() - 1);
    }
    
    private void actualizarEstadisticas() {
        // Actualizar la etiqueta usando la referencia directa
        if (lblSolActual != null) {
            lblSolActual.setText("Solución actual: " + (solucionActual + 1));
        }
    }
    
    private void buscarTodasSoluciones() {
        int[][] tablero = new int[N][N];
        buscarSolucionesRecursivo(tablero, 0);
        System.out.println("Encontradas " + todasSoluciones.size() + " soluciones para N = " + N);
    }
    
    private void buscarSolucionesRecursivo(int[][] tablero, int columna) {
        if (columna >= N) {
            // Guardar una copia de la solución
            int[][] copia = new int[N][N];
            for (int i = 0; i < N; i++) {
                System.arraycopy(tablero[i], 0, copia[i], 0, N);
            }
            todasSoluciones.add(copia);
            return;
        }
        
        for (int fila = 0; fila < N; fila++) {
            if (esPosicionSegura(tablero, fila, columna)) {
                tablero[fila][columna] = 1;
                buscarSolucionesRecursivo(tablero, columna + 1);
                tablero[fila][columna] = 0; // Backtracking
            }
        }
    }
    
    private boolean esPosicionSegura(int[][] tablero, int fila, int columna) {
        // Verificar fila hacia la izquierda
        for (int i = 0; i < columna; i++) {
            if (tablero[fila][i] == 1) return false;
        }
        
        // Verificar diagonal superior izquierda
        for (int i = fila, j = columna; i >= 0 && j >= 0; i--, j--) {
            if (tablero[i][j] == 1) return false;
        }
        
        // Verificar diagonal inferior izquierda
        for (int i = fila, j = columna; i < N && j >= 0; i++, j--) {
            if (tablero[i][j] == 1) return false;
        }
        
        return true;
    }
    
    private void imprimirSolucionConsola() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("SOLUCIÓN " + (solucionActual + 1) + " DE " + todasSoluciones.size());
        System.out.println("Problema de las " + N + "-Reinas");
        System.out.println("Tamaño del tablero: " + N + "x" + N);
        System.out.println("=".repeat(60));
        
        int[][] solucion = todasSoluciones.get(solucionActual);
        
        // Imprimir coordenadas de columnas
        System.out.print("   ");
        for (int j = 0; j < N; j++) {
            System.out.print(" " + (char)('A' + j) + " ");
        }
        System.out.println();
        
        // Imprimir línea separadora
        System.out.print("  +");
        for (int j = 0; j < N; j++) {
            System.out.print("---");
        }
        System.out.println("+");
        
        // Imprimir tablero con números de fila
        for (int i = 0; i < N; i++) {
            System.out.print((i + 1) + " |");
            for (int j = 0; j < N; j++) {
                System.out.print(" " + (solucion[i][j] == 1 ? "Q" : ".") + " ");
            }
            System.out.println("| " + (i + 1));
        }
        
        // Imprimir línea separadora
        System.out.print("  +");
        for (int j = 0; j < N; j++) {
            System.out.print("---");
        }
        System.out.println("+");
        
        // Imprimir coordenadas de columnas
        System.out.print("   ");
        for (int j = 0; j < N; j++) {
            System.out.print(" " + (char)('A' + j) + " ");
        }
        System.out.println();
        
        System.out.println("=".repeat(60));
        System.out.println("Posiciones de las reinas:");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (solucion[i][j] == 1) {
                    System.out.println("  • Reina en: Fila " + (i + 1) + ", Columna " + (char)('A' + j));
                }
            }
        }
        System.out.println("=".repeat(60));
        
        JOptionPane.showMessageDialog(this,
            "Solución " + (solucionActual + 1) + " impresa en la consola.",
            "Información",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void mostrarInformacionAlgoritmo() {
        String mensaje = 
            "<html><div style='text-align: center; width: 400px;'>" +
            "<h2>Algoritmo de Backtracking</h2>" +
            "<p><b>Problema:</b> Colocar " + N + " reinas en un tablero de " + N + "×" + N + "<br>" +
            "sin que se amenacen entre sí.</p>" +
            "<hr>" +
            "<p><b>Técnica utilizada:</b> Backtracking (Vuelta atrás)</p>" +
            "<p><b>Funcionamiento:</b></p>" +
            "<ul style='text-align: left;'>" +
            "<li>Coloca reinas columna por columna</li>" +
            "<li>Verifica si la posición es segura</li>" +
            "<li>Si no es segura, retrocede (backtrack)</li>" +
            "<li>Continúa hasta encontrar todas las soluciones</li>" +
            "</ul>" +
            "<p><b>Total de soluciones para N=" + N + ":</b> " + todasSoluciones.size() + "</p>" +
            "<hr>" +
            "<p><i>N está fijado en 8 según las especificaciones de la práctica.</i></p>" +
            "</div></html>";
        
        JOptionPane.showMessageDialog(this,
            mensaje,
            "Información del Algoritmo",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Clase interna para el panel del tablero
    class PanelTablero extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            
            // Mejorar la calidad del renderizado
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                                RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, 
                                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            
            // Obtener la solución actual
            int[][] solucion = todasSoluciones.get(solucionActual);
            
            // Dibujar el tablero
            for (int fila = 0; fila < N; fila++) {
                for (int col = 0; col < N; col++) {
                    // Calcular posición
                    int x = col * TAMANO_CELDA;
                    int y = fila * TAMANO_CELDA;
                    
                    // Color de fondo alternado
                    Color colorFondo = ((fila + col) % 2 == 0) ? COLOR_CLARO : COLOR_OSCURO;
                    
                    // Dibujar celda
                    g2d.setColor(colorFondo);
                    g2d.fillRect(x, y, TAMANO_CELDA, TAMANO_CELDA);
                    
                    // Borde de la celda
                    g2d.setColor(Color.BLACK);
                    g2d.drawRect(x, y, TAMANO_CELDA, TAMANO_CELDA);
                    
                    // Dibujar reina si existe en esta posición
                    if (solucion[fila][col] == 1) {
                        dibujarReina(g2d, x, y);
                    }
                }
            }
            
            // Dibujar coordenadas en los bordes
            dibujarCoordenadas(g2d);
            
            // Dibujar borde exterior del tablero
            g2d.setStroke(new BasicStroke(3));
            g2d.setColor(new Color(0, 0, 0, 150));
            g2d.drawRect(0, 0, N * TAMANO_CELDA - 1, N * TAMANO_CELDA - 1);
        }
        
        private void dibujarReina(Graphics2D g2d, int x, int y) {
            // Sombra debajo de la reina
            g2d.setColor(new Color(0, 0, 0, 50));
            g2d.fillOval(x + 8, y + 8, TAMANO_CELDA - 10, TAMANO_CELDA - 10);
            
            // Círculo exterior (corona - base)
            g2d.setColor(new Color(220, 20, 60)); // Rojo carmesí
            g2d.fillOval(x + 5, y + 5, TAMANO_CELDA - 10, TAMANO_CELDA - 10);
            
            // Borde de la corona
            g2d.setColor(new Color(180, 0, 40));
            g2d.setStroke(new BasicStroke(2));
            g2d.drawOval(x + 5, y + 5, TAMANO_CELDA - 10, TAMANO_CELDA - 10);
            
            // Círculo interior
            GradientPaint gradiente = new GradientPaint(
                x + 15, y + 15, new Color(255, 240, 240),
                x + TAMANO_CELDA - 15, y + TAMANO_CELDA - 15, new Color(255, 220, 220)
            );
            g2d.setPaint(gradiente);
            g2d.fillOval(x + 15, y + 15, TAMANO_CELDA - 30, TAMANO_CELDA - 30);
            
            // Borde interior
            g2d.setColor(new Color(200, 150, 150));
            g2d.drawOval(x + 15, y + 15, TAMANO_CELDA - 30, TAMANO_CELDA - 30);
            
            // Letra Q en el centro
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.BOLD, 24));
            
            FontMetrics fm = g2d.getFontMetrics();
            String texto = "Q";
            int textoX = x + (TAMANO_CELDA - fm.stringWidth(texto)) / 2;
            int textoY = y + (TAMANO_CELDA + fm.getAscent()) / 2 - 5;
            
            // Sombra del texto
            g2d.setColor(new Color(255, 255, 255, 100));
            g2d.drawString(texto, textoX + 1, textoY + 1);
            
            // Texto principal
            g2d.setColor(Color.BLACK);
            g2d.drawString(texto, textoX, textoY);
            
            // Puntos decorativos en la corona (joyas)
            g2d.setColor(new Color(255, 215, 0)); // Dorado
            // Punto superior central
            g2d.fillOval(x + TAMANO_CELDA/2 - 5, y + 10, 10, 10);
            // Puntos laterales
            g2d.fillOval(x + 15, y + 20, 8, 8);
            g2d.fillOval(x + TAMANO_CELDA - 23, y + 20, 8, 8);
        }
        
        private void dibujarCoordenadas(Graphics2D g2d) {
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            
            // Coordenadas de filas (izquierda)
            for (int i = 0; i < N; i++) {
                String coord = String.valueOf(i + 1);
                int yPos = i * TAMANO_CELDA + TAMANO_CELDA/2 + 5;
                
                // Fondo para mejor visibilidad
                g2d.setColor(new Color(255, 255, 255, 150));
                g2d.fillRect(2, yPos - 12, 18, 18);
                
                // Texto
                g2d.setColor(Color.BLACK);
                g2d.drawString(coord, 5, yPos);
            }
            
            // Coordenadas de columnas (arriba)
            for (int i = 0; i < N; i++) {
                char coord = (char) ('A' + i);
                int xPos = i * TAMANO_CELDA + TAMANO_CELDA/2 - 5;
                
                // Fondo para mejor visibilidad
                g2d.setColor(new Color(255, 255, 255, 150));
                g2d.fillRect(xPos - 8, 2, 18, 18);
                
                // Texto
                g2d.setColor(Color.BLACK);
                g2d.drawString(String.valueOf(coord), xPos, 15);
            }
        }
        
        @Override
        public Dimension getPreferredSize() {
            return new Dimension(N * TAMANO_CELDA, N * TAMANO_CELDA);
        }
    }
    
    public static void main(String[] args) {
        // Establecer look and feel del sistema para mejor integración
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("No se pudo cargar el look and feel del sistema: " + e.getMessage());
        }
        
        // Ejecutar en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new InterfazNReinasCompleta();
            }
        });
    }
}