import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal {

	private static int numero;
	private static String nomeCliente;
	private static String agencia;
	private static double saldo;
	
	public static void main(String[] args) {
	
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		

		System.out.println("Por favor, digite o número da Agência!");
		agencia = sc.next();
		
		System.out.println("Por favor, digite o número Conta!");
		numero = sc.nextInt();
		
		System.out.println("Por favor, digite o nome do cliente! ");
		nomeCliente = sc.next();
		
		System.out.println("Por favor, digite o saldo!");
		saldo = sc.nextDouble();
		
		System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %s, conta %d e seu saldo %f já está disponível para saque", nomeCliente, agencia, numero, saldo);
		
	}

}
