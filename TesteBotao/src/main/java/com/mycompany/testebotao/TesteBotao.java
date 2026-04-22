
package com.mycompany.testebotao;

import javax.swing.*;
import java.awt.*;

public class TesteBotao extends JFrame {
    JButton botao;
    JButton botao2;
    JButton botao3;
    
    ImageIcon icone;
    
    public TesteBotao() {
        super("Exemplo com JButton");
        Container tela = getContentPane();
        setLayout(null);

        botao = new JButton ("Procurar");
        botao.setBounds(50, 20, 120, 30);

        
        icone = new ImageIcon("find.gif");
        botao2 = new JButton("Abrir", icone);
        botao2.setBounds(50, 70, 120, 30);
        
        botao3 = new JButton(icone);
        botao3.setBounds(50, 120, 120, 30);
        
        tela.add(botao);
        tela.add(botao2);
        tela.add(botao3);

        setSize(400, 250);
        setVisible(true);
        setLocationRelativeTo(null);
    }
        public static void main(String args[]) {
        TesteBotao app = new TesteBotao();
        app.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        }
}   
    