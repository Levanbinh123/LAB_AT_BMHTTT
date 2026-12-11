package week_02;
import javax.swing.*; import java.awt.*;
public class LabForm extends JFrame {
 JPanel body=new JPanel(); JLabel lbl_status=new JLabel("Sẵn sàng");
 LabForm(String title){super(title);setDefaultCloseOperation(DISPOSE_ON_CLOSE);body.setLayout(new BoxLayout(body,BoxLayout.Y_AXIS));body.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));setContentPane(body);}
 void row(String label,JComponent... cs){JPanel p=new JPanel(new FlowLayout(FlowLayout.LEFT));p.add(new JLabel(label));for(var c:cs)p.add(c);body.add(p);}
 JTextField field(String label,String value){var f=new JTextField(value,35);row(label,f);return f;}
 JTextArea area(String label){var a=new JTextArea(4,52);a.setLineWrap(true);row(label,new JScrollPane(a));return a;}
 JButton btn(String name,Runnable r){var b=new JButton(name);b.addActionListener(e->{try{r.run();}catch(Exception ex){JOptionPane.showMessageDialog(this,ex.getMessage());}});return b;}
 void finish(){row("",lbl_status);pack();setLocationRelativeTo(null);}
}