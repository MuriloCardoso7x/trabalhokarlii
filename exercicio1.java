import java.util.Scanner;

public class exer1 {
	public static void main(String[] args) {
		
		String disciplina;
		int qtd, i, aprovados, reprovados;
		double soma, media;
		Scanner entrada = new Scanner (System.in);
		double[] notas = new double [4];
		
		soma = 0;
		aprovados = 0;
		reprovados = 0;
		
		System.out.println("Informe a quantidade de alunos");
		qtd = entrada.nextInt();
		System.out.println("Digite a disciplina:");
		disciplina = entrada.nextLine();
		
		for (i = 0;i <= qtd; i = i + 1) {
			if (notas[i] >= 6) {
				aprovados = aprovados + 1;
			} else {
				reprovados = reprovados + 1;
			}
		}
		media = soma / qtd;
		
		for (i = 0; i <= qtd; i = i + 1) {
			System.out.println("Média do aluno[" + (i + 1) + "] :" + notas [i]);
		}
		System.out.println("Disciplina: " + disciplina);
		System.out.println("Média geral:" + media);
		System.out.println("Número de aprovados:" + aprovados);
		System.out.println("Número de reprovados:" + reprovados);
	}
}