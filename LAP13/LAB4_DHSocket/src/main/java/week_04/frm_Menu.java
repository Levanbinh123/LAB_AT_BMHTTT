package week_04;
import javax.swing.*; import java.security.*; import java.net.*;
public class frm_Menu extends LabForm {

JButton btn_67;
JButton btn_68;
JButton btn_69;
JButton btn_70;
JButton btn_71;
JButton btn_72;
JButton btn_73;
public frm_Menu(){super("LAB 4 - Diffie-Hellman và TCP Socket");
btn_67=button("4.1 Alice",()->{ new frm_Alice().setVisible(true);});
btn_68=button("4.1 Bob",()->{ new frm_Bob().setVisible(true);});
btn_69=button("4.1 DESCS",()->{ new frm_DESCS().setVisible(true);});
btn_70=button("4.2 Socket Server",()->{ new frm_socket_Server().setVisible(true);});
btn_71=button("4.2 Socket Client",()->{ new frm_socket_Client().setVisible(true);});
btn_72=button("Kết nối MySQL",()->{ new frm_KetNoiSQL().setVisible(true);});
btn_73=button("Xem lịch sử",()->{ new frm_LichSu().setVisible(true);});
setDefaultCloseOperation(EXIT_ON_CLOSE);
finish();}

public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_Menu().setVisible(true));}
}