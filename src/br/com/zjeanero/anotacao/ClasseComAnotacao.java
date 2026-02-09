package br.com.zjeanero.anotacao;

@IPrimeiraAnotacao(value = "Jean", bairros = "teste", numeroCasa = 10)
public class ClasseComAnotacao {

    @IPrimeiraAnotacao(value = "Secco", bairros = {"teste1", "teste1"}, numeroCasa = 20, valores = 100d)
    private String nome;

    @IPrimeiraAnotacao(value = "Secco", bairros = {"teste1", "teste1"}, numeroCasa = 20, valores = 100d)
    public ClasseComAnotacao() {

    }
}
