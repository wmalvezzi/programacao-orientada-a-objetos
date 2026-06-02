package exemplo_swing;

import javax.swing.*;

public class MinhaAplicacaoSwing extends JFrame {
    public MinhaAplicacaoSwing() {
        // Configurações da janela principal
        setTitle("Minha Aplicação Desktop");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Criando um painel e componentes
        JPanel panel = new JPanel();
        JButton botao = new JButton("Clique aqui");
        JLabel label = new JLabel("Bem-vindo à aplicação");

        // Adicionando ação ao botão
        botao.addActionListener(e -> JOptionPane.showMessageDialog(this, "Botão clicado!"));

        // Adicionando componentes ao painel
        panel.add(label);
        panel.add(botao);

        // Adicionando o painel à janela
        add(panel);
    }

    public static void main(String[] args) {
        // Executando a aplicação
        SwingUtilities.invokeLater(() -> {
            MinhaAplicacaoSwing app = new MinhaAplicacaoSwing();
            app.setVisible(true);
        });
    }
}

