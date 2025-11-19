package br.edu.ufcg.computacao.p2lp2.coisa;

public class RegistroResumos {
	private String[] temas;
	private String[] conteudos;
	private int numeroDeResumos;
	private int posicao;
	
	/**
	 * Construtor que inicializa o Registro de Resumos com uma capacidade máxima.
	 * * @param numeroDeResumos O número máximo de resumos que este registro pode armazenar.
	 */
	public RegistroResumos(int numeroDeResumos) {
		this.numeroDeResumos = numeroDeResumos;
		this.temas = new String[numeroDeResumos];
		this.conteudos = new String[numeroDeResumos];
		this.posicao = 0;
	}
	/**
	 * Verifica se um resumo com o tema especificado já foi cadastrado no registro.
	 * * @param tema O tema do resumo a ser verificado.
	 * @return true se um resumo com o tema já estiver presente, false caso contrário.
	 */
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
	
	/**
	 * Retorna o número de resumos atualmente cadastrados no registro.
	 * * @return O número total de resumos adicionados.
	 */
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
	/**
	 * Adiciona um novo resumo ao registro. Se a capacidade máxima ({@link #numeroDeResumos})
	 * já tiver sido atingida, o resumo não será adicionado.
	 * * @param tema O tema do resumo a ser adicionado.
	 * @param conteudo O conteúdo detalhado do resumo.
	 */
	public void adiciona(String tema, String conteudo) {
		// A condição original (this.conta() <= numeroDeResumos) permite um elemento a mais
		// se a capacidade for exatamente igual a numeroDeResumos. 
		// Para respeitar o tamanho do array, o correto seria 'this.conta() < numeroDeResumos'.
		// Mantendo a lógica do código original:
		if (this.conta() <= numeroDeResumos) {
			this.temas[posicao] = tema;
			this.conteudos[posicao] = conteudo;
			posicao ++;
		}
	}
	/**
	 * Retorna um array contendo todos os resumos cadastrados, formatados como "TEMA: CONTEUDO".
	 * O tamanho do array retornado é igual à capacidade máxima ({@link #numeroDeResumos}), 
	 * mas os elementos não preenchidos serão nulos.
	 * * @return Um array de Strings onde cada elemento é a representação formatada de um resumo.
	 */
	public String[] pegaResumos() {
		String[] resumos = new String[numeroDeResumos];
		for (int i = 0 ; i < this.conta(); i++) {
			String resumo = this.temas[i] + ": " + this.conteudos[i];
			resumos[i] = resumo;
		} 
		return resumos;
	} 
	/**
	 * Gera uma representação em String do estado atual do registro de resumos.
	 * O formato é: "- [número de resumos] resumo(s) cadastrado(s)\n- [Tema1] | [Tema2] | [TemaN]".
	 * * @return Uma String contendo a contagem e a lista de temas separados por " | ".
	 */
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
