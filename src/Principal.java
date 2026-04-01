
import java.util.Scanner;


public class Principal {

	

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Cofrinho cofrinho = new Cofrinho();
		
		int opcao = 0;
		
		while (opcao !=5) {
			

			System.out.println("\n===== COFRINHO =====");
			System.out.println("1 - Adicionar moeda");
			System.out.println("2 - Remover moeda");
			System.out.println("3 - Listar moeda");
			System.out.println("4 - Calcular total em Real");
			System.out.println("5 - Sair");
		
			opcao = sc.nextInt();
			
			switch (opcao) {
			
			case 1:
				
				System.out.println("Escolha a  moeda");
				System.out.println("1 - Real");
				System.out.println("2 - Dolar");
				System.out.println("3 - Euro");
				
				int tipo = sc.nextInt();
				
				
				System.out.println("Digite o valor:");
				double valor = sc.nextDouble();
				
				
				if (tipo == 1) {
					cofrinho.adicionar(new Real(valor));
				}
				
				
				else if (tipo == 2) {
					cofrinho.adicionar(new Dolar(valor));
				}
				
				
				else if (tipo == 3) {
					cofrinho.adicionar(new Euro(valor));
				}
				
				else {
					System.out.println("Tipo inválido");
					
					
				}
				break;
				
				
			case 2: {
				
				System.out.println("Escolha a  moeda");
				System.out.println("1 - Real");
				System.out.println("2 - Dolar");
				System.out.println("3 - Euro");
			
				
				int tipoRemover = sc.nextInt();
				String moeda = "";
				
				if (tipoRemover == 1)  {
					moeda = "real"; 
				} 
				
				else if (tipoRemover == 2) {
					moeda = "dolar"; 
				
				}
				
				else if (tipoRemover == 3) {
					moeda = "euro";
				}
				
				 else {
				
					
					System.out.println("Tipo inválido:");
					
					break;
					
			}
			
					
					System.out.println("Digite o valor:");
					double valorRemover = sc.nextDouble();
					
					cofrinho.remover(moeda, valorRemover);
					
					break;
				}
				
					
				
				
				
			case 3:
				cofrinho.listarMoedas();
				break;
				
			case 4:
				cofrinho.calcularTotal();
				break;
				
			case 5:
				System.out.println("Encerrando.");
				break;
				
				default:
				System.out.println("Opção inválida.");
				
			}
		}
		
		sc.close();
	}

}

	
	
				
				
				
				
