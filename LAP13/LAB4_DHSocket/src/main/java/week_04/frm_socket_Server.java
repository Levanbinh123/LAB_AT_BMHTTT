package week_04;
import javax.swing.*; import java.security.*; import java.net.*;
public class frm_socket_Server extends LabForm {
ServerWorker worker;
JTextField txt_port;
JTextArea txt_log;
JButton btn_start;
JButton btn_stop;
public frm_socket_Server(){super("TCP Socket Server - DH + AES-GCM");
txt_port=field("Port","12345");
txt_log=area("Nhật ký",14);
btn_start=button("Start",()->{ try { 
 int port = Integer.parseInt(txt_port.getText().trim()); 
 worker = new ServerWorker(port, this::log); 
 worker.start(); 
 btn_start.setEnabled(false); 
 btn_stop.setEnabled(true); 
 lbl_status.setText("Đang chạy ở cổng " + port + ". " + HistoryDao.tryInsert("Server", "START  " + port, "SUCCESS")); 
 } catch (Exception ex) { 
 JOptionPane.showMessageDialog(this, "Không mở được cổng: " + ex.getMessage(),  "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_stop=button("Stop",()->{ if (worker != null) { 
 worker.stop(); 
 } 
 btn_start.setEnabled(true); 
 btn_stop.setEnabled(false); 
 lbl_status.setText("Đã dừng server. " + HistoryDao.tryInsert("Server", "STOP", "SUCCESS"));});
btn_stop.setEnabled(false);txt_log.setEditable(false);
finish();}
/** Thêm một dòng vào ô nhật ký (an toàn khi gọi từ luồng nền). */ 
private void log(String line) { 
 SwingUtilities.invokeLater(() -> txt_log.append(line + "\n")); 
}
@Override public void dispose(){if(worker!=null)worker.stop();super.dispose();}
public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_socket_Server().setVisible(true));}
}