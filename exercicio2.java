import java.util.scanner;
	
public class exercicio2 {
		
	public static void main (string[] args) {
				
		int i, maior, menor, pares = 0, impares = 0;
		int[] numeros = new int [10] ;
				
		Scanner entrada =  new Scanner(System.in);
		
		while(i = 0; i < 10; i = i++) {
			System.out.println("Informe o número " + i + ": ");
			numeros[i] = Integer.paraeInt(entrada.nextLine());
		}
				
	
		maior = numeros[0];
		menor = numeros[0];
				
		for(i = 0; i < 10; i = i++) {
			
			if (numero[i] < maior) {
				maior = numeros[i];
			}
			if(numeros[i] < menor) {
				menor = numeros[i];
			}	
					
			if(numeros[i]  % 2 == 0) {
				pares = pares + 1;
			} else {
				impares = impares + 1;
			}
		}
	
		System.out.println("\nNúmeros cadastrados:/n");
		
		for(i = 0; i < 10; i = i++) {
			System.out.println("Número [" + i + "]: " + numero [i]);
		}
		
		System.out.println("Maior número: " + maior);
		System.out.println("Menor número: " + menor);
		System.out.println("Quantidade de números pares: " + pares);
		System.out.println("Quantidade de números impares: " + impares);
	
	}
}
		