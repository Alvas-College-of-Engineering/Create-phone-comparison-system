package com.phonecomparison;

import javax.swing.*;
import java.awt.*;

public class PhoneSwingUI {

    public static void main(String[] args) {

        PhoneStore store = new PhoneStore();

        JFrame frame =
                new JFrame("Phone Comparison System");

        frame.setSize(500, 400);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(5,2));

        JLabel l1 =
                new JLabel("Enter Phone 1:");

        JTextField t1 =
                new JTextField();

        JLabel l2 =
                new JLabel("Enter Phone 2:");

        JTextField t2 =
                new JTextField();

        JButton btn =
                new JButton("Compare");

        JTextArea result =
                new JTextArea();

        btn.addActionListener(e -> {

            Phone p1 =
                    store.findPhone(t1.getText());

            Phone p2 =
                    store.findPhone(t2.getText());

            String output = "";

            if (p1 != null) {

                output += p1.displayPhone()
                        + "\n\n";
            }
            else {

                output += "Phone 1 Not Found\n\n";
            }

            if (p2 != null) {

                output += p2.displayPhone();
            }
            else {

                output += "Phone 2 Not Found";
            }

            result.setText(output);
        });

        panel.add(l1);
        panel.add(t1);

        panel.add(l2);
        panel.add(t2);

        panel.add(btn);

        frame.add(panel, BorderLayout.NORTH);

        frame.add(result, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}