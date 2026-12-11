package week_02;
import javax.swing.*;
public class frm_DES extends LabForm {
 JTextArea txt_plaintext,txt_ciphertext; JTextField txt_key,txt_iv,txt_nonce,txt_username,txt_ticket; JPasswordField txt_password; String currentUser;
 public frm_DES(){super("DES Cipher");
txt_plaintext=area("Plaintext");txt_key=field("Key","12345678");
txt_ciphertext=area("Ciphertext");row("",btn("Encrypt",this::encrypt),btn("Decrypt",this::decrypt),btn("Save File",this::save),btn("Open File",this::open));finish();}
void encrypt(){
 String plaintext = txt_plaintext.getText(); 
 if (plaintext.isEmpty()) { 
 JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");  return; 
 } 
 try { 
 String ciphertext = DESCipher.encrypt(plaintext, txt_key.getText()); 
 txt_ciphertext.setText(ciphertext); 
 lbl_status.setText("<html>Đã mã hóa DES. " + HistoryDao.tryInsert("DES", "ENCRYPT", null,  plaintext.length(), ciphertext.length()) + "</html>"); 
 } catch (IllegalArgumentException ex) { 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE); 
 } catch (Exception ex) { 
 JOptionPane.showMessageDialog(this, "Mã hóa thất bại:\n" + ex.getMessage(),  "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }
}
void decrypt(){
 String ciphertext = txt_ciphertext.getText(); 
 if (ciphertext.isEmpty()) { 
 JOptionPane.showMessageDialog(this, "Hãy nhập Ciphertext trước khi giải mã.");  return; 
 } 
 try { 
 String plaintext = DESCipher.decrypt(ciphertext, txt_key.getText()); 
 txt_plaintext.setText(plaintext); 
 lbl_status.setText("<html>Đã giải mã DES. " + HistoryDao.tryInsert("DES", "DECRYPT", null,  ciphertext.length(), plaintext.length()) + "</html>"); 
 } catch (IllegalArgumentException ex) { 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Dữ liệu không hợp lệ", JOptionPane.ERROR_MESSAGE); 
 } catch (Exception ex) { 
 JOptionPane.showMessageDialog(this, "Giải mã thất bại: sai Key hoặc bản mã bị sửa.\n" +  ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }
}
void save(){
 String path = FileTextIO.saveText(this, txt_ciphertext, "des_ciphertext.txt");  if (path != null) { 
 lbl_status.setText("Đã lưu tệp: " + path); 
 }
}
void open(){
 String path = FileTextIO.openText(this, txt_ciphertext); 
 if (path != null) { 
 lbl_status.setText("Đã mở tệp: " + path); 
 }
}
public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_DES().setVisible(true));}
}