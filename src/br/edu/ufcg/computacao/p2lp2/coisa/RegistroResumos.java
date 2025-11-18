package br.edu.ufcg.computacao.p2lp2.coisa;

public class RegistroResumos {
	private String[] temas;
	private String[] conteudos;
	private int numeroDeResumos;
	private int posicao;
	
	public RegistroResumos(int numeroDeResumos) {
		this.numeroDeResumos = numeroDeResumos;
		this.temas = new String[numeroDeResumos];
		this.conteudos = new String[numeroDeResumos];
		this.posicao = 0;
	}
	public boolean temResumo(String tema) {
		for(String i : this.temas) {
			if (i == null) {
				break;
			} 
			if (i.equals(tema)) {
				return true;
			}
		} 
		return false;
	}
	
	public int conta() {
		int contador = 0;
		for(String i : this.temas) {
			if (i == null) {
				break;
			}
			contador ++;
		}
		return contador;
	}
	
	public void adiciona(String tema, String conteudo) {
		if (this.conta() <= numeroDeResumos) {
			this.temas[posicao] = tema;
			this.conteudos[posicao] = conteudo;
			posicao ++;
		}
	}
	public String[] pegaResumos() {
		String[] resumos = new String[numeroDeResumos];
		for (int i = 0 ; i < this.conta(); i++) {
			String resumo = this.temas[i] + ": " + this.conteudos[i];
			resumos[i] = resumo;
		} 
		return resumos;
	} 
	public String imprimeResumos() {
		String saida = "- " + this.conta() + " resumo(s) cadastrado(s)\n";
		saida += "- ";
		for(int i = 0; i < this.conta(); i++) {
			saida += temas[i];
			if(i < this.conta() - 1) {
				saida += " | ";
				
			}
		}
		return saida;
	}
}
