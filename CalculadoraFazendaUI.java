import javax.swing.*;              // Importa biblioteca para interface gráfica (GUI)
import java.awt.*;                 // Importa classes de layouts e gráficos
import java.awt.event.ActionEvent;   // Importa evento de ação (clique de botão)
import java.awt.event.ActionListener; // Importa interface para ouvir eventos

public class CalculadoraFazendaUI extends JFrame { // Cria a classe principal (a janela)

    private JTextField campoDiametro;              // Campo para digitar o diâmetro
    private JTextField campoVoltas;                // Campo para digitar o número de voltas
    private JLabel labelResultadoArame;            // Rótulo para mostrar o arame total
    private JLabel labelResultadoRaio;             // Rótulo para mostrar o raio
    private JLabel labelResultadoComprimento;      // Rótulo para mostrar o comprimento (perímetro)
    private JButton botaoCalcular;                // Botão para iniciar o cálculo

    public CalculadoraFazendaUI() {            // Construtor da janela
        setTitle("🚜 DESAFIO FAZENDA - CÁLCULO DE ARAME"); // Define o título da janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // Fecha o programa ao fechar a janela
        
        setLayout(new GridBagLayout());             // Define o layout mais flexível
        GridBagConstraints gbc = new GridBagConstraints(); // Cria objeto para regras de layout
        
        gbc.insets = new Insets(8, 8, 8, 8);      // Define espaçamento interno entre componentes
        
        campoDiametro = new JTextField("1.0", 15); // Cria campo de diâmetro (valor inicial 1.0)
        campoVoltas = new JTextField("4", 15);     // Cria campo de voltas (valor inicial 4)
        botaoCalcular = new JButton("Calcular Arame Necessário (km)"); // Cria o botão
    
        JLabel labelDiametro = new JLabel("Diâmetro da Circunferência (km):"); // Rótulo para o diâmetro
        JLabel labelVoltas = new JLabel("Número de Voltas do Arame:");             // Rótulo para as voltas

        labelResultadoRaio = new JLabel("Raio (R): Aguardando Cálculo");             // Rótulo do Raio
        labelResultadoComprimento = new JLabel("Comprimento (C): Aguardando Cálculo"); // Rótulo do Comprimento
        labelResultadoArame = new JLabel("Arame Total (A): Aguardando Cálculo");    // Rótulo do Resultado Final
        
        labelResultadoArame.setFont(new Font("Arial", Font.BOLD, 14)); // Define fonte em negrito
        labelResultadoArame.setForeground(new Color(0, 100, 0));       // Define a cor do texto para verde
        
        gbc.anchor = GridBagConstraints.WEST; // Alinha componentes à esquerda
        gbc.fill = GridBagConstraints.NONE;   // Componentes não preenchem o espaço
        
        gbc.gridx = 0; gbc.gridy = 0; // Posição (coluna 0, linha 0)
        add(labelDiametro, gbc);      // Adiciona o rótulo do Diâmetro

        gbc.gridx = 1; gbc.gridy = 0; // Posição (coluna 1, linha 0)
        gbc.fill = GridBagConstraints.HORIZONTAL; // Componente preenche o espaço horizontalmente
        gbc.weightx = 1.0;            // Permite que o campo de texto se expanda
        add(campoDiametro, gbc);      // Adiciona o campo de Diâmetro

        gbc.gridx = 0; gbc.gridy = 1; // Posição (coluna 0, linha 1)
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        add(labelVoltas, gbc);        // Adiciona o rótulo de Voltas

        gbc.gridx = 1; gbc.gridy = 1; // Posição (coluna 1, linha 1)
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        add(campoVoltas, gbc);        // Adiciona o campo de Voltas

        gbc.gridx = 0; gbc.gridy = 2; // Posição (coluna 0, linha 2)
        gbc.gridwidth = 2;            // O componente ocupa 2 colunas (largura total)
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.CENTER;
        
        gbc.insets = new Insets(20, 8, 20, 8); // Aumenta o espaçamento em torno do botão
        add(botaoCalcular, gbc);            // Adiciona o botão de cálculo
        
        gbc.gridwidth = 2; // Volta a ocupar 2 colunas
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER; // Centraliza os resultados
        gbc.insets = new Insets(4, 8, 4, 8); // Reduz o espaçamento dos resultados

        gbc.gridx = 0; gbc.gridy = 3; // Posição (linha 3)
        add(labelResultadoRaio, gbc);      // Adiciona o rótulo do Raio

        gbc.gridx = 0; gbc.gridy = 4; // Posição (linha 4)
        add(labelResultadoComprimento, gbc); // Adiciona o rótulo do Comprimento
        
        gbc.gridx = 0; gbc.gridy = 5; // Posição (linha 5)
        gbc.insets = new Insets(10, 8, 10, 8); // Aumenta o espaçamento do resultado final
        add(labelResultadoArame, gbc);      // Adiciona o rótulo do Arame Total
        
        botaoCalcular.addActionListener(new ActionListener() { // Adiciona a ação de clique ao botão
            @Override
            public void actionPerformed(ActionEvent e) {
                calcularArame(); // Chama o método de cálculo quando o botão é clicado
            }
        });

        pack(); // Ajusta o tamanho da janela ao conteúdo
        setLocationRelativeTo(null); // Centraliza a janela na tela
        
        setVisible(true); // Torna a janela visível
    }
    
    private void calcularArame() { // Método que contém a lógica de cálculo
        try {
            double diametro = Double.parseDouble(campoDiametro.getText()); // Converte texto do diâmetro para número
            int voltas = Integer.parseInt(campoVoltas.getText());         // Converte texto das voltas para número
            
            // ---------------------------------------------------------------------
            // Lógica das Fórmulas:
            // ---------------------------------------------------------------------
            
            double raio = diametro / 2.0; // Raio = Diâmetro / 2
            
            double comprimento = Math.PI * diametro; // Comprimento (C) = PI * Diâmetro
            
            double arameTotal = comprimento * voltas; // Arame Total (A) = C * Voltas
            
            // ---------------------------------------------------------------------
            
            labelResultadoRaio.setText(String.format("Raio (R): %.4f km", raio)); // Exibe o Raio formatado
            labelResultadoComprimento.setText(String.format("Comprimento (C): %.4f km", comprimento)); // Exibe o Comprimento
            labelResultadoArame.setText(String.format("Arame Total (A): %.4f km", arameTotal)); // Exibe o Arame Total
            
        } catch (NumberFormatException ex) { // Bloco de tratamento de erro
            JOptionPane.showMessageDialog(this, // Exibe uma mensagem de erro na tela
                "Erro: Insira apenas valores numéricos válidos (ex: 1.5 ou 4).", 
                "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) { // Método principal de execução
        SwingUtilities.invokeLater(() -> new CalculadoraFazendaUI()); // Inicia a interface gráfica
    }
}
