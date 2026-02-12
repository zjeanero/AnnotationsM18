package br.com.zjeanero.exercicio;

import java.lang.annotation.*;
import static br.com.zjeanero.exercicio.TabelaNome.nome;


@TabelaNome(value = nome)
    public class TabelaExercicio {

        public static void main(String[] args) {

            Class<TabelaExercicio> nomeClasse = TabelaExercicio.class;

            if (nomeClasse.isAnnotationPresent(TabelaNome.class)) {
                TabelaNome anotacao = nomeClasse.getAnnotation(TabelaNome.class);

                System.out.println("Nome da Classe: " + nomeClasse.getName() );
                System.out.println("Nome da Annotation: " + TabelaNome.class.getSimpleName() );
                System.out.println("Valor da Annotation (Value): " + anotacao.value());
            }
        }
    }


