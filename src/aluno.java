import java.util.Scanner;

public class aluno extends pessoa{
private double nota;
private double nota2;
private double media;

    public double getNota2() {
        return nota2;
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println(nota);
        System.out.println(nota2);
    }

    public aluno(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite o nome do aluno: ");
        setNome(scan.nextLine());
        System.out.println("Digite a nota 1 do aluno: ");
        setNota(scan.nextDouble());
        System.out.println("Digite a nota 2 do aluno: ");
        setNota2(scan.nextDouble());
        scan.nextLine();
    }



    public double calculaMedia(){
        return (getNota() + getNota2() )/2;

    }

    public String resultado(){
        double media = calculaMedia();

        if (media >= 6){
            return "Aprovado!";
        } else{
            return "Reprovado!";
        }
    }

    @Override
    public String toString() {
        return "Aluno [Nome = " + getNome() +
                ", Nota 1 = " + getNota() +
                ", Nota 2 = " + getNota2() +
                ", Média = " + calculaMedia() +
                ", Situação = " + resultado() +
                "]";
    }
}
