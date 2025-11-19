package br.edu.ufcg.computacao.p2lp2.coisa;

public class RegistroTempoOnline {
	private String nomeDisciplina;
	private int tempoOnline;
	private int tempoEsperado;
	static final int HORAS_DE_ESTUDO = 120;
	
	/**
	 * Construtor que inicializa o registro de tempo online para uma disciplina.
	 * O tempo esperado é definido pelo valor padrão de {@link #HORAS_DE_ESTUDO}.
	 *
	 * @param nomeDisciplina O nome da disciplina para a qual o tempo será registrado.
	 */
	public RegistroTempoOnline(String nomeDisciplina){
		this.nomeDisciplina = nomeDisciplina;
		this.tempoOnline = 0;
		this.tempoEsperado = HORAS_DE_ESTUDO; 
	}
	/**
	 * Construtor que inicializa o registro de tempo online para uma disciplina com um tempo esperado específico.
	 *
	 * @param nomeDisciplina O nome da disciplina para a qual o tempo será registrado.
	 * @param tempoEsperado A meta de tempo online (em minutos) a ser alcançada.
	 */
	public RegistroTempoOnline(String nomeDisciplina, int tempoEsperado) {
		this.nomeDisciplina = nomeDisciplina;
		this.tempoOnline = 0;
		this.tempoEsperado = tempoEsperado;
	}
	/**
	 * Adiciona uma quantidade de tempo (em minutos) ao tempo online acumulado na disciplina.
	 *
	 * @param tempo A quantidade de tempo (em minutos) a ser adicionada.
	 */
	public void adicionaTempoOnline(int tempo) {
		this.tempoOnline += tempo;
	}
	/**
	 * Verifica se o tempo online acumulado ({@link #tempoOnline}) atingiu ou ultrapassou
	 * o tempo esperado ({@link #tempoEsperado}).
	 *
	 * @return true se o tempo online for maior ou igual ao tempo esperado, false caso contrário.
	 */
	public boolean atingiuMetaTempoOnline() {
		return this.tempoOnline >= this.tempoEsperado;
	}
	/**
	 * Retorna a representação em String do registro de tempo online.
	 * O formato é: "[nome da disciplina] [tempo online atual]/[tempo esperado]".
	 *
	 * @return Uma String formatada com o nome da disciplina e o progresso do tempo online.
	 */
	@Override
	public String toString() {
		return this.nomeDisciplina + " " + this.tempoOnline + "/" + this.tempoEsperado ;
	}
	
}

