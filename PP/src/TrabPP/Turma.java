package TrabPP;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String codigoTurma;
    private List<Disciplina> disciplinas;
    private List<Aluno> alunos;

    public Turma(String codigoTurma) {
        this.codigoTurma = codigoTurma;
        this.disciplinas = new ArrayList<>();
        this.alunos = new ArrayList<>();
    }

    public boolean adicionarDisciplina(Disciplina d) {
        if (disciplinas.size() < 5) {
            disciplinas.add(d);
            return true;
        } else {
            System.out.println("Limite de 5 disciplinas atingido.");
            return false;
        }
    }

    public void matricularAluno(Aluno a) {
        alunos.add(a);
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public List<Disciplina> getDisciplinas() {
        return disciplinas;
    }

    public String getCodigoTurma() {
        return codigoTurma;
    }

    @Override
    public String toString() {
        return "Turma " + codigoTurma;
    }
}
