package ex1;
public class Aluno {
    private String nome;
    private String matricula;
    private double nota1;
    private double nota2;

    public Aluno(String nome, String matricula, double nota1, double nota2){
        this.nome = nome;
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
        
    }

    public String getMatricula(){
        return this.matricula;
    }

    public double calcularMedia(){
        double media = (this.nota1 + this.nota2) / 2;
        return media;

    }

    public String situacao(){
        if(calcularMedia() >= 7){
            return "Aprovado!!";
        } else{
            return "Reprovado!!";
        }
    }


    public void exibirInfo(){
        System.out.printf("Seu nome é %s\n Possui a matricula %s\n Suas notas são %.2f e %.2f\n com média %.2f\n e está %s. \n", this.nome, this.getMatricula(), this.nota1, this.nota2, calcularMedia(), situacao());
    }
}
