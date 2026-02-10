package com.techpayroll.model;

import java.text.NumberFormat;
import java.util.Locale;

public class FuncionarioPJ extends Funcionario {
    private double valorHora;
    private int horas;

    public FuncionarioPJ(String nome, int id, double valorHora, int horas) {
        super(nome, id);
        this.valorHora = valorHora;
        this.horas = horas;
    }

    @Override
    public double calcularSalario() { return valorHora * horas; }

    @Override
    public String imprimirHolerite() {
        // Configura o formatador
        NumberFormat dinheiro = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        return String.format("""
                ==========================================
                FATURA - PJ
                ==========================================
                Prestador: %s
                ID:        %04d
                ------------------------------------------
                Valor Hora:        %s
                Horas Trabalhadas: %d
                ------------------------------------------
                (=) TOTAL A RECEBER: %s
                ==========================================
                """,
                getNome(),
                getId(),
                dinheiro.format(valorHora),
                horas,
                dinheiro.format(calcularSalario()));
    }
}