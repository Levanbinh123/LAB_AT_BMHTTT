package week_02;
import javax.swing.*;
public class frm_Twofish extends LabForm {
 JTextArea txt_plaintext,txt_ciphertext; JTextField txt_key,txt_iv,txt_nonce,txt_username,txt_ticket; JPasswordField txt_password; String currentUser;
 public frm_Twofish(){super("Twofish Cipher");
txt_plaintext=area("Plaintext");txt_key=field("Key","Twofish@Lab2");
txt_iv=field("IV (HEX)","");row("",btn("Generate IV",()->txt_iv.setText(TwofishCipher.newIv())));
txt_ciphertext=area("Ciphertext");row("",btn("Encrypt",this::encrypt),btn("Decrypt",this::decrypt),btn("Save File",this::save),btn("Open File",this::open));finish();}
void encrypt(){
 String plaintext = txt_plaintext.getText(); 
 if (plaintext.isEmpty()) { 
 JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");  return; 
 } 
 try { 
 String ciphertext = TwofishCipher.encrypt(plaintext, txt_key.getText(), txt_iv.getText());  txt_ciphertext.setText(ciphertext); 
 lbl_status.setText("<html>Đã mã hóa Twofish. " + HistoryDao.tryInsert("Twofish", "ENCRYPT",  null, 
 plaintext.length(), ciphertext.length()) + "</html>"); 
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
 String plaintext = TwofishCipher.decrypt(ciphertext, txt_key.getText(), txt_iv.getText());  txt_plaintext.setText(plaintext); 
 lbl_status.setText("<html>Đã giải mã Twofish. " + HistoryDao.tryInsert("Twofish", "DECRYPT",  null, 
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
 if (txt_ciphertext.getText().isBlank()) { 
 JOptionPane.showMessageDialog(this, "Chưa có bản mã để lưu."); 
 return; 
 } 
 String content = TwofishCipher.toFile(txt_iv.getText(), txt_ciphertext.getText());  String path = FileTextIO.saveString(this, content, "twofish_ciphertext.txt");  if (path != null) { 
 lbl_status.setText("Đã lưu IV + bản mã vào: " + path); 
 }
}
void open(){
 String content = FileTextIO.openString(this); 
 if (content == null) { 
 return; 
 } 
 try { 
 String[] parts = TwofishCipher.fromFile(content); 
 txt_iv.setText(parts[0]); 
 txt_ciphertext.setText(parts[1]); 
 lbl_status.setText("Đã mở tệp, khôi phục IV và bản mã. Nhập đúng Key rồi bấm Decrypt.");  } catch (IllegalArgumentException ex) { 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Tệp không hợp lệ", JOptionPane.ERROR_MESSAGE); 
 }
}
public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_Twofish().setVisible(true));}
}