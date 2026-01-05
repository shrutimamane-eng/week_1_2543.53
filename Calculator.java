import java.awt.*;
import java.awt.event.*;

public class Calculator extends Frame implements ActionListener {

    TextField t1, t2, t3;
    Button add, sub, mul, div;

    Calculator() {
        setLayout(new GridLayout(5, 2, 10, 10));

        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();
        t3.setEditable(false);

        add = new Button("Add");
        sub = new Button("Subtract");
        mul = new Button("Multiply");
        div = new Button("Divide");

        add(new Label("First Number:"));
        add(t1);
        add(new Label("Second Number:"));
        add(t2);
        add(new Label("Result:"));
        add(t3);

        add(add);
        add(sub);
        add(mul);
        add(div);
        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        setTitle("AWT Calculator");
        setSize(300, 250);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {
        try {
            int a = Integer.parseInt(t1.getText());
            int b = Integer.parseInt(t2.getText());
            int result = 0;

            if (e.getSource() == add) {
                result = a + b;
            } else if (e.getSource() == sub) {
                result = a - b;
            } else if (e.getSource() == mul) {
                result = a * b;
            } else if (e.getSource() == div) {
                if (b == 0) {
                    t3.setText("Error: Divide by zero");
                    return;
                }
                result = a / b;
            }

            t3.setText(String.valueOf(result));

        } catch (NumberFormatException ex) {
            t3.setText("Invalid input");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}