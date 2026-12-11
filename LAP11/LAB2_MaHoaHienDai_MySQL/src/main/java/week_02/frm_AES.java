package week_02;
import javax.swing.*;
public class frm_AES extends LabForm {
 JTextArea txt_plaintext,txt_ciphertext; JTextField txt_key,txt_iv,txt_nonce,txt_username,txt_ticket; JPasswordField txt_password; String currentUser;
 public frm_AES(){super("AES Cipher");
txt_username=field("Username","sinhvien01"); txt_password=new JPasswordField(25);row("Password",txt_password);row("",btn("Kết nối MySQL",()->new frm_KetNoiSQL().setVisible(true)),btn("Register",this::register),btn("Login",this::login));txt_ticket=field("Ticket","");txt_ticket.setEditable(false);
txt_plaintext=area("Plaintext");txt_key=field("Key","");
txt_ciphertext=area("Ciphertext");row("",btn("Encrypt",this::encrypt),btn("Decrypt",this::decrypt),btn("Save File",this::save),btn("Open File",this::open));finish();}
void encrypt(){
 if (currentUser == null) { 
 JOptionPane.showMessageDialog(this, "Hãy Login trước khi dùng AES."); 
 return; 
 } 
 String plaintext = txt_plaintext.getText(); 
 if (plaintext.isEmpty()) { 
 JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");  return; 
 } 
 try { 
 String ciphertext = AESCipher.encrypt(plaintext, txt_key.getText()); 
 txt_ciphertext.setText(ciphertext); 
 lbl_status.setText("<html>Đã mã hóa AES. " + HistoryDao.tryInsert("AES", "ENCRYPT",  currentUser, 
 plaintext.length(), ciphertext.length()) + "</html>"); 
 } catch (IllegalArgumentException ex) { 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE); 
 } catch (Exception ex) { 
 JOptionPane.showMessageDialog(this, "Mã hóa thất bại:\n" + ex.getMessage(),  "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }
}
void decrypt(){
 if (currentUser == null) { 
 JOptionPane.showMessageDialog(this, "Hãy Login trước khi dùng AES."); 
 return; 
 } 
 String ciphertext = txt_ciphertext.getText(); 
 if (ciphertext.isEmpty()) { 
 JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");  return; 
 } 
 try { 
 String plaintext = AESCipher.decrypt(ciphertext, txt_key.getText()); 
 txt_plaintext.setText(plaintext); 
 lbl_status.setText("<html>Đã giải mã AES. " + HistoryDao.tryInsert("AES", "DECRYPT",  currentUser, 
 ciphertext.length(), plaintext.length()) + "</html>"); 
 } catch (IllegalArgumentException ex) { 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE); 
 } catch (Exception ex) { 
 JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai Key hoặc bản mã bị sửa.\n" +  ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }
}
void save(){
 String path = FileTextIO.saveText(this, txt_ciphertext, "aes_ciphertext.txt");  if (path != null) { 
 lbl_status.setText("Đã lưu tệp: " + path); 
 }
}
void open(){
 String path = FileTextIO.openText(this, txt_ciphertext); 
 if (path != null) { 
 lbl_status.setText("Đã mở tệp: " + path); 
 }
}
void register(){
 try { 
 String user = txt_username.getText().trim(); 
 UserDao.register(user, txt_password.getPassword()); 
 HistoryDao.tryInsert("AES", "REGISTER", user, 0, 0); 
 lbl_status.setText("Register thành công: " + user + ". Bấm Login để đăng nhập.");  } catch (IllegalArgumentException ex) { 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE); 
 } catch (java.sql.SQLException ex) { 
 JOptionPane.showMessageDialog(this, "Lỗi MySQL: " + ex.getMessage(),  "Lỗi MySQL", JOptionPane.ERROR_MESSAGE); 
 }
}
void login(){
 try { 
 String user = txt_username.getText().trim(); 
 if (UserDao.login(user, txt_password.getPassword())) { 
 currentUser = user; 
 txt_ticket.setText(UserDao.newTicket()); 
 HistoryDao.tryInsert("AES", "LOGIN", user, 0, 0); 
 lbl_status.setText("Login thành công: " + user + ". Có thể dùng Encrypt/Decrypt.");  } else { 
 currentUser = null; 
 txt_ticket.setText(""); 
 JOptionPane.showMessageDialog(this, "Sai username hoặc mật khẩu.",  "Login thất bại", JOptionPane.ERROR_MESSAGE); 
 } 
 } catch (java.sql.SQLException ex) { 
 JOptionPane.showMessageDialog(this, "Lỗi MySQL: " + ex.getMessage(),  "Lỗi MySQL", JOptionPane.ERROR_MESSAGE); 
 }
}
public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_AES().setVisible(true));}
}