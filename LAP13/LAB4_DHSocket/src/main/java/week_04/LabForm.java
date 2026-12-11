package week_04;
import javax.swing.*; import java.awt.*;
class LabForm extends JFrame {
 JPanel body=new JPanel(); JLabel lbl_status=new JLabel("Sẵn sàng");
 LabForm(String title){super(title);setDefaultCloseOperation(DISPOSE_ON_CLOSE);body.setLayout(new BoxLayout(body,BoxLayout.Y_AXIS));body.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));add(body);}
 void row(String name,JComponent c){JPanel p=new JPanel(new BorderLayout(8,4));p.add(new JLabel(name),BorderLayout.WEST);p.add(c);body.add(p);}
 JTextField field(String name,String value){JTextField f=new JTextField(value,36);row(name,f);return f;}
 JTextArea area(String name,int rows){JTextArea a=new JTextArea(rows,48);a.setLineWrap(true);row(name,new JScrollPane(a));return a;}
 JButton button(String name,Runnable r){JButton b=new JButton(name);b.addActionListener(e->r.run());body.add(b);return b;}
 void finish(){body.add(lbl_status);pack();setLocationRelativeTo(null);}
}