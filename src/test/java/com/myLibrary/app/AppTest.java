package com.myLibrary.app;

import javax.swing.*;
import java.awt.*;

public class AppTest {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Test - Library Management System");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 400);
            frame.setLocationRelativeTo(null);
            
            JLabel label = new JLabel("Library Management System is Working!", SwingConstants.CENTER);
            label.setFont(new Font("Arial", Font.BOLD, 20));
            
            frame.add(label);
            frame.setVisible(true);
            
            System.out.println("Application started successfully!");
        });
    }
}