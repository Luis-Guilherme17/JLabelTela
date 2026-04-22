
package com.mycompany.exemplojtextfield;

import javax.swing.*;
import java.awt.*;

public class ExemploJTextField extends JFrame {
    
    JLabel titulo, rotulo1, rotulo2, rotulo3, rotulo4, rotulo5, rotulo6, rotulo7;
    JTextField texto1, texto2, texto3, texto4, texto5, texto6, texto7;

    public ExemploJTextField() {
        
        super("Cadastro de Cliente");
        
        Container tela = getContentPane();
        tela.setLayout(null);
        
        titulo = new JLabel("Cadastro de Cliente");
        titulo.setForeground(Color.RED);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setBounds(120, 10, 200, 30);

        rotulo1 = new JLabel("Nome");
        rotulo2 = new JLabel("CPF");
        rotulo3 = new JLabel("RG");
        rotulo4 = new JLabel("Endereço");
        rotulo5 = new JLabel("Cidade");
        rotulo6 = new JLabel("Estado");
        rotulo7 = new JLabel("CEP:");

        texto1 = new JTextField(20);
        texto2 = new JTextField(20);
        texto3 = new JTextField(20);
        texto4 = new JTextField(20);
        texto5 = new JTextField(20);
        texto6 = new JTextField(20);
        texto7 = new JTextField(20);

        rotulo1.setBounds(50, 60, 80, 20);
        rotulo2.setBounds(50, 100, 80, 20);
        rotulo3.setBounds(50, 140, 80, 20);
        rotulo4.setBounds(50, 180, 80, 20);
        rotulo5.setBounds(50, 200, 80, 60);
        rotulo6.setBounds(50, 220, 80, 100);
        rotulo7.setBounds(50, 240, 80, 138);

        texto1.setBounds(50, 80, 200, 20);
        texto2.setBounds(50, 120, 100, 20);
        texto3.setBounds(50, 160, 85, 20);
        texto4.setBounds(50, 200, 200, 20);
        texto5.setBounds(50, 240, 180, 20);
        texto6.setBounds(50, 280, 150, 20);
        texto7.setBounds(50, 320, 80, 20);
        
        tela.add(titulo);

        tela.add(rotulo1);
        tela.add(rotulo2);
        tela.add(rotulo3);
        tela.add(rotulo4);
        tela.add(rotulo5);
        tela.add(rotulo6);
        tela.add(rotulo7);
        
        tela.add(texto1);
        tela.add(texto2);
        tela.add(texto3);
        tela.add(texto4);
        tela.add(texto5);
        tela.add(texto6);
        tela.add(texto7);

        setSize(400, 400);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public static void main(String args[]) {
        ExemploJTextField app = new ExemploJTextField();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}