package week_04;
import javax.swing.*; import java.security.*; import java.net.*;
public class frm_Alice extends LabForm {
KeyPair myKeys; PublicKey peerKey; byte[] secret;
JTextArea txt_mykey;
JTextArea txt_peerkey;
JTextArea txt_secret;
JTextField txt_fingerprint;
JTextField txt_deskey;
JButton btn_generate;
JButton btn_display;
JButton btn_secret;
JButton btn_encryptkey;
public frm_Alice(){super("Alice - Diffie-Hellman");
txt_mykey=area("Alice public key",2);
txt_peerkey=area("Bob public key",2);
txt_secret=area("Shared secret",2);
txt_fingerprint=field("Vân tay SHA-256","");
txt_deskey=field("Khóa DES HEX","");
btn_generate=button("Alice's Key Generate",()->{ try { 
 myKeys = CryptoUtil.generateDhKeyPair(); // Alice chọn tham số p, g
 LocalExchange.savePublicKey("A.pub", myKeys.getPublic()); 
 txt_mykey.setText(CryptoUtil.toBase64(myKeys.getPublic().getEncoded()));  txt_mykey.setCaretPosition(0); 
 secret = null; 
 txt_secret.setText(""); 
 txt_fingerprint.setText(""); 
 txt_deskey.setText(""); 
 lbl_status.setText("<html>Đã tạo khóa Alice, lưu " + LocalExchange.path("A.pub") + " "  + HistoryDao.tryInsert("Alice", "GENERATE_KEY", "SUCCESS") + "</html>");  } catch (Exception ex) { 
 HistoryDao.tryInsert("Alice", "GENERATE_KEY", "FAIL"); 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_display=button("Bob's Key Display",()->{ try { 
 peerKey = LocalExchange.loadPublicKey("B.pub"); 
 txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded())); 
 txt_peerkey.setCaretPosition(0); 
 lbl_status.setText("Đã đọc khóa công khai của Bob. " + HistoryDao.tryInsert("Alice",  "READ_B.PUB", "SUCCESS")); 
 } catch (Exception ex) { 
 HistoryDao.tryInsert("Alice", "READ_B.PUB", "FAIL"); 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_secret=button("Make Secret Key",()->{ if (myKeys == null || peerKey == null) { 
 JOptionPane.showMessageDialog(this, "Cần bấm Alice's Key Generate và Bob's Key Display  trước."); 
 return; 
 } 
 try { 
 secret = CryptoUtil.sharedSecret(myKeys.getPrivate(), peerKey); 
 txt_secret.setText(CryptoUtil.toHex(secret)); 
 txt_secret.setCaretPosition(0); 
 txt_fingerprint.setText(CryptoUtil.fingerprint(secret)); 
 lbl_status.setText("Bí mật chung " + secret.length + " byte. " +  
HistoryDao.tryInsert("Alice", "MAKE_SECRET", "SUCCESS")); 
 } catch (Exception ex) { 
 HistoryDao.tryInsert("Alice", "MAKE_SECRET", "FAIL"); 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_encryptkey=button("Encrypt Secret Key",()->{ if (secret == null) { 
 JOptionPane.showMessageDialog(this, "Hãy bấm Make Secret Key trước.");  return; 
 } 
 try { 
 String desKey = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret)); 
 LocalExchange.saveText("A.txt", desKey); 
 txt_deskey.setText(desKey); 
 lbl_status.setText("<html>Đã lưu khóa DES vào " + LocalExchange.path("A.txt") + " "  + HistoryDao.tryInsert("Alice", "SAVE_A.TXT", "SUCCESS") + "</html>");  } catch (Exception ex) { 
 HistoryDao.tryInsert("Alice", "SAVE_A.TXT", "FAIL"); 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
txt_mykey.setEditable(false);txt_peerkey.setEditable(false);txt_secret.setEditable(false);txt_fingerprint.setEditable(false);txt_deskey.setEditable(false);
finish();}

public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_Alice().setVisible(true));}
}