
public class Dolar extends Moeda {

	public Dolar(double valor) {
		super(valor);

	}

	@Override
	public void info() {
		System.out.println("Dolar: " + valor);

	}

//Conversão para o Real

	@Override
	public double converter() {
	return valor * 5.0;

}


	@Override
	public String getTipo() {
	    return "dolar";

}
}

