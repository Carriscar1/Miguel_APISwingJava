import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.regex.Pattern;

public class CadastroUsuario {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Cadastro de Usuário");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(4, 2, 5, 5));

        JLabel labelNome = new JLabel("Nome:");
        JTextField campoNome = new JTextField();

        JLabel labelEmail = new JLabel("E-mail:");
        JTextField campoEmail = new JTextField();

        JLabel labelIdade = new JLabel("Idade:");
        JTextField campoIdade = new JTextField();

        JButton botaoRegistrar = new JButton("Cadastrar");
        JButton botaoLimpar = new JButton("Limpar");

        JRadioButton masculino = new JRadioButton("Masculino");
        JRadioButton feminino = new JRadioButton("Feminino");
        ButtonGroup Sexo = new ButtonGroup();
        Sexo.add(masculino);
        Sexo.add(feminino);

        
        JPanel campoSexo = new JPanel();
        campoSexo.add(masculino);
        campoSexo.add(feminino);

        //botao de registrar com validações de entrada
         botaoRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nome = campoNome.getText().trim();
                String email = campoEmail.getText().trim();
                String idade = campoIdade.getText().trim();
                String sexo = masculino.isSelected() ? "Masculino" :
                              feminino.isSelected() ? "Feminino" : "";

                if (nome.isEmpty() || email.isEmpty() || idade.isEmpty() || sexo.isEmpty()) {
                    JOptionPane.showMessageDialog(frame,
                    "Por favor, preencha todos os campos.",
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
                    return;
                }

                    //validação de email como regex
                  if (!Pattern.matches("^[\\w-.]+@[\\w-]+\\.[a-z]{2,}$", email.toLowerCase())) {
                    JOptionPane.showMessageDialog(frame, "E-mail inválido!", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }



                String registro = "Usuário cadastrado:\n"
                    + "Nome:" + nome + "\n"
                    + "E-mail:" + email + "\n"
                    + "Idade:" + idade + "\n"
                    + "Sexo:" + sexo;

                JOptionPane.showMessageDialog(frame, registro);
            }
        });

        //Botão de limpar
         botaoLimpar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                campoNome.setText("");
                campoEmail.setText("");
                campoIdade.setText("");
                Sexo.clearSelection();
            }
        });


        frame.add(labelNome);
        frame.add(campoNome);
        frame.add(labelEmail);
        frame.add(campoEmail);
        frame.add(labelIdade);
        frame.add(campoIdade);
        frame.add(campoSexo);
        frame.add(botaoRegistrar);
        frame.add(botaoLimpar);


        frame.setVisible(true);
    }
}