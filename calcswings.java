import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class calc extends JFrame implements ActionListener
{
    JTextField dis;
    JButton b1, b2, b3, b4, b5, b6, b7, b8, b9, b0;
    JButton sum, sub, mul, div, del, eq;

    int n1 = 0, n2 = 0, result = 0;
    char op;

    calc()
    {
        setLayout(new BorderLayout());

        dis = new JTextField();

        b1 = new JButton("1");
        b2 = new JButton("2");
        b3 = new JButton("3");
        b4 = new JButton("4");
        b5 = new JButton("5");
        b6 = new JButton("6");
        b7 = new JButton("7");
        b8 = new JButton("8");
        b9 = new JButton("9");
        b0 = new JButton("0");

        sum = new JButton("+");
        sub = new JButton("-");
        mul = new JButton("*");
        div = new JButton("/");
        del = new JButton("Del");
        eq = new JButton("=");

        add(dis, BorderLayout.NORTH);

        Panel p = new Panel();
        p.setLayout(new GridLayout(4, 4, 5, 5));

        p.add(b1);
        p.add(b2);
        p.add(b3);
        p.add(sum);

        p.add(b4);
        p.add(b5);
        p.add(b6);
        p.add(sub);

        p.add(b7);
        p.add(b8);
        p.add(b9);
        p.add(mul);

        p.add(del);
        p.add(b0);
        p.add(eq);
        p.add(div);

        add(p, BorderLayout.CENTER);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        b0.addActionListener(this);

        sum.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        del.addActionListener(this);
        eq.addActionListener(this);

        setTitle("Calculator By SWING");
        setSize(350, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        String s = e.getActionCommand();

        if (s.matches("[0-9]"))
        {
            dis.setText(dis.getText() + s);
        }
        else if (s.equals("Del"))
        {
            String t = dis.getText();

            if (t.length() > 0)
            {
                dis.setText(t.substring(0, t.length() - 1));
            }
        }
        else if (s.equals("="))
        {
            if (dis.getText().equals(""))
                return;

            n2 = Integer.parseInt(dis.getText());

            switch (op)
            {
                case '+':
                    result = n1 + n2;
                    break;

                case '-':
                    result = n1 - n2;
                    break;

                case '*':
                    result = n1 * n2;
                    break;

                case '/':
                    if (n2 != 0)
                        result = n1 / n2;
                    else
                    {
                        dis.setText("Cannot Divide by 0");
                        return;
                    }
                    break;

                default:
                    dis.setText("Error");
                    return;
            }

            dis.setText("" + result);
        }
        else
        {
            if (dis.getText().equals(""))
                return;

            n1 = Integer.parseInt(dis.getText());
            op = s.charAt(0);
            dis.setText("");
        }
    }
}

public class calcswings
{
    public static void main(String[] args)
    {
        System.out.println("Program Started");
        new calc();
    }
}