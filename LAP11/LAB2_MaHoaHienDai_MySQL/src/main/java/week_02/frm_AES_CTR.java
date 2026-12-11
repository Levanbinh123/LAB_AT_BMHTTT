package week_02;
import javax.swing.*;
public class frm_AES_CTR extends LabForm {
 JTextArea txt_plaintext,txt_ciphertext; JTextField txt_key,txt_iv,txt_nonce,txt_username,txt_ticket; JPasswordField txt_password; String currentUser;
 public frm_AES_CTR(){super("AES_CTR Cipher");
txt_plaintext=area("Plaintext");txt_key=field("Key","");
txt_nonce=field("Nonce (Base64)","");row("",btn("Generate Key",()->txt_key.setText(AESCTRCipher.newKey())),btn("Generate Nonce",()->txt_nonce.setText(AESCTRCipher.newNonce())));
txt_ciphertext=area("Ciphertext");row("",btn("Encrypt",this::encrypt),btn("Decrypt",this::decrypt),btn("Save File",this::save),btn("Open File",this::open));finish();}
void encrypt(){
 String plaintext = txt_plaintext.getText(); 
 if (plaintext.isEmpty()) { 
 JOptionPane.showMessageDialog(this, "Hãy nhập Plaintext trước khi mã hóa.");  return; 
 } 
 try { 
 String ciphertext = AESCTRCipher.encrypt(plaintext, txt_key.getText(), txt_nonce.getText());  txt_ciphertext.setText(ciphertext); 
 lbl_status.setText("<html>Đã mã hóa AES-CTR. " + HistoryDao.tryInsert("AES-CTR", "ENCRYPT",  null, 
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
 String plaintext = AESCTRCipher.decrypt(ciphertext, txt_key.getText(), txt_nonce.getText());  txt_plaintext.setText(plaintext); 
 lbl_status.setText("<html>Đã giải mã AES-CTR. " + HistoryDao.tryInsert("AES-CTR", "DECRYPT",  null, 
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
 String content = AESCTRCipher.toFile(txt_nonce.getText(), txt_ciphertext.getText());  String path = FileTextIO.saveString(this, content, "aes_ctr_ciphertext.txt");  if (path != null) { 
 lbl_status.setText("Đã lưu nonce + bản mã (không lưu Key) vào: " + path);  }
}
void open(){
 String content = FileTextIO.openString(this); 
 if (content == null) { 
 return; 
 } 
 try { 
 String[] parts = AESCTRCipher.fromFile(content); 
 txt_nonce.setText(parts[0]); 
 txt_ciphertext.setText(parts[1]); 
 lbl_status.setText("Đã mở tệp. Nhập đúng Key rồi bấm Decrypt."); 
 } catch (IllegalArgumentException ex) { 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Tệp không hợp lệ", JOptionPane.ERROR_MESSAGE); 
 }
}
public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_AES_CTR().setVisible(true));}
}