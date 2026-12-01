import java.util.Scanner;

public class exer4 {
	public static void main(String[] args) {

		int funcionarios, quantidadeVendas, acimaMeta = 0, abaixoMeta = 0;
		double[][] vendas;
		double[] totais;
		double totalFuncionario, totalEmpresa = 0;
		Scanner entrada = new Scanner(System.in);

		System.out.println("Informe a quantidade de funcionarios: ");
		funcionarios = entrada.nextInt();

		vendas = new double[funcionarios][];
		totais = new double[funcionarios];

		for (int fila = 0; fila < funcionarios; fila++) {
			System.out.println("Informe a quantidade de vendas do funcionario " + (fila + 1) + ": ");
			quantidadeVendas = entrada.nextInt();

			vendas[fila] = new double[quantidadeVendas];
			totalFuncionario = 0;

			for (int coluna = 0; coluna < quantidadeVendas; coluna++) {
				System.out.println("Informe o valor da venda [" + fila + "][" + coluna + "]: R$");
				vendas[fila][coluna] = entrada.nextDouble();
				totalFuncionario = totalFuncionario + vendas[fila][coluna];
			}
			totais[fila] = totalFuncionario;
			totalEmpresa = totalEmpresa + totalFuncionario;

			if (totais[fila] >= 1000) {
				acimaMeta++;
			} else {
				abaixoMeta++;
			}

			System.out.println("Total vendido pelo funcionario " + (fila + 1) + ": R$" + totais[fila]);
		}

		System.out.println("=== Resultado da empresa ===");
		System.out.println("Total vendido pela empresa: R$" + totalEmpresa);
		System.out.println("Funcionarios com vendas >= R$ 1.000,00: " + acimaMeta);
		System.out.println("Funcionarios com vendas < R$ 1.000,00: " + abaixoMeta);

	}
}