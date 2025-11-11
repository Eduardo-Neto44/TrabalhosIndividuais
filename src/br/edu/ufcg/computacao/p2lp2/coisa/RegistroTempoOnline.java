package br.edu.ufcg.computacao.p2lp2.coisa;

public class RegistroTempoOnline {
	private String nomeDisciplina;
	private int tempoOnline;
	private int tempoEsperado;
	static final int HORAS_DE_ESTUDO = 120;
	
	public RegistroTempoOnline(String nomeDisciplina){
		this.nomeDisciplina = nomeDisciplina;
		this.tempoOnline = 0;
		this.tempoEsperado = HORAS_DE_ESTUDO; 
	}
	public RegistroTempoOnline(String nomeDisciplina, int tempoEsperado) {
		this.nomeDisciplina = nomeDisciplina;
		this.tempoOnline = 0;
		this.tempoEsperado = tempoEsperado;
	}
	public void adicionaTempoOnline(int tempo) {
		this.tempoOnline += tempo;
	}
	public boolean atingiuMetaTempoOnline() {
		return this.tempoOnline >= this.tempoEsperado;
	}
	@Override
	public String toString() {
		return this.nomeDisciplina + " " + this.tempoOnline + "/" + this.tempoEsperado ;
	}
	
}

