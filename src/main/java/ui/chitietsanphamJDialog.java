/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package ui;

import java.awt.Image;
import javax.swing.ImageIcon;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import entity.SanPham;
import entity.chiTietSanPham;
import entity.coao;
import entity.kichthuoc;
import entity.loaisanpham;
import entity.mausac;
import entity.tayao;
import entity.thuonghieu;
import entity.vaiao;
import entity.vatlieu;
import ipml.daoChitietsanpham;
import ipml.daoSanPham;
import ipml.daocoao;
import ipml.daokichthuoc;
import ipml.daoloaisanpham;
import ipml.daomausac;
import ipml.daotayao;
import ipml.daothuonghieu;
import ipml.daovaiao;
import ipml.daovatlieu;
import java.awt.Image;
import java.io.File;
import java.nio.file.Path;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
/**
 *
 * @author admin
 */
public class chitietsanphamJDialog extends javax.swing.JDialog {
 private daoSanPham daoSanPham;
    private daoChitietsanpham daoChitietsanpham;
    private daoloaisanpham daoloaisanpham;
    private daocoao daocoao;
    private daokichthuoc daokichthuoc;
    private daomausac daomausac;
    private daotayao daotayao;
    private daothuonghieu daothuonghieu;
    private daovaiao daovaiao;
    private daovatlieu daovatlieu;
    private DefaultTableModel modelSP;
    private DefaultTableModel modelSPCT;
    private DefaultTableModel modelTTSP;
    private TableRowSorter<DefaultTableModel> rowSorter;
    private List<chiTietSanPham>  chiTietSanPhamlist;
    private List<loaisanpham> loaisanphamList;
    private List<coao> coaoList;
    private List<kichthuoc> kichthuocList;
    private List<mausac> mausacList;
    private List<tayao> tayaoList;
    private List<thuonghieu> thuonghieuList;
    private List<vaiao> vaiaoList;
    private List<vatlieu> vatlieuList;
    private List<SanPham> sanphamList;
  
    /**
     * Creates new form chitietsanphamJDialog
     */
    public chitietsanphamJDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        daoSanPham = new daoSanPham();
    daoChitietsanpham = new daoChitietsanpham();
    daoloaisanpham = new daoloaisanpham();
    daocoao = new daocoao();
    daokichthuoc = new daokichthuoc();
    daomausac = new daomausac();
    daotayao = new daotayao();
    daothuonghieu = new daothuonghieu();
    daovaiao = new daovaiao();
    daovatlieu = new daovatlieu();
        
        fillcomboboxCTSP();
    }
public void setData(String maSPCT, String tenSP, String mauSac, String kichThuoc, String thuongHieu,
                    String loaiSP, String coAo, String tayAo, String vaiAo,
                    String vatLieu, String soLuong, String donGia) {
    txtmasanphamchitiet.setText(maSPCT);
    txtsoluong.setText(soLuong);
    txtdongia.setText(donGia);

    selectComboItem(cbotensanpham, tenSP);
    selectComboItem(cbomausac, mauSac);
    selectComboItem(cbokichthuoc, kichThuoc);
    selectComboItem(cbothuonghieu, thuongHieu);
    selectComboItem(cboloaisanpham, loaiSP);
    selectComboItem(cbocoao, coAo);
    selectComboItem(cbotayao, tayAo);
    selectComboItem(cbovaiao, vaiAo);
    selectComboItem(cbovatlieu, vatLieu);
}

private void selectComboItem(JComboBox<String> comboBox, String value) {
    for (int i = 0; i < comboBox.getItemCount(); i++) {
        if (comboBox.getItemAt(i).toString().trim().equalsIgnoreCase(value.trim())) {
            comboBox.setSelectedIndex(i);
            break;
        }
    }
}


public void hienThiAnhQR(String maChiTiet) {
    try {
        String path = "src/anhQRcode/" + maChiTiet + ".png";
        File file = new File(path);

        // Nếu chưa có ảnh QR thì tự tạo
        if (!file.exists()) {
            // Tạo mã QR code và lưu vào file
            BitMatrix matrix = new MultiFormatWriter().encode(maChiTiet, BarcodeFormat.QR_CODE, 200, 200);
            Path filePath = file.toPath();
            MatrixToImageWriter.writeToPath(matrix, "PNG", filePath);
        }

        // Hiển thị ảnh QR lên lbcode
        ImageIcon icon = new ImageIcon(file.getAbsolutePath());
        Image img = icon.getImage().getScaledInstance(lbcode.getWidth(), lbcode.getHeight(), Image.SCALE_SMOOTH);
        lbcode.setIcon(new ImageIcon(img));
        lbcode.setText(""); // Xóa chữ nếu có
    } catch (Exception e) {
        lbcode.setIcon(null);
        lbcode.setText("Không thể tạo/hiển thị QR");
        e.printStackTrace();
    }
}

