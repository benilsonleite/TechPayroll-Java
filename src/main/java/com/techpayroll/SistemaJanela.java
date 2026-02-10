package com.techpayroll;

import com.techpayroll.model.Funcionario;
import com.techpayroll.model.FuncionarioCLT;
import com.techpayroll.model.FuncionarioPJ;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter; // Importante para detectar quando sai do campo
import java.awt.event.FocusEvent;
import java.text.NumberFormat;
import java.util.Locale;

public class SistemaJanela extends JFrame {

    private JTextField txtNome, txtId, txtValor, txtHoras;
    private JComboBox<String> comboTipo;
    private JTextArea areaResultado;
    // Formatador oficial do Brasil
    private NumberFormat formatoDinheiro = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    public SistemaJanela() {
        setTitle("Sistema TechPayroll Profissional");
        setSize(450, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- PAINEL DE FORMULÁRIO ---
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Nome do Funcionário:"));
        txtNome = new JTextField();
        formPanel.add(txtNome);

        formPanel.add(new JLabel("ID:"));
        txtId = new JTextField();
        adicionarFormatacaoId(txtId); // <--- Aplica a mágica do ID
        formPanel.add(txtId);

        formPanel.add(new JLabel("Tipo de Contrato:"));
        comboTipo = new JComboBox<>(new String[]{"CLT", "PJ"});
        formPanel.add(comboTipo);

        formPanel.add(new JLabel("Salário / Valor Hora:"));
        txtValor = new JTextField();
        adicionarFormatacaoMoeda(txtValor); // <--- Aplica a mágica do Dinheiro
        formPanel.add(txtValor);

        formPanel.add(new JLabel("Horas (Só PJ):"));
        txtHoras = new JTextField();
        // CORREÇÃO 1: Já nasce desativado, pois o padrão é CLT
        txtHoras.setEnabled(false);
        formPanel.add(txtHoras);

        JButton btnCalcular = new JButton("Gerar Holerite");
        formPanel.add(new JLabel(""));
        formPanel.add(btnCalcular);

        add(formPanel, BorderLayout.NORTH);

        // --- RESULTADO ---
        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaResultado.setBorder(BorderFactory.createTitledBorder("Resultado do Processamento"));
        add(new JScrollPane(areaResultado), BorderLayout.CENTER);

        // --- EVENTOS ---

        // Botão Calcular
        btnCalcular.addActionListener(e -> calcular());

        // Dropdown (Combobox) mudando
        comboTipo.addActionListener(e -> {
            String tipo = (String) comboTipo.getSelectedItem();
            boolean isPJ = tipo.equals("PJ");

            txtHoras.setEnabled(isPJ); // Ativa só se for PJ

            if (!isPJ) {
                txtHoras.setText(""); // Limpa se voltar para CLT
            }
        });
    }

    // --- MÉTODOS AUXILIARES DE FORMATAÇÃO ---

    // Transforma "5" em "0005" quando sai do campo
    private void adicionarFormatacaoId(JTextField campo) {
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                try {
                    String texto = campo.getText().trim();
                    if (!texto.isEmpty()) {
                        int valor = Integer.parseInt(texto);
                        campo.setText(String.format("%04d", valor));
                    }
                } catch (NumberFormatException ex) {
                    // Se digitar letra, não faz nada ou limpa
                }
            }
        });
    }

    // Transforma "3000" em "R$ 3.000,00" quando sai do campo
    private void adicionarFormatacaoMoeda(JTextField campo) {
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                try {
                    String texto = campo.getText();
                    if (!texto.isEmpty()) {
                        // Converte o texto para double (aceita 3000 ou 3000,00)
                        double valor = converterParaDouble(texto);
                        // Devolve formatado bonito
                        campo.setText(formatoDinheiro.format(valor));
                    }
                } catch (Exception ex) {
                    // Ignora erro
                }
            }

            // Quando clica para editar, tira o "R$" para facilitar a digitação
            @Override
            public void focusGained(FocusEvent e) {
                String texto = campo.getText();
                if (!texto.isEmpty()) {
                    // Remove R$ e pontos, mantém vírgula
                    String limpo = texto.replace("R$", "")
                            .replace(".", "")
                            .replace("\u00A0", "") // Remove espaço invisível
                            .trim();
                    campo.setText(limpo);
                }
            }
        });
    }

    // Método principal de cálculo
    private void calcular() {
        try {
            if (txtNome.getText().isEmpty() || txtId.getText().isEmpty() || txtValor.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha os campos obrigatórios!");
                return;
            }

            String nome = txtNome.getText();
            int id = Integer.parseInt(txtId.getText());
            String tipo = (String) comboTipo.getSelectedItem();

            // CORREÇÃO: Agora precisamos limpar o "R$" antes de calcular
            double valor = converterParaDouble(txtValor.getText());

            Funcionario func;

            if (tipo.equals("CLT")) {
                func = new FuncionarioCLT(nome, id, valor);
            } else {
                int horas = txtHoras.getText().isEmpty() ? 0 : Integer.parseInt(txtHoras.getText());
                func = new FuncionarioPJ(nome, id, valor, horas);
            }

            areaResultado.setText(func.imprimirHolerite());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verifique os valores digitados.");
        }
    }

    // Ajuda a limpar o texto "R$ 3.000,00" virar número double puro
    private double converterParaDouble(String valorTexto) {
        // Remove R$, pontos e espaços
        String limpo = valorTexto.replace("R$", "")
                .replace(".", "")
                .replace("\u00A0", "") // Remove espaços especiais
                .trim();
        // Troca vírgula por ponto (Java usa ponto para conta)
        limpo = limpo.replace(",", ".");

        return Double.parseDouble(limpo);
    }
}