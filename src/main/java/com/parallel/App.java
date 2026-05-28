package com.parallel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class App {

    public static void main(String[] args) {
        Random rand = new Random();
        List<Transacao> transacoes = new ArrayList<>();

        for (int i = 0; i < 1000; i++) {
            // Concatena "TXN-" com o contador
            String id = "TXN-" + i;

            // Gera um valor aleatório (entre 0 a 10000)
            //double valor = rand.nextDouble() * 10000.0;
            double valor = Math.round(rand.nextDouble() * 100.0) / 100.0;

            // multiplica o valor por 123 e soma o contador, Math.Round arredonda o valor
            long calculoBase = Math.round(valor * 123) + i;
            String cpfCliente = String.valueOf(calculoBase);

            // Se o valor aleatório for maior que 5000 o CPF passa a ter o prefixo de 000
            if (valor > 5000.0) {
                cpfCliente = "000" + calculoBase;
            }
            transacoes.add(new Transacao(id, valor, cpfCliente));
        }

        System.out.println("Total de transações criadas: " + transacoes.size());

        // =========================== Sequencial ===========================
        long inicio_tempo_sequencial = System.currentTimeMillis();

        // Filtra as transações
        (
            transacoes
                .stream()
                .filter(t -> ValidadorFraude.ehSuspeita(t))
                .collect(Collectors.toList())
        ).forEach(t -> {
            // Aqui printa, reaproveitei a sequência de funções
            System.out.println(
                "ID: " +
                    t.getId() +
                    " | Valor: R$ " +
                    t.getValor() +
                    " | CPF: " +
                    t.getCpfCliente()
            );
        });

        long final_tempo_sequencial = System.currentTimeMillis();
        final_tempo_sequencial = (final_tempo_sequencial -
            inicio_tempo_sequencial);
        System.out.println(
            "Tempo sequencial:" + final_tempo_sequencial + "ms\n"
        );

        // =========================== Paralelo ===========================

        long inicio_tempo_paralelo = System.currentTimeMillis();

        transacoes
            .parallelStream()
            .filter(t -> ValidadorFraude.ehSuspeita(t))
            .collect(Collectors.toList());

        long final_tempo_paralelo = System.currentTimeMillis();
        final_tempo_paralelo = (final_tempo_paralelo - inicio_tempo_paralelo);

        System.out.println("Tempo paralelo:" + final_tempo_paralelo + "ms\n");

        // Desafio extra (opcional)
        // Modificar uma lista externa não thread-safe dentro do forEach
    }
}
