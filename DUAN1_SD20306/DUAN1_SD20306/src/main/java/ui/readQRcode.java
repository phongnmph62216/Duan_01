/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package ui;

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
import java.util.Collections;
import java.util.List;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.qrcode.QRCodeWriter;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 *
 * @author admin
 */
public class readQRcode extends javax.swing.JDialog {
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
    private List<SanPham> sanphamList;;
    /**
     * Creates new form readQRcode
     */
    public readQRcode(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
         daoChitietsanpham = new daoChitietsanpham();
        daoSanPham = new daoSanPham();
        daoloaisanpham = new daoloaisanpham();
        daocoao = new daocoao();
        daokichthuoc = new daokichthuoc();
        daomausac = new daomausac();
        daotayao = new daotayao();
        daothuonghieu = new daothuonghieu();
        daovaiao = new daovaiao();
        daovatlieu = new daovatlieu();
        
        
         modelSPCT = new DefaultTableModel();
        modelSPCT.addColumn("STT");
        modelSPCT.addColumn("Mã chi tiết");
        modelSPCT.addColumn("tên sản phẩm");
        modelSPCT.addColumn("màu sắc ");
        modelSPCT.addColumn("kích thước");
        modelSPCT.addColumn("thương hiệu");
        modelSPCT.addColumn("loại sản phẩm");
        modelSPCT.addColumn("cổ áo");
        modelSPCT.addColumn("tay áo");
        modelSPCT.addColumn("vai áo");
        modelSPCT.addColumn("vật liệu");
        modelSPCT.addColumn("Số lượng tồn");
        modelSPCT.addColumn("giá SP");
        modelSPCT.addColumn("trạng thái");
        tblbangsanphamchitiet.setModel(modelSPCT);
        SwingUtilities.invokeLater(() -> {
            lbtimkiemchitietsanpham.requestFocusInWindow();
        });
        txttimkiemSpchitiet.setText("Tìm kiếm mã SPCT,tên SP,giá cả,số lượng......");
        txttimkiemSpchitiet.setForeground(java.awt.Color.GRAY);
        fillTableSanphamChitiet();
         fillcomboboxCTSP();
    }
    
     public void fillTableSanphamChitiet() {
        modelSPCT.setRowCount(0);

        List<chiTietSanPham> chitietsanphams = daoChitietsanpham.fillAllctsp();

        Collections.reverse(chitietsanphams);
        int stt = 1;
        for (chiTietSanPham chitietsanpham : chitietsanphams) {
            modelSPCT.addRow(new Object[]{
                stt++,
                chitietsanpham.getMa_chi_tiet_san_pham(),
                daoSanPham.fillByidSp(chitietsanpham.getId_san_pham()).getTen_san_pham(),
                daomausac.fillByidmausac(chitietsanpham.getId_mau()).getTen_mau(),
                daokichthuoc.fillByidkichthuoc(chitietsanpham.getId_kich_thuoc()).getKich_thuoc(),
                daothuonghieu.fillByidthuonghieu(chitietsanpham.getId_thuong_hieu()).getTen_thuong_hieu(),
                daoloaisanpham.fillByidLoaiSP(chitietsanpham.getId_loai_san_pham()).getTen_loai_san_pham(),
                daocoao.fillByidcoao(chitietsanpham.getId_co_ao()).getCo_ao(),
                daotayao.fillByidtayao(chitietsanpham.getId_tay_ao()).getTay_ao(),
                daovaiao.fillByidvaiao(chitietsanpham.getId_vai_ao()).getVai_ao(),
                daovatlieu.fillByidvatlieu(chitietsanpham.getId_vat_lieu()).getTen_vat_lieu(),
                chitietsanpham.getSo_luong_ton_kho(),
                chitietsanpham.getGia_nhap(),
                chitietsanpham.isTrang_thai() ? "còn hàng" : "hết hàng"

            });
        }

        

    }
     
