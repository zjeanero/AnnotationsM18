package br.com.zjeanero.exercicio;


import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface TabelaNome {
    
    public String nome = "TABELA";

    String value();


}
