package ex1;

public class Main {
    public static void main(String[] args){
        Turma t = new Turma();


        Aluno l = new Aluno("Joao", "25", 10, 10);
        Aluno b = new Aluno("Joao", "28", 10, 10);
        Aluno c = new Aluno("Joao", "26", 10, 10);

        l.exibirInfo();
        b.exibirInfo();
        c.exibirInfo();


        t.adicionarAluno(l);
        t.adicionarAluno(b);
        t.adicionarAluno(c);


        Aluno alunoen = t.buscarPorMatricula("26");
        
            if(alunoen != null){
                System.out.println("\nEncontrado");
                alunoen.exibirInfo();
            } else{
                System.out.println("Não encontrado");
            }
        


    }
    
} 