     public void fillcomboboxCTSP() {
        this.loaisanphamList = daoloaisanpham.fillAllloaiSP();
        this.thuonghieuList = daothuonghieu.fillAllthuonghieu();
        cbothuonghieuloc.removeAllItems();
        for (thuonghieu th : thuonghieuList) {
            cbothuonghieuloc.addItem(th.getTen_thuong_hieu());
        }
         this.vatlieuList = daovatlieu.fillAllvatlieu();
        cbovatlieuloc.removeAllItems();
        for (vatlieu vl : vatlieuList) {
            cbovatlieuloc.addItem(vl.getTen_vat_lieu());
        }
        
        
    }
     
     private void hienThiQR(String data) {
    try {
        int width = 200;
        int height = 200;
        String imageFormat = "png";
        BitMatrix matrix = new MultiFormatWriter().encode(data, BarcodeFormat.QR_CODE, width, height);
        BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(matrix);

        ImageIcon icon = new ImageIcon(qrImage.getScaledInstance(lbanhQR.getWidth(), lbanhQR.getHeight(), Image.SCALE_SMOOTH));
        lbanhQR.setIcon(icon);
    } catch (Exception e) {
        e.printStackTrace();
    }
}
     
    private void taoVaLuuQR(String data, String fileName) {
    try {
        int width = 300;
        int height = 300;
        String imageFormat = "png";

        BitMatrix matrix = new MultiFormatWriter().encode(data, BarcodeFormat.QR_CODE, width, height);
        BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(matrix);

        // Tạo thư mục nếu chưa có
        String folderPath = "src/anhQRcode";
        File folder = new File(folderPath);
        if (!folder.exists()) {
            folder.mkdirs(); // tạo folder nếu chưa tồn tại
        }

        // Đường dẫn file ảnh
        String filePath = folderPath + "/" + fileName + ".png";
        Path path = FileSystems.getDefault().getPath(filePath);
        MatrixToImageWriter.writeToPath(matrix, imageFormat, path);

        // Hiển thị ảnh QR lên lbanhQR
        ImageIcon icon = new ImageIcon(qrImage.getScaledInstance(lbanhQR.getWidth(), lbanhQR.getHeight(), Image.SCALE_SMOOTH));
        lbanhQR.setIcon(icon);

        JOptionPane.showMessageDialog(this, "Đã tạo và lưu mã QR: " + filePath);
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi tạo/lưu QR: " + e.getMessage());
    }
}

