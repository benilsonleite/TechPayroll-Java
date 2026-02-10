package com.techpayroll.model;

import java.text.NumberFormat;
import java.util.Locale;

public class FuncionarioCLT extends Funcionario {
    private double salarioBase;

    public FuncionarioCLT(String nome, int id, double salarioBase) {
        super(nome, id);
        this.salarioBase = salarioBase;
    }

    // (Mantenha o método calcularSalario e os métodos de imposto iguais, não precisa mexer neles)
    @Override
    public double calcularSalario() {
        return salarioBase - calcularINSS(salarioBase) - calcularVT(salarioBase) - calcularVR(salarioBase);
    }

    @Override
    public String imprimirHolerite() {
        double inss = calcularINSS(salarioBase);
        double vt = calcularVT(salarioBase);
        double vr = calcularVR(salarioBase);
        double liquido = calcularSalario();

        // Configura o formatador para Dinheiro Brasileiro (R$ 1.000,00)
        NumberFormat dinheiro = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        return String.format("""
                ==========================================
                HOLERITE - CLT
                ==========================================
                Nome: %s
                ID:   %04d
                ------------------------------------------
                (+) Salário Bruto:   %s
                (-) INSS:            %s
                (-) Vale Transporte: %s
                (-) Vale Refeição:   %s
                ------------------------------------------
                (=) SALÁRIO LÍQUIDO: %s
                ==========================================
                """,
                getNome(),
                getId(),
                dinheiro.format(salarioBase),
                dinheiro.format(inss),
                dinheiro.format(vt),
                dinheiro.format(vr),
                dinheiro.format(liquido));
    }

    // ... (Mantenha seus métodos de cálculo de impostos aqui embaixo) ...
    private double calcularINSS(double s) { return s * 0.10; } // Use sua lógica completa
    private double calcularVT(double s) { return Math.min(s * 0.06, 210.00); }
    private double calcularVR(double s) { return (s <= 2600) ? 90.00 : 120.00; }
}