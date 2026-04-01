

//Classe mãe abstrata


public abstract class Moeda {
	
		protected double valor;

	//Construtor
		public Moeda (double valor) {
			this.valor = valor;
		}
	
//Método para mostrar informações da moeda
	public abstract void info();
	
	
	
	public abstract double converter ();
	
	public abstract String getTipo();
	
	public double getValor() {
		return valor;
	}
	
	public void setValor (double valor) {
		this.valor = valor;
	
}

	}
	
	
