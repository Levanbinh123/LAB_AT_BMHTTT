package week_04;
import javax.swing.*; import java.security.*; import java.net.*;
public class frm_KetNoiSQL extends LabForm {

JTextField txt_server;
JTextField txt_port;
JTextField txt_database;
JTextField txt_user;
JPasswordField txt_password;
JButton btn_test;
JButton btn_history;
public frm_KetNoiSQL(){super("Kết nối MySQL");
txt_server=field("Server","127.0.0.1");
txt_port=field("Port","3306");
txt_database=field("Database","LAB4_DHSocket");
txt_user=field("User","lab4_user");
txt_password=new JPasswordField();row("Password",txt_password);
btn_test=button("Test Connection",()->{ try { 
 int port = Integer.parseInt(txt_port.getText().trim()); 
 DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),  txt_user.getText().trim(), txt_password.getPassword()); 
 lbl_status.setText("<html>" + DbConfig.test() + "</html>"); 
 } catch (Exception ex) { 
 DbConfig.clear(); 
 lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");  JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Không kết nối được MySQL", JOptionPane.ERROR_MESSAGE); 
 }});
btn_history=button("Xem lịch sử",()->{ new frm_LichSu().setVisible(true);});

finish();}

public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_KetNoiSQL().setVisible(true));}
}