package br.com.hpinheiro.exemplos;

public class PessoaFisica extends Pessoa {
	String cpf;
    String dataNascimento;

    public PessoaFisica(String nome, String endereco, String cpf, String dataNascimento) {
        super(nome, endereco);
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }
}
