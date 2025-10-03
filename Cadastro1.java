import javax.swing.*;

public class Cadastro1{
    public static void main(String[] args) {

        // Criar a janela principal
        JFrame janela = new JFrame("Cadastro");
        janela.setSize(400, 400);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLayout(null); // posição manual

        // --- Nome ---
        JLabel labelNome = new JLabel("Nome:");
        labelNome.setBounds(20, 20, 80, 25);
        janela.add(labelNome);

        JTextField campoNome = new JTextField();
        campoNome.setBounds(100, 20, 250, 25);
        janela.add(campoNome);

        // --- Time ---
        JLabel labelTime = new JLabel("Time:");
        labelTime.setBounds(20, 60, 80, 25);
        janela.add(labelTime);

        String[] times = {"São Paulo", "Corinthians", "Palmeiras", "BOTAFOGO MLHR TIME", "Flamengo", "Vasco", "Fluminense"};
        JComboBox<String> comboTime = new JComboBox<>(times);
        comboTime.setBounds(100, 60, 150, 25);
        janela.add(comboTime);

        // --- Sexo ---
        JLabel labelSexo = new JLabel("Sexo:");
        labelSexo.setBounds(20, 100, 80, 25);
        janela.add(labelSexo);

        JRadioButton radioFeminino = new JRadioButton("Feminino");
        radioFeminino.setBounds(100, 100, 100, 25);
        janela.add(radioFeminino);

        JRadioButton radioMasculino = new JRadioButton("Masculino");
        radioMasculino.setBounds(200, 100, 100, 25);
        radioMasculino.setSelected(true);
        janela.add(radioMasculino);

        ButtonGroup grupoSexo = new ButtonGroup();
        grupoSexo.add(radioFeminino);
        grupoSexo.add(radioMasculino);

        // --- Prática ---
        JLabel labelPratica = new JLabel("Prática:");
        labelPratica.setBounds(20, 140, 80, 25);
        janela.add(labelPratica);

        JCheckBox checkEsporte = new JCheckBox("Esporte");
        checkEsporte.setBounds(100, 140, 100, 25);
        checkEsporte.setSelected(true);
        janela.add(checkEsporte);

        JCheckBox checkArte = new JCheckBox("Arte");
        checkArte.setBounds(200, 140, 100, 25);
        janela.add(checkArte);

        // --- Endereço ---
        JLabel labelEndereco = new JLabel("Endereço:");
        labelEndereco.setBounds(20, 180, 80, 25);
        janela.add(labelEndereco);

        JTextArea areaEndereco = new JTextArea();
        JScrollPane scrollEndereco = new JScrollPane(areaEndereco);
        scrollEndereco.setBounds(100, 180, 250, 60);
        janela.add(scrollEndereco);

        // --- Botões ---
        JButton botaoGravar = new JButton("Gravar");
        botaoGravar.setBounds(20, 260, 100, 30);
        janela.add(botaoGravar);

        JButton botaoLimpar = new JButton("Limpar");
        botaoLimpar.setBounds(140, 260, 100, 30);
        janela.add(botaoLimpar);

        JButton botaoSair = new JButton("Sair");
        botaoSair.setBounds(260, 260, 100, 30);
        janela.add(botaoSair);

        // --- Eventos ---
        botaoGravar.addActionListener(e -> {
            String nome = campoNome.getText();
            String time = (String) comboTime.getSelectedItem();
            String sexo = radioFeminino.isSelected() ? "Feminino" : "Masculino";
            String pratica = "";
            if(checkEsporte.isSelected()) pratica += "Esporte ";
            if(checkArte.isSelected()) pratica += "Arte ";
            String endereco = areaEndereco.getText();

            JOptionPane.showMessageDialog(janela,
                "Nome: " + nome +
                "\nTime: " + time +
                "\nSexo: " + sexo +
                "\nPrática: " + pratica +
                "\nEndereço: " + endereco,
                "Dados Gravados",
                JOptionPane.INFORMATION_MESSAGE);
        });

        botaoLimpar.addActionListener(e -> {
            campoNome.setText("");
            comboTime.setSelectedIndex(0);
            radioMasculino.setSelected(true);
            checkEsporte.setSelected(true);
            checkArte.setSelected(false);
            areaEndereco.setText("");
        });

        botaoSair.addActionListener(e -> System.exit(0));

        // Mostrar a janela
        janela.setVisible(true);
    }
}
