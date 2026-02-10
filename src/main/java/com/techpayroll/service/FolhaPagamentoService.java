package com.techpayroll.service;

import com.techpayroll.model.Funcionario;
import java.util.List;

// Essa classe é especialista em regras de pagamento.
// A Main não precisa saber COMO calcula, ela só pede pra essa classe fazer.
public class FolhaPagamentoService {

    // Método que recebe uma lista de qualquer tipo de funcionário
    public double calcularTotalFolha(List<Funcionario> funcionarios) {
        double total = 0;

        System.out.println("--- INICIANDO PROCESSAMENTO DA FOLHA ---");

        for (Funcionario f : funcionarios) {
            double salario = f.calcularSalario();
            System.out.println("Processando: " + f.getNome() + " | Salário: R$ " + salario);
            total += salario;
        }

        System.out.println("--- FIM DO PROCESSAMENTO ---");
        return total;
    }
}
