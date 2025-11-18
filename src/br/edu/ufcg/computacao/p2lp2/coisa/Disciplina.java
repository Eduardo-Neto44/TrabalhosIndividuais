package br.edu.ufcg.computacao.p2lp2.coisa;

import java.util.Arrays;

public class Disciplina {
	private String disciplina;
	private int horasDeEstudo;
	private double[] notas = {0,0,0,0};
	
	public Disciplina(String disciplina) {
		this.disciplina = disciplina;
	}
	public void cadastraHoras(int horas) {
		this.horasDeEstudo += horas;
	}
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
	public boolean aprovado() {
		return this.media() >= 7;
	}
	@Override
	public String toString() {
		return this.disciplina + " " + this.horasDeEstudo + " " + this.media() + " " + Arrays.toString(this.notas);
	}
}