     private void timKiemSanPhamChiTiet() {
    String tuKhoa = txttimkiemSpchitiet.getText().trim().toLowerCase();
    modelSPCT.setRowCount(0);

    List<chiTietSanPham> danhSachCTSP = daoChitietsanpham.fillAllctsp();
    int stt = 1;

    for (chiTietSanPham ct : danhSachCTSP) {
        String maCT = ct.getMa_chi_tiet_san_pham().toLowerCase();
        String tenSP = daoSanPham.fillByidSp(ct.getId_san_pham()).getTen_san_pham().toLowerCase();
        String mau = daomausac.fillByidmausac(ct.getId_mau()).getTen_mau().toLowerCase();
        String kichThuoc = daokichthuoc.fillByidkichthuoc(ct.getId_kich_thuoc()).getKich_thuoc().toLowerCase();
        String thuongHieu = daothuonghieu.fillByidthuonghieu(ct.getId_thuong_hieu()).getTen_thuong_hieu().toLowerCase();
        String loaiSP = daoloaisanpham.fillByidLoaiSP(ct.getId_loai_san_pham()).getTen_loai_san_pham().toLowerCase();
        String coAo = daocoao.fillByidcoao(ct.getId_co_ao()).getCo_ao().toLowerCase();
        String tayAo = daotayao.fillByidtayao(ct.getId_tay_ao()).getTay_ao().toLowerCase();
        String vaiAo = daovaiao.fillByidvaiao(ct.getId_vai_ao()).getVai_ao().toLowerCase();
        String vatLieu = daovatlieu.fillByidvatlieu(ct.getId_vat_lieu()).getTen_vat_lieu().toLowerCase();
        String soLuong = String.valueOf(ct.getSo_luong_ton_kho());
        String gia = ct.getGia_nhap().toPlainString();
        String trangThai = ct.isTrang_thai() ? "còn hàng" : "hết hàng";

        // Nếu từ khóa xuất hiện ở bất kỳ trường nào
        if (tuKhoa.isEmpty() ||
            maCT.contains(tuKhoa) ||
            tenSP.contains(tuKhoa) ||
            mau.contains(tuKhoa) ||
            kichThuoc.contains(tuKhoa) ||
            thuongHieu.contains(tuKhoa) ||
            loaiSP.contains(tuKhoa) ||
            coAo.contains(tuKhoa) ||
            tayAo.contains(tuKhoa) ||
            vaiAo.contains(tuKhoa) ||
            vatLieu.contains(tuKhoa) ||
            soLuong.contains(tuKhoa) ||
            gia.contains(tuKhoa) ||
            trangThai.toLowerCase().contains(tuKhoa)) {

            modelSPCT.addRow(new Object[]{
                stt++,
                maCT,
                tenSP,
                mau,
                kichThuoc,
                thuongHieu,
                loaiSP,
                coAo,
                tayAo,
                vaiAo,
                vatLieu,
                ct.getSo_luong_ton_kho(),
                ct.getGia_nhap(),
                trangThai
            });
        }
    }
}
     
     
      private void locSanPhamChiTietTheoComboBox() {
    List<chiTietSanPham> danhSachGoc = daoChitietsanpham.fillAllctsp();
    List<chiTietSanPham> danhSachLoc = new ArrayList<>();

    int indexTH = cbothuonghieuloc.getSelectedIndex();
    int indexVL = cbovatlieuloc.getSelectedIndex();

    for (chiTietSanPham ctsp : danhSachGoc) {
        boolean hopLe = true;

        // Lọc theo thương hiệu nếu đã chọn
        if (indexTH >= 0 && thuonghieuList != null && !thuonghieuList.isEmpty()) {
            int idTH = thuonghieuList.get(indexTH).getId();
            if (ctsp.getId_thuong_hieu() != idTH) {
                hopLe = false;
            }
        }

        // Lọc theo vật liệu nếu đã chọn
        if (indexVL >= 0 && vatlieuList != null && !vatlieuList.isEmpty()) {
            int idVL = vatlieuList.get(indexVL).getId();
            if (ctsp.getId_vat_lieu() != idVL) {
                hopLe = false;
            }
        }

       

        if (hopLe) {
            danhSachLoc.add(ctsp);
        }
    }

    loadCTSPToTable(danhSachLoc);
}
   
