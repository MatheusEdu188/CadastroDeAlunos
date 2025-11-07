package ex1;
public class Turma {
    private Aluno[] alunos;
    private int quantidade;


    public Turma(){
        alunos = new Aluno[5];
        quantidade = 0;
    }

    public void adicionarAluno(Aluno aluno){
        if(quantidade < alunos.length){
            alunos[quantidade] = aluno;
            quantidade++;
        } else{
            System.out.println("Sem espaço!");
        }
    }

    public void listarAlunos(){
        for(int i = 0; i < quantidade; i++){
            alunos[i].exibirInfo();
            System.out.println();
        }
    }

    public Aluno buscarPorMatricula(String matricula){
        for(int i = 0; i < quantidade; i++){
            if(alunos[i].getMatricula().equals(matricula)){
                return alunos[i];

            }
        }
        return null;


    }
}
