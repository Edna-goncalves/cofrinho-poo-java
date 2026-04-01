


	public class Real extends Moeda {

	public Real(double valor) {
		super(valor);
	}



//Mostra informações da moeda
	@Override
	public void info() {
		System.out.println("Real: " + valor);
	}
		
	//è real, por isso não precisa converter
	@Override
	public double converter() {
		return valor;
	}

	@Override
	public String getTipo() {
		return "real";
	}
}
	
	
	