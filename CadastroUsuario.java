import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CadastroUsuario {
    public static void main(String[] args) {
        // Criação do frame e suas configurações
        JFrame frame = new JFrame("Cadastro de Usuário");
        frame.setSize(800, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 50));

        // Estilizção dos labels
        UIManager.put("Label.font", new Font("Arial", Font.BOLD, 14));

        // Labels(rótulos) das informações do usuário
        JLabel labelNome = new JLabel("Nome:");
        JLabel labelEmail = new JLabel("Email:");
        JLabel labelIdade = new JLabel("Idade:");
        JLabel labelGenero = new JLabel("Gênero:");
        JLabel escolha = new JLabel("Escolha uma opção:");

        // Campos para inerção dos dados
        JTextField campoNome = new JTextField(25);
        JTextField campoEmail = new JTextField(30);
        JTextField campoIdade = new JTextField(2);

        // Estilização dos botões de seleção
        UIManager.put("RadioButton.font", new Font("Arial", Font.BOLD, 14));
        UIManager.put("RadioButton.background", new Color(255, 101, 158));

        // Escolha do gênero
        JRadioButton feminino = new JRadioButton("Feminino");
        JRadioButton masculino = new JRadioButton("Masculino");
        ButtonGroup genero = new ButtonGroup();
        genero.add(feminino);
        genero.add(masculino);

        // Estilização dos botões
        UIManager.put("Button.font", new Font("Arial", Font.PLAIN, 18));
        UIManager.put("Button.background", new Color(255, 101, 158));

        // Botões de Cadastro e Limpar
        JButton cadastro = new JButton("Cadastrar");
        JButton limpar = new JButton("Limpar");

        // Tamanhos dos botões
        cadastro.setSize(100, 40);
        limpar.setSize(100, 40);

        // Adicionando ação para o botão de cadastro
        cadastro.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = campoNome.getText();
                String email = campoEmail.getText();
                String idade = campoIdade.getText();

                // Verifica se algum gênero foi selecionado
                String generoSelecionado = feminino.isSelected() ? "Feminino"
                        : masculino.isSelected() ? "Masculino" : "Não selecionado";

                // Verificação dos campos preenchidos
                if (nome.isEmpty() || email.isEmpty() || idade.isEmpty()
                        || generoSelecionado.equals("Não selecionado")) {
                    JOptionPane.showMessageDialog(frame, "Por favor preencha todos os campos.", "Campo Vazio",
                            JOptionPane.ERROR_MESSAGE);
                    // É necessário o return para evitar que o código continue executando
                    return;
                }

                // Verificação de e-amil
                if (!email.contains("@") || !email.contains(".")) {
                    JOptionPane.showMessageDialog(frame, "Por favor, insira um email válido.", "Email Inválido",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Exibe os dados do usuário
                JOptionPane.showMessageDialog(frame, "Usuário cadastrado com sucesso!\n" +
                        "Nome: " + nome + "\n" +
                        "Email: " + email + "\n" +
                        "Idade: " + idade + "\n" +
                        "Gênero: " + generoSelecionado,
                        "Cadastro Realizado", JOptionPane.INFORMATION_MESSAGE);
            }

        });

        // Adicionando ação para o botão de limpar campos
        limpar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Limpa os campos de texto e desmarca os botões de gênero
                campoNome.setText("");
                campoEmail.setText("");
                campoIdade.setText("");
                genero.clearSelection();
                JOptionPane.showMessageDialog(frame, "Campos limpos com sucesso!");
            }
        });

        // Estilização do frame
        frame.getContentPane().setBackground(new Color(255, 166, 193));

        // Adicionando os componentes ao frame
        frame.add(labelNome);
        frame.add(campoNome);
        frame.add(labelEmail);
        frame.add(campoEmail);
        frame.add(labelIdade);
        frame.add(campoIdade);
        frame.add(labelGenero);
        frame.add(feminino);
        frame.add(masculino);
        frame.add(escolha);
        frame.add(cadastro);
        frame.add(limpar);

        // Tornando o frame visível
        frame.setVisible(true);
    }
}
