package week_04;
import javax.swing.*; import java.security.*; import java.net.*;
public class frm_Bob extends LabForm {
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
public frm_Bob(){super("Bob - Diffie-Hellman");
txt_mykey=area("Bob public key",2);
txt_peerkey=area("Alice public key",2);
txt_secret=area("Shared secret",2);
txt_fingerprint=field("Vân tay SHA-256","");
txt_deskey=field("Khóa DES HEX","");
btn_generate=button("Bob's Key Generate",()->{ try { 
 PublicKey aliceKey = LocalExchange.loadPublicKey("A.pub"); 
 myKeys = CryptoUtil.generateDhKeyPair(aliceKey); // Bob dùng CÙNG p, g của Alice
 LocalExchange.savePublicKey("B.pub", myKeys.getPublic()); 
 txt_mykey.setText(CryptoUtil.toBase64(myKeys.getPublic().getEncoded()));  txt_mykey.setCaretPosition(0); 
 secret = null; 
 txt_secret.setText(""); 
 txt_fingerprint.setText(""); 
 txt_deskey.setText(""); 
 lbl_status.setText("<html>Đã tạo khóa Bob, lưu " + LocalExchange.path("B.pub") + " "  + HistoryDao.tryInsert("Bob", "GENERATE_KEY", "SUCCESS") + "</html>");  } catch (Exception ex) { 
 HistoryDao.tryInsert("Bob", "GENERATE_KEY", "FAIL"); 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_display=button("Alice's Key Display",()->{ try { 
 peerKey = LocalExchange.loadPublicKey("A.pub"); 
 txt_peerkey.setText(CryptoUtil.toBase64(peerKey.getEncoded())); 
 txt_peerkey.setCaretPosition(0); 
 lbl_status.setText("Đã đọc khóa công khai của Alice. " + HistoryDao.tryInsert("Bob",  "READ_A.PUB", "SUCCESS")); 
 } catch (Exception ex) { 
 HistoryDao.tryInsert("Bob", "READ_A.PUB", "FAIL"); 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_secret=button("Make Secret Key",()->{ if (myKeys == null || peerKey == null) { 
 JOptionPane.showMessageDialog(this, "Cần bấm Bob's Key Generate và Alice's Key Display  trước."); 
 return; 
 } 
 try { 
 secret = CryptoUtil.sharedSecret(myKeys.getPrivate(), peerKey); 
 txt_secret.setText(CryptoUtil.toHex(secret)); 
 txt_secret.setCaretPosition(0); 
 txt_fingerprint.setText(CryptoUtil.fingerprint(secret)); 
 lbl_status.setText("Bí mật chung " + secret.length + " byte. " + HistoryDao.tryInsert("Bob",  "MAKE_SECRET", "SUCCESS")); 
 } catch (Exception ex) { 
 HistoryDao.tryInsert("Bob", "MAKE_SECRET", "FAIL"); 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
btn_encryptkey=button("Encrypt Secret Key",()->{ if (secret == null) { 
 JOptionPane.showMessageDialog(this, "Hãy bấm Make Secret Key trước.");  return; 
 } 
 try { 
 String desKey = CryptoUtil.toHex(CryptoUtil.deriveDesKey(secret)); 
 LocalExchange.saveText("B.txt", desKey); 
 txt_deskey.setText(desKey); 
 lbl_status.setText("<html>Đã lưu khóa DES vào " + LocalExchange.path("B.txt") + " "  + HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "SUCCESS") + "</html>");  } catch (Exception ex) { 
 HistoryDao.tryInsert("Bob", "SAVE_B.TXT", "FAIL"); 
 JOptionPane.showMessageDialog(this, ex.getMessage(), 
 "Lỗi", JOptionPane.ERROR_MESSAGE); 
 }});
txt_mykey.setEditable(false);txt_peerkey.setEditable(false);txt_secret.setEditable(false);txt_fingerprint.setEditable(false);txt_deskey.setEditable(false);
finish();}

public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_Bob().setVisible(true));}
}