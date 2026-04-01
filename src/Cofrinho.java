
		import java.util.ArrayList;

//Ele guarda várias moedas

public class Cofrinho {
	
	private ArrayList<Moeda> moedas = new ArrayList<>();
	
	//Adicionar moedas
	
	public void adicionar(Moeda moeda) {
		moedas.add(moeda);
	}
	
	// Remover moedas
	
	public void remover(String tipo, double valor) {
		
		for (int i=0; i <moedas.size(); i++) {
			
			Moeda m = moedas.get(i);
			
		
			if (m.getTipo().equalsIgnoreCase(tipo) && 
				Math.abs(m.getValor() - valor) < 0.0001) {
					
					moedas.remove(i);
				
				System.out.println("Moeda Removida");
			return;
					}
		}
		
	}
	
	
			
			//Listar todas as moedas
			public void listarMoedas() {
				
				if (moedas.isEmpty()) {
					System.out.println("Cofrinho vazio.");
				}
				
				for (Moeda m : moedas) {
					m.info();
				}
			}
			
			
			//Calcular total convertido para Real
			public void calcularTotal() {
				
				double total = 0;
				
				for (Moeda m : moedas) {
					total += m.converter();
				}
				
				System.out.println("Total em Real: " + total);
			}
		}


