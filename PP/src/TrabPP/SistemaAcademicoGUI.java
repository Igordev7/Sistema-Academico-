package TrabPP;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SistemaAcademicoGUI {
    private static List<Aluno> alunos = new ArrayList<>();
    private static List<Turma> turmas = new ArrayList<>();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Sistema Acadêmico");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);

        JTabbedPane abas = new JTabbedPane();

        JPanel painelAluno = new JPanel(new GridLayout(4, 2));
        JTextField nomeAluno = new JTextField();
        JTextField cpfAluno = new JTextField();
        JTextField matriculaAluno = new JTextField();
        JButton btnCadastrarAluno = new JButton("Cadastrar");

        painelAluno.add(new JLabel("Nome:"));
        painelAluno.add(nomeAluno);
        painelAluno.add(new JLabel("CPF:"));
        painelAluno.add(cpfAluno);
        painelAluno.add(new JLabel("Matrícula:"));
        painelAluno.add(matriculaAluno);
        painelAluno.add(new JLabel(""));
        painelAluno.add(btnCadastrarAluno);

        btnCadastrarAluno.addActionListener(e -> {
            Aluno a = new Aluno(nomeAluno.getText(), cpfAluno.getText(), matriculaAluno.getText());
            alunos.add(a);
            JOptionPane.showMessageDialog(frame, "Aluno cadastrado com sucesso!");
            nomeAluno.setText(""); cpfAluno.setText(""); matriculaAluno.setText("");
        });

        JPanel painelTurma = new JPanel(new GridLayout(12, 2));
        JTextField codigoTurma = new JTextField();
        JTextField[] nomesDisc = new JTextField[5];
        JTextField[] codigosDisc = new JTextField[5];

        for (int i = 0; i < 5; i++) {
            nomesDisc[i] = new JTextField();
            codigosDisc[i] = new JTextField();
        }

        JButton btnCriarTurma = new JButton("Criar Turma");

        painelTurma.add(new JLabel("Código da Turma:"));
        painelTurma.add(codigoTurma);
        for (int i = 0; i < 5; i++) {
            painelTurma.add(new JLabel("Disciplina " + (i+1) + " - Nome:"));
            painelTurma.add(nomesDisc[i]);
            painelTurma.add(new JLabel("Disciplina " + (i+1) + " - Código:"));
            painelTurma.add(codigosDisc[i]);
        }
        painelTurma.add(new JLabel(""));
        painelTurma.add(btnCriarTurma);

        btnCriarTurma.addActionListener(e -> {
            Turma turma = new Turma(codigoTurma.getText());
            for (int i = 0; i < 5; i++) {
                turma.adicionarDisciplina(new Disciplina(nomesDisc[i].getText(), codigosDisc[i].getText()));
            }
            turmas.add(turma);
            JOptionPane.showMessageDialog(frame, "Turma criada!");
            codigoTurma.setText("");
            for (int i = 0; i < 5; i++) {
                nomesDisc[i].setText("");
                codigosDisc[i].setText("");
            }
        });

        JPanel painelMatricula = new JPanel(new GridLayout(3, 2));
        JComboBox<Aluno> comboAlunos = new JComboBox<>();
        JComboBox<Turma> comboTurmas = new JComboBox<>();
        JButton btnMatricular = new JButton("Matricular");

        painelMatricula.add(new JLabel("Selecionar Aluno:"));
        painelMatricula.add(comboAlunos);
        painelMatricula.add(new JLabel("Selecionar Turma:"));
        painelMatricula.add(comboTurmas);
        painelMatricula.add(new JLabel(""));
        painelMatricula.add(btnMatricular);

        btnMatricular.addActionListener(e -> {
            Aluno a = (Aluno) comboAlunos.getSelectedItem();
            Turma t = (Turma) comboTurmas.getSelectedItem();
            if (a != null && t != null) {
                t.matricularAluno(a);
                JOptionPane.showMessageDialog(frame, "Aluno matriculado na turma!");
            }
        });

        abas.addChangeListener(e -> {
            comboAlunos.removeAllItems();
            for (Aluno a : alunos) comboAlunos.addItem(a);

            comboTurmas.removeAllItems();
            for (Turma t : turmas) comboTurmas.addItem(t);
        });

        abas.addTab("Cadastrar Aluno", painelAluno);
        abas.addTab("Criar Turma", painelTurma);
        abas.addTab("Matricular Aluno", painelMatricula);

        frame.add(abas);
        frame.setVisible(true);
    }
}
