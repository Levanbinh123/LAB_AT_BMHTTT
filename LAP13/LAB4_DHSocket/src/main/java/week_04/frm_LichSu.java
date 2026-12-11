package week_04;
import javax.swing.*; import java.security.*; import java.net.*;
public class frm_LichSu extends LabForm {
JTable tbl_history=new JTable();
JButton btn_refresh;
public frm_LichSu(){super("Lịch sử MySQL");
btn_refresh=button("Tải lại",()->{loadData();});
body.add(new JScrollPane(tbl_history));loadData();
finish();}
/** Đọc 50 dòng mới nhất từ MySQL và hiện lên JTable. */ 
private void loadData() { 
 try { 
 tbl_history.setModel(HistoryDao.loadLatest(50)); 
 lbl_status.setText("Đã tải " + tbl_history.getRowCount() + " dòng mới nhất từ EventHistory."); 
 } catch (java.sql.SQLException ex) { 
 lbl_status.setText("Không đọc được lịch sử: " + ex.getMessage()); 
 } 
}
public static void main(String[] args){SwingUtilities.invokeLater(()->new frm_LichSu().setVisible(true));}
}