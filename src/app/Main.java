package app;

import enums.Banco;
import enums.TipoConta;
import model.ContaPoupanca;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("--- INICIALIZANDO TESTE DE SISTEMA BANCÁRIO ---\n");

        ContaPoupanca poupanca1 = new ContaPoupanca(
            "Carlos Eduardo", "1010-5", 1500.00, 
            TipoConta.POUPANCA, Banco.ITAUBANK, 0.006, 10
        );

        ContaPoupanca poupanca2 = new ContaPoupanca(
            "Ana Beatriz", "2020-9", 3200.00, 
            TipoConta.POUPANCA, Banco.NUBANKING, 0.0075, 15
        );

        System.out.println(">>> Operações na Conta de " + poupanca1.getTitular() + ":");
        poupanca1.depositar(500.00);      
        poupanca1.render(); 
        poupanca1.render(12);  
        poupanca1.exibirExtrato();
        System.out.println();

        // --- EXECUÇÃO DE MÉTODOS NO OBJETO 2 ---
        System.out.println(">>> Operações na Conta de " + poupanca2.getTitular() + ":");
        poupanca2.depositar(300.00);        
        poupanca2.render();                 
        poupanca2.render(6);                
        poupanca2.exibirExtrato();          
        System.out.println();

        System.out.println("--- RELATÓRIO COMPARATIVO DE ANÁLISE ---");
        if (poupanca1.getSaldo() > poupanca2.getSaldo()) {
            System.out.println("Resultado: " + poupanca1.getTitular() + " possui maior saldo acumulado.");
        } else if (poupanca2.getSaldo() > poupanca1.getSaldo()) {
            System.out.println("Resultado: " + poupanca2.getTitular() + " possui maior saldo acumulado.");
        } else {
            System.out.println("Resultado: Ambos os titulares possuem saldos equivalentes.");
        }

        if (poupanca1.getTaxaRendimento() > poupanca2.getTaxaRendimento()) {
            System.out.println("Melhor Taxa: O banco " + poupanca1.getBanco().getNomeExibicao() + " oferece melhor rendimento.");
        } else {
            System.out.println("Melhor Taxa: O banco " + poupanca2.getBanco().getNomeExibicao() + " oferece melhor rendimento.");
        }
        System.out.println("----------------------------------------");
    }
}