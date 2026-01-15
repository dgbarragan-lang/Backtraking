package Backtracking;

import javax.swing.*;
import java.awt.*;

public class InterfazNReinas extends JFrame {
    private static final int N = 8;
    private final int TAMANO_CELDA = 70;
    
    public InterfazNReinas() {
        setTitle("Solución del Problema de las " + N + "-Reinas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Resolver el problema
        int[][] tablero = new int[N][N];
        boolean solucionEncontrada = resolverNReinas(tablero, 0);
        
        if (!solucionEncontrada) {
            JOptionPane.showMessageDialog(this, "No se encontró solución.");
            System.exit(0);
        }
        
        // Configurar layout principal
        setLayout(new BorderLayout());
        
        // Panel del tablero centrado
        JPanel panelContenedor = new JPanel(new GridBagLayout());
        panelContenedor.setBackground(Color.WHITE);
        
        PanelTableroCentrado panelTablero = new PanelTableroCentrado(tablero);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(40, 40, 40, 40); // Márgenes grandes para mejor centrado
        
        panelContenedor.add(panelTablero, gbc);
        
        // Título
        JLabel titulo = new JLabel("Problema de las " + N + "-Reinas - Solución Encontrada", 
                                  SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        // Información
        JLabel info = new JLabel("Usando algoritmo de Backtracking", SwingConstants.CENTER);
        info.setFont(new Font("Arial", Font.ITALIC, 14));
        info.setForeground(Color.GRAY);
        
        JPanel panelTitulo = new JPanel(new BorderLayout());
        panelTitulo.add(titulo, BorderLayout.CENTER);
        panelTitulo.add(info, BorderLayout.SOUTH);
        panelTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Agregar componentes
        add(panelTitulo, BorderLayout.NORTH);
        add(panelContenedor, BorderLayout.CENTER);
        
        // Ajustar tamaño y centrar
        pack();
        setLocationRelativeTo(null); // Centra la ventana en la pantalla
        setResizable(false);
        setVisible(true);
    }
    
    // Métodos del algoritmo de backtracking
    private boolean resolverNReinas(int[][] tablero, int col) {
        if (col >= N) return true;
        
        for (int i = 0; i < N; i++) {
            if (esSeguro(tablero, i, col)) {
                tablero[i][col] = 1;
                if (resolverNReinas(tablero, col + 1)) return true;
                tablero[i][col] = 0; // Backtracking
            }
        }
        return false;
    }
    
    private boolean esSeguro(int[][] tablero, int fila, int col) {
        for (int i = 0; i < col; i++) 
            if (tablero[fila][i] == 1) return false;
        for (int i = fila, j = col; i >= 0 && j >= 0; i--, j--) 
            if (tablero[i][j] == 1) return false;
        for (int i = fila, j = col; j >= 0 && i < N; i++, j--) 
            if (tablero[i][j] == 1) return false;
        return true;
    }
    
    // Clase para el panel del tablero centrado
    class PanelTableroCentrado extends JPanel {
        private int[][] tablero;
        
        public PanelTableroCentrado(int[][] tablero) {
            this.tablero = tablero;
            setPreferredSize(new Dimension(N * TAMANO_CELDA, N * TAMANO_CELDA));
            setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
        }
        
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            
            // Suavizar bordes
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, 
                                RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Dibujar tablero
            for (int fila = 0; fila < N; fila++) {
                for (int col = 0; col < N; col++) {
                    int x = col * TAMANO_CELDA;
                    int y = fila * TAMANO_CELDA;
                    
                    // Color alternado
                    if ((fila + col) % 2 == 0) {
                        g2d.setColor(new Color(255, 255, 255)); // Blanco
                    } else {
                        g2d.setColor(new Color(100, 100, 100)); // Gris
                    }
                    
                    g2d.fillRect(x, y, TAMANO_CELDA, TAMANO_CELDA);
                    
                    // Reina
                    if (tablero[fila][col] == 1) {
                        g2d.setColor(Color.RED);
                        g2d.fillOval(x + 10, y + 10, TAMANO_CELDA - 20, TAMANO_CELDA - 20);
                        
                        g2d.setColor(Color.WHITE);
                        g2d.setFont(new Font("Arial", Font.BOLD, 24));
                        FontMetrics fm = g2d.getFontMetrics();
                        String texto = "Q";
                        int textoX = x + (TAMANO_CELDA - fm.stringWidth(texto)) / 2;
                        int textoY = y + (TAMANO_CELDA + fm.getAscent()) / 2 - 5;
                        g2d.drawString(texto, textoX, textoY);
                    }
                    
                    // Borde de celda
                    g2d.setColor(Color.BLACK);
                    g2d.drawRect(x, y, TAMANO_CELDA, TAMANO_CELDA);
                }
            }
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new InterfazNReinas();
        });
    }
}