       private void loadCTSPToTable(List<chiTietSanPham> list) {
    modelSPCT.setRowCount(0);
    int stt = 1;
    for (chiTietSanPham ct : list) {
        modelSPCT.addRow(new Object[]{
            stt++,
            ct.getMa_chi_tiet_san_pham(),
            daoSanPham.fillByidSp(ct.getId_san_pham()).getTen_san_pham(),
            daomausac.fillByidmausac(ct.getId_mau()).getTen_mau(),
            daokichthuoc.fillByidkichthuoc(ct.getId_kich_thuoc()).getKich_thuoc(),
            daothuonghieu.fillByidthuonghieu(ct.getId_thuong_hieu()).getTen_thuong_hieu(),
            daoloaisanpham.fillByidLoaiSP(ct.getId_loai_san_pham()).getTen_loai_san_pham(),
            daocoao.fillByidcoao(ct.getId_co_ao()).getCo_ao(),
            daotayao.fillByidtayao(ct.getId_tay_ao()).getTay_ao(),
            daovaiao.fillByidvaiao(ct.getId_vai_ao()).getVai_ao(),
            daovatlieu.fillByidvatlieu(ct.getId_vat_lieu()).getTen_vat_lieu(),
            ct.getSo_luong_ton_kho(),
            ct.getGia_nhap(),
            ct.isTrang_thai() ? "còn hàng" : "hết hàng"
        });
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

        jScrollPane1 = new javax.swing.JScrollPane();
        tblbangsanphamchitiet = new javax.swing.JTable();
        jInternalFrame1 = new javax.swing.JInternalFrame();
        lbanhQR = new javax.swing.JLabel();
        btltaimaQR = new javax.swing.JButton();
        btlluuQR = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        lbtimkiemchitietsanpham = new javax.swing.JLabel();
        txttimkiemSpchitiet = new javax.swing.JTextField();
        chktatca = new javax.swing.JCheckBox();
        jLabel17 = new javax.swing.JLabel();
        cbothuonghieuloc = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        cbovatlieuloc = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Tải mã QR");

        tblbangsanphamchitiet.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblbangsanphamchitiet.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblbangsanphamchitietMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblbangsanphamchitiet);

        jInternalFrame1.setVisible(true);

        javax.swing.GroupLayout jInternalFrame1Layout = new javax.swing.GroupLayout(jInternalFrame1.getContentPane());
        jInternalFrame1.getContentPane().setLayout(jInternalFrame1Layout);
        jInternalFrame1Layout.setHorizontalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jInternalFrame1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbanhQR, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jInternalFrame1Layout.setVerticalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jInternalFrame1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbanhQR, javax.swing.GroupLayout.DEFAULT_SIZE, 230, Short.MAX_VALUE)
                .addContainerGap())
        );

        btltaimaQR.setBackground(new java.awt.Color(255, 153, 102));
        btltaimaQR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/qr-code.png"))); // NOI18N
        btltaimaQR.setText("Tải QR");
        btltaimaQR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btltaimaQRActionPerformed(evt);
            }
        });

        btlluuQR.setBackground(new java.awt.Color(255, 153, 102));
        btlluuQR.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/qr-code.png"))); // NOI18N
        btlluuQR.setText("Lưu QR");
        btlluuQR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlluuQRActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("LỌC"));

        lbtimkiemchitietsanpham.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        lbtimkiemchitietsanpham.setText("Tìm kiếm:");

        txttimkiemSpchitiet.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txttimkiemSpchitiet.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txttimkiemSpchitietFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txttimkiemSpchitietFocusLost(evt);
            }
        });
        txttimkiemSpchitiet.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txttimkiemSpchitietKeyReleased(evt);
            }
        });

        chktatca.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        chktatca.setText("Tất cả");
        chktatca.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                chktatcaMouseClicked(evt);
            }
        });
        chktatca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chktatcaActionPerformed(evt);
            }
        });

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel17.setText("Thương hiệu:");

        cbothuonghieuloc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbothuonghieuloc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cbothuonghieulocMouseClicked(evt);
            }
        });
        cbothuonghieuloc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbothuonghieulocActionPerformed(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel18.setText("Vật liệu:");

        cbovatlieuloc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbovatlieuloc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cbovatlieulocMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lbtimkiemchitietsanpham)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txttimkiemSpchitiet)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chktatca)
                .addGap(54, 54, 54)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbothuonghieuloc, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(cbovatlieuloc, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txttimkiemSpchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbtimkiemchitietsanpham)
                    .addComponent(chktatca)
                    .addComponent(jLabel17)
                    .addComponent(cbothuonghieuloc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18)
                    .addComponent(cbovatlieuloc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 11, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 936, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jInternalFrame1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btltaimaQR)
                        .addGap(26, 26, 26)
                        .addComponent(btlluuQR)
                        .addGap(42, 42, 42))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jInternalFrame1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btlluuQR)
                            .addComponent(btltaimaQR))
                        .addGap(15, 15, 15))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btltaimaQRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btltaimaQRActionPerformed
        // TODO add your handling code here:
        int row = tblbangsanphamchitiet.getSelectedRow();
    if (row >= 0) {
        String maCTSP = tblbangsanphamchitiet.getValueAt(row, 1).toString();
        taoVaLuuQR(maCTSP, maCTSP); // Dùng mã chi tiết làm tên file
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm chi tiết từ bảng.");
    }
    }//GEN-LAST:event_btltaimaQRActionPerformed

    private void tblbangsanphamchitietMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblbangsanphamchitietMouseClicked
        // TODO add your handling code here:
        int row = tblbangsanphamchitiet.getSelectedRow();
    if (row >= 0) {
        String maCTSP = tblbangsanphamchitiet.getValueAt(row, 1).toString();
        hienThiQR(maCTSP);
    }
    }//GEN-LAST:event_tblbangsanphamchitietMouseClicked

    private void btlluuQRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlluuQRActionPerformed
        // TODO add your handling code here:
       try {
        int row = tblbangsanphamchitiet.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm từ bảng trước khi lưu.");
            return;
        }

        String maCTSP = tblbangsanphamchitiet.getValueAt(row, 1).toString(); // ✅ dùng đúng mã CTSP

        int width = 300;
        int height = 300;
        String fileType = "png";

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Chọn nơi lưu mã QR");
        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File folder = fileChooser.getSelectedFile();
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(maCTSP, BarcodeFormat.QR_CODE, width, height); // ✅ encode từ maCTSP

            BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
            String fileName = "QR_" + maCTSP + ".png"; // tên file gắn theo mã CTSP
            File outputFile = new File(folder, fileName);

            ImageIO.write(qrImage, fileType, outputFile);

            JOptionPane.showMessageDialog(this, "Đã lưu mã QR vào: \n" + outputFile.getAbsolutePath());
        }

    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Lỗi khi lưu mã QR: " + ex.getMessage());
    }
    }//GEN-LAST:event_btlluuQRActionPerformed

    private void txttimkiemSpchitietFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txttimkiemSpchitietFocusGained
        // TODO add your handling code here:
        if (txttimkiemSpchitiet.getText().equals("Tìm kiếm mã SPCT,tên SP,giá cả,số lượng......")) {
            txttimkiemSpchitiet.setText("");
            txttimkiemSpchitiet.setForeground(java.awt.Color.BLACK);
        }
    }//GEN-LAST:event_txttimkiemSpchitietFocusGained

    private void txttimkiemSpchitietFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txttimkiemSpchitietFocusLost
        // TODO add your handling code here:
        if (txttimkiemSpchitiet.getText().isEmpty()) {
            txttimkiemSpchitiet.setText("Tìm kiếm mã SPCT,tên SP,giá cả,số lượng......");
            txttimkiemSpchitiet.setForeground(java.awt.Color.GRAY);
        }
    }//GEN-LAST:event_txttimkiemSpchitietFocusLost

    private void txttimkiemSpchitietKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txttimkiemSpchitietKeyReleased
        // TODO add your handling code here:
        timKiemSanPhamChiTiet();
    }//GEN-LAST:event_txttimkiemSpchitietKeyReleased

    private void chktatcaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_chktatcaMouseClicked
        // TODO add your handling code here:
        if (chktatca.isSelected()) {
            fillTableSanphamChitiet(); // hiện toàn bộ sản phẩm
        } else {
            modelSP.setRowCount(0); // xóa hết dữ liệu trong bảng
        }
    }//GEN-LAST:event_chktatcaMouseClicked

    private void chktatcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chktatcaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_chktatcaActionPerformed

    private void cbothuonghieulocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbothuonghieulocMouseClicked
        // TODO add your handling code here:
        locSanPhamChiTietTheoComboBox();
    }//GEN-LAST:event_cbothuonghieulocMouseClicked

    private void cbothuonghieulocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbothuonghieulocActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbothuonghieulocActionPerformed

    private void cbovatlieulocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbovatlieulocMouseClicked
        // TODO add your handling code here:
        locSanPhamChiTietTheoComboBox();
    }//GEN-LAST:event_cbovatlieulocMouseClicked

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
            java.util.logging.Logger.getLogger(readQRcode.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(readQRcode.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(readQRcode.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(readQRcode.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                readQRcode dialog = new readQRcode(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btlluuQR;
    private javax.swing.JButton btltaimaQR;
    private javax.swing.JComboBox<String> cbothuonghieuloc;
    private javax.swing.JComboBox<String> cbovatlieuloc;
    private javax.swing.JCheckBox chktatca;
    private javax.swing.JInternalFrame jInternalFrame1;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbanhQR;
    private javax.swing.JLabel lbtimkiemchitietsanpham;
    private javax.swing.JTable tblbangsanphamchitiet;
    private javax.swing.JTextField txttimkiemSpchitiet;
    // End of variables declaration//GEN-END:variables
}
