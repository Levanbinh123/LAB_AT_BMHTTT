package week_02;
public class LabTest {
 static void check(String n,boolean b){if(!b)throw new AssertionError(n);System.out.println(n+": PASS");}
 public static void main(String[] args)throws Exception{
 String p="Xin chào Lab 2 - Mã hóa hiện đại!", k="12345678", c=DESCipher.encrypt(p,k);
 check("DES",p.equals(DESCipher.decrypt(c,k))&&!c.equals(DESCipher.encrypt(p,k)));
 k="123456789012345678901234";check("TripleDES",p.equals(TripleDESCipher.decrypt(TripleDESCipher.encrypt(p,k),k)));
 k="MatKhauAES@2026";c=AESCipher.encrypt(p,k);check("AES-GCM",p.equals(AESCipher.decrypt(c,k)));
 byte[] tamper=CipherUtil.fromB64(c);tamper[30]^=1;try{AESCipher.decrypt(CipherUtil.b64(tamper),k);throw new AssertionError("tamper");}catch(javax.crypto.AEADBadTagException e){System.out.println("GCM tamper: PASS");}
 check("RC4",RC4Cipher.encrypt("Plaintext","Key").equals("BBF316E8D940AF0AD3")&&RC4Cipher.decrypt("BBF316E8D940AF0AD3","Key").equals("Plaintext"));
 String iv=TwofishCipher.newIv();k="Twofish@Lab2";c=TwofishCipher.encrypt(p,k,iv);String[] f=TwofishCipher.fromFile(TwofishCipher.toFile(iv,c));check("Twofish",p.equals(TwofishCipher.decrypt(f[1],k,f[0])));
 k=AESCTRCipher.newKey();iv=AESCTRCipher.newNonce();p=p.repeat(100);c=AESCTRCipher.encrypt(p,k,iv);check("AES-CTR",p.equals(AESCTRCipher.decrypt(c,k,iv))&&CipherUtil.fromB64(c).length==CipherUtil.utf8(p).length);
 }}
