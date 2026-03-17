public class TestaAcademico {

    public static void main(String[] args) {

        // Alunos independentes
        Aluno a1 = new Aluno(1, "Carlos", "2023001", "Computação");
        Aluno a2 = new Aluno(2, "Ana", "2023002", "Computação");

        // Disciplina
        Disciplina d = new Disciplina(1, "Programação Orientada a Objetos", "Prof. João");

        // AGREGAÇÃO
        d.matricularAluno(a1);
        d.matricularAluno(a2);

        // COMPOSIÇÃO (cria avaliação dentro da disciplina)
        d.criarAvaliacao(1, "Prova Semestral");

        // COMPOSIÇÃO ANINHADA (questões dentro da avaliação)
        Avaliacao prova = d.getAvaliacoes().get(0);

        prova.adicionarQuestao(1, "Explique o conceito de classe.", 3.0f);
        prova.adicionarQuestao(2, "O que é herança em POO?", 3.5f);
        prova.adicionarQuestao(3, "Explique polimorfismo.", 3.5f);

        // Impressão da árvore de objetos
        System.out.println(d);
    }
}