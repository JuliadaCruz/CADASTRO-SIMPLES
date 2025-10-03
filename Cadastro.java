import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Cadastro {
    public static void main (String [] args){
        // Criando a janela
        JFrame janela = new JFrame("Cadastro de Clientes");
    janela .setSize(400, 300);
    janela .setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    janela.setLayout(null);

    JLabel labelNome = new JLabel("Nome:"); 
    labelNome.setBounds(50, 50, 100, 30);
    janela.add(labelNome);

    JTextField campoNome = new JTextField();
    campoNome.setBounds(150, 50, 200, 30);
    janela.add(campoNome);

    JButton botaoSalvar = new JButton("Salvar");
    botaoSalvar.setBounds(150, 100, 100, 30);
    janela.add(botaoSalvar);

    janela.setVisible(true);
}

}
