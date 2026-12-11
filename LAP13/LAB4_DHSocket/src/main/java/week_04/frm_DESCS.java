package week_04;
import javax.swing.*; import java.security.*; import java.net.*;
public class frm_DESCS extends LabForm {

JTextField txt_key;
JTextArea txt_plaintext;
JTextArea txt_ciphertext;
JButton btn_41;
JButton btn_42;
JButton btn_43;
JButton btn_44;
JButton btn_45;
JButton btn_46;
public frm_DESCS(){super("DESCS - DES với khóa chung");
txt_key=field("Key HEX","");
txt_plaintext=area("Plaintext",3);
txt_ciphertext=area("Ciphertext",3);
btn_41=button("Open Alice's Key",()->{ try { 
 txt_key.setText(LocalExchange.loadText("A.txt")); 
 lbl_status.setText("Đã nạp khóa DES của Alice từ A.txt."); 
 } catch (Exception ex) { 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_42=button("Open Bob's Key",()->{ try { 
 txt_key.setText(LocalExchange.loadText("B.txt")); 
 lbl_status.setText("Đã nạp khóa DES của Bob từ B.txt."); 
 } catch (Exception ex) { 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_43=button("Encrypt",()->{ String plaintext = txt_plaintext.getText(); 
 try { 
 txt_ciphertext.setText(CryptoUtil.encryptDes(plaintext, txt_key.getText()));  lbl_status.setText("Đã mã hóa DES. " + HistoryDao.tryInsert("DESCS", "ENCRYPT", "SUCCESS"));  } catch (Exception ex) { 
 HistoryDao.tryInsert("DESCS", "ENCRYPT", "FAIL"); 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_44=button("Decrypt",()->{ try { 
 txt_plaintext.setText(CryptoUtil.decryptDes(txt_ciphertext.getText(), txt_key.getText()));  lbl_status.setText("Đã giải mã DES. " + HistoryDao.tryInsert("DESCS", "DECRYPT",  "SUCCESS")); 
 } catch (Exception ex) { 
 HistoryDao.tryInsert("DESCS", "DECRYPT", "FAIL"); 
 JOptionPane.showMessageDialog(this, "Giải mã thất bại (sai khóa hoặc bản mã hỏng): " +  ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_45=button("Save to File",()->{ String path = FileTextIO.saveText(this, txt_ciphertext, "descs_ciphertext.txt");  if (path != null) { 
 lbl_status.setText("Đã lưu: " + path); 
 }});
btn_46=button("Open File",()->{ String path = FileTextIO.openText(this, txt_ciphertext); 
 if (path != null) { 
 lbl_status.setText("Đã mở: " + path); 
 }});

finish();}

public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_DESCS().setVisible(true));}
}