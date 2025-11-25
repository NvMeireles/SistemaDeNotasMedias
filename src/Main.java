import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /**
         * ler nome e notas de n alunos
         * calcular media e situação (aprovado/reprovado)
         * exibir listagem ordenada e estatisticas gerais (media da turma, maior e menor)
         * */

        // ADICIONAR NOMES / NOTAS
        Scanner scanner = new Scanner(System.in);
            ArrayList<aluno> listaluno = new ArrayList<>();
            for (int i = 0; i < 3; i++) {
            listaluno.add(new aluno());
        }

        // ORDENAR POR NOME
        Collections.sort(listaluno, (a, b) -> a.getNome().compareToIgnoreCase(b.getNome()));

        // EXIBIR LISTAGEM
        System.out.println("\n--- Lista de alunos ---");
        for (aluno a : listaluno) {
            System.out.println(a.getNome()
                    + " | Média: " + a.calculaMedia()
                    + " | Situação: " + a.resultado());
        }

        // ESTATÍSTICAS DA TURMA
        double soma = 0;
        double maior = Double.MIN_VALUE;
        double menor = Double.MAX_VALUE;

        for (aluno a : listaluno) {
            double m = a.calculaMedia();
            soma += m;

            if (m > maior) maior = m;
            if (m < menor) menor = m;
        }

        double mediaTurma = soma / listaluno.size();

        System.out.println("\n--- Estatísticas ---");
        System.out.println("Média da turma: " + mediaTurma);
        System.out.println("Maior média: " + maior);
        System.out.println("Menor média: " + menor);
    }

}