public void fillcomboboxCTSP() {
        this.loaisanphamList = daoloaisanpham.fillAllloaiSP();
        cboloaisanpham.removeAllItems();
        for (loaisanpham loaisp : loaisanphamList) {
            cboloaisanpham.addItem(loaisp.getTen_loai_san_pham());
        }

        this.coaoList = daocoao.fillAllcoao();
        cbocoao.removeAllItems();
        for (coao ca : coaoList) {
            cbocoao.addItem(ca.getCo_ao());
        }

        this.kichthuocList = daokichthuoc.fillAllkichthuoc();
        cbokichthuoc.removeAllItems();
        for (kichthuoc kt : kichthuocList) {
            cbokichthuoc.addItem(kt.getKich_thuoc());
        }

        this.mausacList = daomausac.fillAllmausac();
        cbomausac.removeAllItems();
        for (mausac ms : mausacList) {
            cbomausac.addItem(ms.getTen_mau());
        }

        this.tayaoList = daotayao.fillAlltayao();
        cbotayao.removeAllItems();
        for (tayao ta : tayaoList) {
            cbotayao.addItem(ta.getTay_ao());
        }

        this.thuonghieuList = daothuonghieu.fillAllthuonghieu();
        cbothuonghieu.removeAllItems();
        for (thuonghieu th : thuonghieuList) {
            cbothuonghieu.addItem(th.getTen_thuong_hieu());
        }

        this.vaiaoList = daovaiao.fillAllvaiao();
        cbovaiao.removeAllItems();
        for (vaiao va  : vaiaoList) {
            cbovaiao.addItem(va.getVai_ao());
        }

        this.vatlieuList = daovatlieu.fillAllvatlieu();
        cbovatlieu.removeAllItems();
        for (vatlieu vl : vatlieuList) {
            cbovatlieu.addItem(vl.getTen_vat_lieu());
        }

        this.sanphamList = daoSanPham.fillallsp();
        cbotensanpham.removeAllItems();
        for (SanPham sp : sanphamList) {
            cbotensanpham.addItem(sp.getTen_san_pham());
        }
        
        
    }



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtmasanphamchitiet = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        cbotensanpham = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        txtdongia = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtsoluong = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        cbovatlieu = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        cbomausac = new javax.swing.JComboBox<>();
        jLabel23 = new javax.swing.JLabel();
        cbokichthuoc = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        cbothuonghieu = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        cbocoao = new javax.swing.JComboBox<>();
        jLabel13 = new javax.swing.JLabel();
        cbotayao = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        cbovaiao = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        cboloaisanpham = new javax.swing.JComboBox<>();
        lbcode = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Chi tiết sản phẩm");
        setBackground(new java.awt.Color(255, 255, 255));

        txtmasanphamchitiet.setEditable(false);
        txtmasanphamchitiet.setText("###");
        txtmasanphamchitiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmasanphamchitietActionPerformed(evt);
            }
        });

        jLabel22.setText("Mã sản phẩm:");

        jLabel6.setText("Tên sản phẩm:");

        cbotensanpham.setEditable(true);
        cbotensanpham.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbotensanpham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbotensanphamActionPerformed(evt);
            }
        });

        jLabel7.setText("Đơn giá:");

        txtdongia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdongiaActionPerformed(evt);
            }
        });

        jLabel8.setText("Số lượng:");

        txtsoluong.setText("0");
        txtsoluong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtsoluongActionPerformed(evt);
            }
        });

        jLabel9.setText("Vật liệu:");

        cbovatlieu.setEditable(true);
        cbovatlieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel10.setText("Màu sắc:");

        cbomausac.setEditable(true);
        cbomausac.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel23.setText("kích thước:");

        cbokichthuoc.setEditable(true);
        cbokichthuoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel11.setText("Thương hiệu:");

        cbothuonghieu.setEditable(true);
        cbothuonghieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel12.setText("Cổ áo:");

        cbocoao.setEditable(true);
        cbocoao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel13.setText("Tay áo:");

        cbotayao.setEditable(true);
        cbotayao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel14.setText("Vai áo:");

        cbovaiao.setEditable(true);
        cbovaiao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel15.setText("Loại SP:");

        cboloaisanpham.setEditable(true);
        cboloaisanpham.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboloaisanpham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboloaisanphamActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9)
                            .addComponent(jLabel10)
                            .addComponent(jLabel22))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(cbovatlieu, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cbotensanpham, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cbomausac, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtsoluong)
                                .addComponent(txtdongia, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txtmasanphamchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(36, 36, 36)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jLabel15)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                                    .addComponent(cboloaisanpham, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jLabel14)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cbovaiao, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jLabel12)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cbocoao, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                    .addComponent(jLabel13)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(cbotayao, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel11)
                                    .addComponent(jLabel23))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbokichthuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbothuonghieu, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(181, 181, 181)
                        .addComponent(lbcode, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(49, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel22)
                        .addComponent(txtmasanphamchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel23)
                        .addComponent(cbokichthuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cbotensanpham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel6))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel11)
                        .addComponent(cbothuonghieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel12)
                    .addComponent(cbocoao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtdongia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtsoluong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel13)
                    .addComponent(cbotayao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cbovatlieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel9))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel14)
                        .addComponent(cbovaiao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel15)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel10)
                        .addComponent(cbomausac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cboloaisanpham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addComponent(lbcode, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtmasanphamchitietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmasanphamchitietActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmasanphamchitietActionPerformed

    private void cbotensanphamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbotensanphamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbotensanphamActionPerformed

    private void txtdongiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdongiaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtdongiaActionPerformed

    private void txtsoluongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsoluongActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtsoluongActionPerformed

    private void cboloaisanphamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboloaisanphamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboloaisanphamActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(chitietsanphamJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(chitietsanphamJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(chitietsanphamJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(chitietsanphamJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                chitietsanphamJDialog dialog = new chitietsanphamJDialog(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> cbocoao;
    private javax.swing.JComboBox<String> cbokichthuoc;
    private javax.swing.JComboBox<String> cboloaisanpham;
    private javax.swing.JComboBox<String> cbomausac;
    private javax.swing.JComboBox<String> cbotayao;
    private javax.swing.JComboBox<String> cbotensanpham;
    private javax.swing.JComboBox<String> cbothuonghieu;
    private javax.swing.JComboBox<String> cbovaiao;
    private javax.swing.JComboBox<String> cbovatlieu;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel lbcode;
    private javax.swing.JTextField txtdongia;
    private javax.swing.JTextField txtmasanphamchitiet;
    private javax.swing.JTextField txtsoluong;
    // End of variables declaration//GEN-END:variables
}
