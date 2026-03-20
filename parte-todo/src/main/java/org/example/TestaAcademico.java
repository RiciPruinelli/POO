public class TestaAcademico {
    public static void main(String[] args) {
        // 1. Instanciando Alunos (Independentes)
        Aluno aluno1 = new Aluno(1, "Riciotti", "RA12345", "Análise de Sistemas");
        Aluno aluno2 = new Aluno(2, "Maria Silva", "RA67890", "Engenharia");

        // 2. Instanciando a Disciplina
        Disciplina poo = new Disciplina(101, "Programação Orientada a Objetos", "Daniel Facciolo Pires");

        // 3. Agregação: Vinculando alunos à disciplina
        poo.matricularAluno(aluno1);
        poo.matricularAluno(aluno2);

        // 4. Composição: Criando a avaliação dentro da disciplina
        poo.criarAvaliacao(1, "Prova Semestral");

        // 5. Composição Aninhada: Adicionando questões à avaliação criada
        // Buscamos a avaliação que acabamos de criar para inserir as questões nela
        Avaliacao provinha = poo.getAvaliacaoPorNome("Prova Semestral");
        if (provinha != null) {
            provinha.adicionarQuestao(1, "O que é polimorfismo?", 3.5f);
            provinha.adicionarQuestao(2, "Explique Composição.", 3.5f);
            provinha.adicionarQuestao(3, "Diferencie Agregação de Herança.", 3.0f);
        }

        // 6. Imprimindo o resultado final
        System.out.println(poo.toString());
    }
}