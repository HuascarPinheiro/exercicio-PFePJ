package br.com.hpinheiro.exemplos;

public class PessoaJuridica extends Pessoa {
    String cnpj;
    String razaoSocial;

    public PessoaJuridica(String nome, String endereco, String cnpj, String razaoSocial) {
        super(nome, endereco);
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
    }
}
