package model;

import enums.Banco;
import enums.TipoConta;


public class ContaPoupanca extends Conta { 
    
    private double taxaRendimento; 
    private int diaAniversario;

    public ContaPoupanca(String titular, String numero, double saldo, TipoConta tipoConta, Banco banco, 
                         double taxaRendimento, int diaAniversario) {
        super(titular, numero, saldo, tipoConta, banco); 
        this.taxaRendimento = taxaRendimento;
        this.diaAniversario = diaAniversario;
    }
    @Override
    public void render() {
        double rendimento = this.getSaldo() * this.taxaRendimento;
        this.setSaldo(this.getSaldo() + rendimento);
        System.out.printf("Rendimento mensal aplicado! Novo saldo: R$ %.2f\n", this.getSaldo());
    }
    public void render(int meses) {
        double saldoProjetado = this.getSaldo() * Math.pow((1 + this.taxaRendimento), meses);
        System.out.printf("Projeção de rendimento para %d meses: R$ %.2f\n", meses, saldoProjetado);
    }

    @Override
    public void exibirExtrato() {
        super.exibirExtrato(); 
        System.out.printf("Taxa de Rendimento: %.2f%%\n", (this.taxaRendimento * 100));
        System.out.println("Dia de Aniversário: " + this.diaAniversario);
        System.out.println("==============================");
    }

    public double getTaxaRendimento() { return taxaRendimento; }
    public int getDiaAniversario() { return diaAniversario; }
}