package week_04;
import javax.swing.*; import java.security.*; import java.net.*;
public class frm_socket_Client extends LabForm {
SocketProtocol.Channel channel;
JTextField txt_host;
JTextField txt_port;
JTextArea txt_message;
JTextArea txt_log;
JButton btn_connect;
JButton btn_send;
JButton btn_disconnect;
public frm_socket_Client(){super("TCP Socket Client - DH + AES-GCM");
txt_host=field("Server IP","127.0.0.1");
txt_port=field("Port","12345");
txt_message=area("Thông điệp",3);
txt_log=area("Nhật ký",8);
btn_connect=button("Connect",()->{ try { 
 String host = txt_host.getText().trim(); 
 int port = Integer.parseInt(txt_port.getText().trim()); 
 Socket socket = new Socket(host, port); 
 channel = SocketProtocol.client(socket); // bắt tay Diffie-Hellman
 txt_log.append("Đã kết nối " + host + ":" + port + " | vân tay khóa AES = " +  channel.keyFingerprint() + "\n"); 
 btn_connect.setEnabled(false); 
 btn_send.setEnabled(true); 
 btn_disconnect.setEnabled(true); 
 lbl_status.setText("Đã kết nối. " + HistoryDao.tryInsert("Client", "CONNECT " + host + ":" +  port, "SUCCESS")); 
 } catch (Exception ex) { 
 HistoryDao.tryInsert("Client", "CONNECT", "FAIL"); 
 JOptionPane.showMessageDialog(this, "Không kết nối được (Server đã Start chưa?): " +  ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_send=button("Send to Server",()->{ String message = txt_message.getText(); 
 if (message.isEmpty()) { 
 JOptionPane.showMessageDialog(this, "Hãy nhập thông điệp."); 
 return; 
 } 
 try { 
 String ciphertext = channel.send(message); 
 txt_log.append("Đã gửi ciphertext: " + ciphertext + "\n"); 
 lbl_status.setText("Đã gửi " + message.length() + " ký tự. " +  
HistoryDao.tryInsert("Client", "SEND", "SUCCESS")); 
 } catch (Exception ex) { 
 HistoryDao.tryInsert("Client", "SEND", "FAIL"); 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_disconnect=button("Disconnect",()->{ try { 
 channel.close(); 
 } catch (Exception ex) { 
 // bỏ qua lỗi khi đóng 
 } 
 channel = null; 
 txt_log.append("Đã ngắt kết nối.\n"); 
 btn_connect.setEnabled(true); 
 btn_send.setEnabled(false); 
 btn_disconnect.setEnabled(false); 
 lbl_status.setText("Đã ngắt kết nối. " + HistoryDao.tryInsert("Client", "DISCONNECT",  "SUCCESS"));});
btn_send.setEnabled(false);btn_disconnect.setEnabled(false);txt_log.setEditable(false);
finish();}
@Override public void dispose(){try{if(channel!=null)channel.close();}catch(Exception ignored){}super.dispose();}
public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_socket_Client().setVisible(true));}
}