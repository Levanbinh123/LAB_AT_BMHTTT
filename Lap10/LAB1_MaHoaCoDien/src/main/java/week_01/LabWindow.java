package week_01;
import javax.swing.*;
import java.awt.*;
class LabWindow extends JFrame {
 JPanel body=new JPanel(); JLabel status=new JLabel("Sẵn sàng");
 LabWindow(String title){super(title);setDefaultCloseOperation(DISPOSE_ON_CLOSE);body.setLayout(new BoxLayout(body,BoxLayout.Y_AXIS));body.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));add(body); JLabel h=new JLabel(title);h.setFont(h.getFont().deriveFont(Font.BOLD,20));body.add(h);}
 void field(String label,JComponent c){body.add(new JLabel(label));body.add(c);}
 void area(String label,JTextArea a){a.setLineWrap(true);field(label,new JScrollPane(a));}
 void button(JPanel panel,String name,Runnable action){JButton b=new JButton(name);panel.add(b);b.addActionListener(e->{try{action.run();}catch(Exception ex){status.setText("Lỗi: "+ex.getMessage());JOptionPane.showMessageDialog(this,ex.getMessage());}});}
 JPanel buttons(){JPanel b=new JPanel(new FlowLayout(FlowLayout.LEFT));body.add(b);return b;}
 void finish(){body.add(status);pack();setLocationRelativeTo(null);}
}
