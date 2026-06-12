package model;

import enums.Banco;
import enums.TipoConta;

public abstract class Conta {
    private String titular;
    private String numero;
    private double saldo;
    
    private TipoConta tipoConta;
    private Banco banco;

    public Conta(String titular, String numero, double saldo, TipoConta tipoConta, Banco banco) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = saldo;
        this.tipoConta = tipoConta;
        this.banco = banco;
    }

    public abstract void render();

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso.");
        }
    }

    public void exibirExtrato() {
        System.out.println("====== EXTRATO BANCÁRIO ======");
        System.out.println("Banco: [" + banco.getCodigo() + "] " + banco.getNomeExibicao());
        System.out.println("Titular: " + this.titular);
        System.out.println("Número da Conta: " + this.numero);
        System.out.println("Tipo: " + this.tipoConta);
        System.out.printf("Saldo Atual: R$ %.2f\n", this.saldo);
    }

    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public double getSaldo() { return saldo; }
    protected void setSaldo(double saldo) { this.saldo = saldo; }

    public TipoConta getTipoConta() { return tipoConta; }
    public Banco getBanco() { return banco; }
}