package br.edu.ufcg.computacao.p2lp2.coisa;

public class Descanso {
	private int horasDescanso;
	private int numeroSemana;
	static final int MIN_HORAS_DESCANSADO = 26;
	
	public Descanso(){
		this.horasDescanso = 0;
		this.numeroSemana = 0;
	}

	public int getHorasDescanso() {
		return horasDescanso;
	}

	public void defineHorasDescanso(int valor) {
		this.horasDescanso = valor;
	}

	public int getNumeroSemana() {
		return numeroSemana;
	}

	public void defineNumeroSemanas(int valor) {
		this.numeroSemana = valor;
	}
	public String getStatusGeral() {
		if(this.horasDescanso == 0 || this.numeroSemana == 0) {
			return "cansado";
		}
		int descansoSemanal = horasDescanso / numeroSemana;
		if(descansoSemanal >= MIN_HORAS_DESCANSADO) {
			return "descansado";
		}
		return "cansado";
	}
}
