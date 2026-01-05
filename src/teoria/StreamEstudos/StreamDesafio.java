package teoria.StreamEstudos;

import java.util.List;
import java.util.stream.Stream;

public class StreamDesafio {
    public static void main(String[] args) {
    //Desafio de filtrar e selecionar números pares usando streams
   /*     List<Integer> listaPar = List.of(3, 10, 15, 2, 8, 21, 30, 7);
        listaPar.stream()
                .filter(n -> n % 2 == 0)
                .forEach(System.out::println);
*/
    //Usando Streams, transforme cada número par em seu valor ao quadrado
        List<Integer> listaDobro = List.of(3, 10, 15, 2, 8, 21, 30, 7);
       int somaLista = listaDobro.stream()
               .mapToInt((a) -> a*a)
               .reduce(0, (a,b) -> a+b);

        System.out.println(somaLista);

    }



}
