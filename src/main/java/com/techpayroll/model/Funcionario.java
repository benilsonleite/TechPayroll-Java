package com.techpayroll.model;

public abstract class Funcionario {

    // ESTAS VARIÁVEIS SÃO OBRIGATÓRIAS (Se apagá-las, dá o erro que você viu)
    protected String nome;
    protected int id;

    // Construtor
    public Funcionario(String nome, int id) {
        this.nome = nome;
        this.id = id;
    }

    // Métodos Abstratos (Obriga os filhos a terem essas regras)
    public abstract double calcularSalario();
    public abstract String imprimirHolerite();

    // Getters (Para pegar os valores protegidos)
    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }
}