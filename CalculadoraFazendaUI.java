import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculadoraFazendaUI extends JFrame {

    private JTextField campoDiametro;
    private JTextField campoVoltas;
    private JLabel labelResultadoArame;
    private JLabel labelResultadoRaio;
    private JLabel labelResultadoComprimento;
    private JButton botaoCalcular;

    public CalculadoraFazendaUI() {
        setTitle(" DESAFIO FAZENDA - CÁLCULO DE ARAME");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        setLayout(new GridBagLayout()); 
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.insets = new Insets(8, 8, 8, 8); 
        
        campoDiametro = new JTextField("1.0", 15); 
        campoVoltas = new JTextField("4", 15);     
        botaoCalcular = new JButton("Calcular Arame Necessário (km)");
    
        JLabel labelDiametro = new JLabel("Diâmetro da Circunferência (km):");
        JLabel labelVoltas = new JLabel("Número de Voltas do Arame:");

        labelResultadoRaio = new JLabel("Raio (R): Aguardando Cálculo");
        labelResultadoComprimento = new JLabel("Comprimento (C): Aguardando Cálculo");
        labelResultadoArame = new JLabel("Arame Total (A): Aguardando Cálculo"); 
        
        labelResultadoArame.setFont(new Font("Arial", Font.BOLD, 14));
        labelResultadoArame.setForeground(new Color(0, 100, 0)); 
        
        gbc.anchor = GridBagConstraints.WEST; 
        gbc.fill = GridBagConstraints.NONE;   
        
        gbc.gridx = 0; gbc.gridy = 0; 
        add(labelDiametro, gbc);

        gbc.gridx = 1; gbc.gridy = 0; 
        gbc.fill = GridBagConstraints.HORIZONTAL; 
        gbc.weightx = 1.0; 
        add(campoDiametro, gbc);

        gbc.gridx = 0; gbc.gridy = 1; 
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        add(labelVoltas, gbc);

        gbc.gridx = 1; gbc.gridy = 1; 
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        add(campoVoltas, gbc);

        gbc.gridx = 0; gbc.gridy = 2; 
        gbc.gridwidth = 2; 
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        
        gbc.insets = new Insets(20, 8, 20, 8); 
        add(botaoCalcular, gbc);
        
        gbc.gridwidth = 2; 
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER; 
        gbc.insets = new Insets(4, 8, 4, 8); 

        gbc.gridx = 0; gbc.gridy = 3; 
        add(labelResultadoRaio, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        add(labelResultadoComprimento, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.insets = new Insets(10, 8, 10, 8); 
        add(labelResultadoArame, gbc);
        
        botaoCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularArame(); 
            }
        });

        pack(); 
        setLocationRelativeTo(null); 
        
        setVisible(true);
    }
    
    private void calcularArame() {
        try {
            double diametro = Double.parseDouble(campoDiametro.getText());
            int voltas = Integer.parseInt(campoVoltas.getText());
            
            // ---------------------------------------------------------------------
            // Lógica das Fórmulas:
            
            // Cálculo do Raio (R)
            // Lógica: O Raio é sempre metade do Diâmetro.
            double raio = diametro / 2.0; 
            
            // Cálculo do Comprimento da Circunferência (C)
            // Lógica: A volta única (Comprimento) é calculada por Pi (π) vezes o Diâmetro.
            // Fórmula: C = π * D
            double comprimento = Math.PI * diametro;
            
            // Cálculo do Arame Total (A)
            // Lógica: O total de arame é o Comprimento de uma volta multiplicado pelo número total de Voltas.
            // Fórmula: A = C * Voltas
            double arameTotal = comprimento * voltas;
            
            // ---------------------------------------------------------------------
            
            labelResultadoRaio.setText(String.format("Raio (R): %.4f km", raio));
            labelResultadoComprimento.setText(String.format("Comprimento (C): %.4f km", comprimento));
            labelResultadoArame.setText(String.format("Arame Total (A): %.4f km", arameTotal));
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Erro: Insira apenas valores numéricos válidos (ex: 1.5 ou 4).", 
                "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculadoraFazendaUI());
    }
}
