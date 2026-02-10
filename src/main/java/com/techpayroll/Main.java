package com.techpayroll;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SistemaJanela().setVisible(true);
        });
    }
}