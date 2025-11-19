package br.edu.ufcg.computacao.p2lp2.coisa;

import java.util.Arrays;

public class Disciplina {
	private String disciplina;
	private int horasDeEstudo;
	private double[] notas = {0,0,0,0};
	
	/**
	 * Construtor que inicializa a disciplina com seu nome.
	 * As horas de estudo são inicializadas em 0 e as notas em 0.0.
	 *
	 * @param disciplina O nome da disciplina.
	 */
	public Disciplina(String disciplina) {
		this.disciplina = disciplina;
	}
	/**
	 * Adiciona uma quantidade de horas de estudo ao total acumulado na disciplina.
	 *
	 * @param horas O número de horas a ser adicionado ao registro.
	 */
	public void cadastraHoras(int horas) {
		this.horasDeEstudo += horas;
	}
	/**
	 * Cadastra o valor de uma nota específica na disciplina.
	 * As notas são indexadas de 1 a 4 (onde 1 corresponde à posição 0 no array).
	 *
	 * @param nota O número da nota a ser cadastrada (1, 2, 3 ou 4).
	 * @param valorNota O valor numérico da nota.
	 */
	public void cadastraNota(int nota, double valorNota) {
		this.notas[nota - 1] = valorNota;
	}
	private double media() {
		int soma = 0;
		for(double nota : this.notas) {
			soma += nota;
		}
		return soma / this.notas.length;
	}
	/**
	 * Verifica se o aluno foi aprovado na disciplina.
	 * A aprovação é definida se a média das notas ({@link #media()}) for maior ou igual a 7.0.
	 *
	 * @return true se a média for maior ou igual a 7.0, false caso contrário.
	 */
	public boolean aprovado() {
		return this.media() >= 7;
	}
	@Override
	/**
	 * Retorna a representação em String do estado da disciplina.
	 * O formato é: "[Nome da Disciplina] [Horas de Estudo] [Média] [Notas]".
	 *
	 * @return Uma String formatada com o nome da disciplina, horas de estudo, a média e o array de notas.
	 */
	public String toString() {
		return this.disciplina + " " + this.horasDeEstudo + " " + this.media() + " " + Arrays.toString(this.notas);
	}
}
