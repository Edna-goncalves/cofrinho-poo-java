
	
	public class Euro extends Moeda {

	public Euro  (double valor ) {
		super(valor);
}

	@Override
	public void info() {
		System.out.println("Euro: "+ valor);
	}
	
	//Conversão Real
	@Override
	public double converter() {
		return valor * 6.0;
	}
	
	@Override
	public String getTipo() {
	    return "euro";
	}
}
	
	