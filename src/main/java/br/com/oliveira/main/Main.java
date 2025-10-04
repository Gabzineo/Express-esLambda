package br.com.oliveira.main;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static List<String> filtrarMulheres(List<String> pessoas) {
        return pessoas.stream()
                .filter(p -> p.toLowerCase().contains("feminino"))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> pessoas = new ArrayList<>();

        System.out.println("Digite a lista de pessoas no formato Nome-Sexo (ex: Ana-Feminino).");
        System.out.println("Digite 'sair' para encerrar:");

        while (true) {
            String entrada = scanner.nextLine().trim();
            if (entrada.equalsIgnoreCase("sair")) {
                break;
            }
            pessoas.add(entrada);
        }

        List<String> mulheres = filtrarMulheres(pessoas);

        System.out.println("\nLista original:");
        pessoas.forEach(System.out::println);

        System.out.println("\nSomente mulheres:");
        mulheres.forEach(System.out::println);
    }
}
