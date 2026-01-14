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

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.util.Collections;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamPanel;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.Result; // ✅ Đúng Result từ ZXing
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

/**
 *
 * @author admin
 */
public class quetMaQR extends javax.swing.JDialog {
    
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
    private Webcam webcam;  
        
    private boolean running = false; // ✅ Thêm biến điều khiển webcam
    /**
     * Creates new form quetMaQR
     */
    public quetMaQR(java.awt.Frame parent, boolean modal) {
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
        tblchitietsanphambang.setModel(modelSPCT);
        
        fillTableSanphamChitiet();
        fillcomboboxCTSP();
       
        startWebcam();
       addWindowListener(new WindowAdapter() {
    @Override
    public void windowClosing(WindowEvent e) {
        if (webcam != null && webcam.isOpen()) {
            webcam.close();
        }
    }
});
        
        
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
    
    private chiTietSanPham readFormCTSP() {

        String masanphamCT = txtmasanphamchitiet.getText().trim();
        if (sanphamList == null || mausacList == null || kichthuocList == null || thuonghieuList == null
                || loaisanphamList == null || coaoList == null || tayaoList == null || vaiaoList == null || vatlieuList == null) {
            JOptionPane.showMessageDialog(this, "Danh sách dữ liệu chưa được khởi tạo!");
            return null;
        }

        int idSP = sanphamList.get(cbotensanpham.getSelectedIndex()).getId();
        int idMau = mausacList.get(cbomausac.getSelectedIndex()).getId();
        int idKT = kichthuocList.get(cbokichthuoc.getSelectedIndex()).getId();
        int idTH = thuonghieuList.get(cbothuonghieu.getSelectedIndex()).getId();
        int idLSP = loaisanphamList.get(cboloaisanpham.getSelectedIndex()).getId();
        int idCA = coaoList.get(cbocoao.getSelectedIndex()).getId();
        int idTA = tayaoList.get(cbotayao.getSelectedIndex()).getId();
        int idVA = vaiaoList.get(cbovaiao.getSelectedIndex()).getId();
        int idVL = vatlieuList.get(cbovatlieu.getSelectedIndex()).getId();
        int soluong = Integer.parseInt(txtsoluong.getText());
        BigDecimal giaca = new BigDecimal(txtdongia.getText().trim());

        return new chiTietSanPham(idSP, idVL, idKT, idMau, idLSP, idTH, idCA, idTA, idVA, masanphamCT, soluong, giaca, true);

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

    
    private void startWebcam() {
    Dimension size = new Dimension(320, 240); // Tuỳ kích thước bạn muốn
    webcam = Webcam.getDefault();
    webcam.setViewSize(size);
    
    WebcamPanel panel = new WebcamPanel(webcam);
    panel.setPreferredSize(size);
    panel.setFPSDisplayed(true);

    panelcammeraQR.setLayout(new BorderLayout());
    panelcammeraQR.add(panel, BorderLayout.CENTER);
    panelcammeraQR.repaint();

    running = true;
    new Thread(() -> {
        while (running) {
            try {
                BufferedImage image = webcam.getImage();
                if (image != null) {
                    String qrCode = readQRCode(image);
                    if (qrCode != null) {
                        running = false;
                        webcam.close();
                        SwingUtilities.invokeLater(() -> {
                            timDongVaHienAnh(qrCode);
                        });
                    }
                }
                Thread.sleep(100); // giảm tải CPU
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }).start();
}
    
    private String readQRCode(BufferedImage image) {
    try {
        LuminanceSource source = new BufferedImageLuminanceSource(image);
        BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));
        Result result = new com.google.zxing.MultiFormatReader().decode(bitmap);
        return result.getText();
    } catch (Exception e) {
        return null;
    }
}
private void timDongVaHienAnh(String maQR) {
    DefaultTableModel model = (DefaultTableModel) tblchitietsanphambang.getModel();
    int selectedRow = -1;

    // Duyệt từ cuối lên và xóa các dòng không khớp
    for (int i = model.getRowCount() - 1; i >= 0; i--) {
        String maSPCT = model.getValueAt(i, 1).toString();
        if (maSPCT.equals(maQR)) {
            selectedRow = i;
        } else {
            model.removeRow(i);
        }
    }

    if (selectedRow != -1 && model.getRowCount() == 1) {
        // ✅ Chọn dòng đầu tiên (vì giờ chỉ còn 1 dòng duy nhất)
        tblchitietsanphambang.setRowSelectionInterval(0, 0);
        // ✅ Cuộn đến dòng đó nếu cần
        tblchitietsanphambang.scrollRectToVisible(tblchitietsanphambang.getCellRect(0, 0, true));
        // ✅ Gọi sự kiện click như người dùng click chuột thật
        tblchitietsanphambangMouseClicked(
            new java.awt.event.MouseEvent(tblchitietsanphambang, 0, System.currentTimeMillis(), 0, 0, 0, 1, false)
        );
        JOptionPane.showMessageDialog(this, "Đã tìm thấy sản phẩm: " + maQR);
    } else {
        lbqrcode.setIcon(null);
        JOptionPane.showMessageDialog(this, "Không tìm thấy mã: " + maQR);
    }
}

private void hienAnhQR(String maQR) {
    try {
        String path = "src/anhQRcode/" + maQR + ".png";
        BufferedImage image = ImageIO.read(new File(path));
        ImageIcon icon = new ImageIcon(image.getScaledInstance(lbqrcode.getWidth(), lbqrcode.getHeight(), Image.SCALE_SMOOTH));
        lbqrcode.setIcon(icon);
    } catch (Exception e) {
        lbqrcode.setIcon(null);
        JOptionPane.showMessageDialog(this, "Không tìm thấy ảnh QR: " + maQR);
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

        panelcammeraQR = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        lbqrcode = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblchitietsanphambang = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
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
        jLabel22 = new javax.swing.JLabel();
        txtmasanphamchitiet = new javax.swing.JTextField();
        btlsuasanphamchitiet = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Quét mã QR");
        setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout panelcammeraQRLayout = new javax.swing.GroupLayout(panelcammeraQR);
        panelcammeraQR.setLayout(panelcammeraQRLayout);
        panelcammeraQRLayout.setHorizontalGroup(
            panelcammeraQRLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 342, Short.MAX_VALUE)
        );
        panelcammeraQRLayout.setVerticalGroup(
            panelcammeraQRLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(37, Short.MAX_VALUE)
                .addComponent(lbqrcode, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lbqrcode, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Bảng chi tiết sản phẩm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 15))); // NOI18N

        tblchitietsanphambang.setModel(new javax.swing.table.DefaultTableModel(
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
        tblchitietsanphambang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblchitietsanphambangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblchitietsanphambang);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Sửa sản phẩm chi tiết", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 15))); // NOI18N
        jPanel3.setToolTipText("");

        jLabel6.setText("Tên sản phẩm:");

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

        cbovatlieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel10.setText("Màu sắc:");

        cbomausac.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbomausac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbomausacActionPerformed(evt);
            }
        });

        jLabel23.setText("kích thước:");

        cbokichthuoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel11.setText("Thương hiệu:");

        cbothuonghieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel12.setText("Cổ áo:");

        cbocoao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel13.setText("Tay áo:");

        cbotayao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel14.setText("Vai áo:");

        cbovaiao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbovaiao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbovaiaoActionPerformed(evt);
            }
        });

        jLabel15.setText("Loại SP:");

        cboloaisanpham.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboloaisanpham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboloaisanphamActionPerformed(evt);
            }
        });

        jLabel22.setText("Mã sản phẩm:");

        txtmasanphamchitiet.setEditable(false);
        txtmasanphamchitiet.setText("###");
        txtmasanphamchitiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmasanphamchitietActionPerformed(evt);
            }
        });

        btlsuasanphamchitiet.setBackground(new java.awt.Color(255, 153, 102));
        btlsuasanphamchitiet.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/update (1).png"))); // NOI18N
        btlsuasanphamchitiet.setText("Sửa");
        btlsuasanphamchitiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlsuasanphamchitietActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jLabel6)
                    .addComponent(jLabel8)
                    .addComponent(jLabel22))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cbotensanpham, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtmasanphamchitiet, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)
                    .addComponent(txtdongia, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtsoluong))
                .addGap(60, 60, 60)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel23)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbothuonghieu, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbokichthuoc, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbotayao, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbocoao, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(54, 54, 54)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cboloaisanpham, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbovatlieu, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel15)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel10)
                                .addComponent(jLabel14))
                            .addGap(32, 32, 32)
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(cbovaiao, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cbomausac, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(18, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(341, 341, 341)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13)
                    .addComponent(btlsuasanphamchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12)
                    .addComponent(jLabel11))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel23)
                            .addComponent(cbokichthuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel22)
                            .addComponent(txtmasanphamchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbovaiao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14))
                        .addGap(10, 10, 10)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel11)
                        .addComponent(cbothuonghieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel10)
                        .addComponent(cbomausac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cbotensanpham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel6)))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel15)
                        .addComponent(cboloaisanpham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtdongia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel7))
                    .addComponent(cbocoao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(cbotayao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtsoluong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbovatlieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))))
                .addGap(18, 18, 18)
                .addComponent(btlsuasanphamchitiet, javax.swing.GroupLayout.DEFAULT_SIZE, 52, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panelcammeraQR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(panelcammeraQR, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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

    private void txtmasanphamchitietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmasanphamchitietActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmasanphamchitietActionPerformed

    private void cbomausacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbomausacActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbomausacActionPerformed

    private void cbovaiaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbovaiaoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbovaiaoActionPerformed

    private void btlsuasanphamchitietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlsuasanphamchitietActionPerformed
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc chắn muốn sửa sản phẩm chi tiết này không?",
            "Xác nhận sửa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                chiTietSanPham spct = readFormCTSP(); // Đọc dữ liệu từ form
                daoChitietsanpham.updateSPCT(spct);  // Gọi DAO để cập nhật
                JOptionPane.showMessageDialog(this, "Sửa sản phẩm chi tiết thành công!");
                fillTableSanphamChitiet();           // Cập nhật lại bảng
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi khi sửa: " + e.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sửa sản phẩm đã bị hủy.");
        }
    }//GEN-LAST:event_btlsuasanphamchitietActionPerformed

    private void tblchitietsanphambangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblchitietsanphambangMouseClicked
        // TODO add your handling code here:
          int selectedIndex = tblchitietsanphambang.getSelectedRow();
    if (selectedIndex < 0) return;

    txtmasanphamchitiet.setText(modelSPCT.getValueAt(selectedIndex, 1).toString());
    cbotensanpham.setSelectedItem(modelSPCT.getValueAt(selectedIndex, 2).toString());
    cbomausac.setSelectedItem(modelSPCT.getValueAt(selectedIndex, 3).toString());
    cbokichthuoc.setSelectedItem(modelSPCT.getValueAt(selectedIndex, 4).toString());
    cbothuonghieu.setSelectedItem(modelSPCT.getValueAt(selectedIndex, 5).toString());
    cboloaisanpham.setSelectedItem(modelSPCT.getValueAt(selectedIndex, 6).toString());
    cbocoao.setSelectedItem(modelSPCT.getValueAt(selectedIndex, 7).toString());
    cbotayao.setSelectedItem(modelSPCT.getValueAt(selectedIndex, 8).toString());
    cbovaiao.setSelectedItem(modelSPCT.getValueAt(selectedIndex, 9).toString());
    cbovatlieu.setSelectedItem(modelSPCT.getValueAt(selectedIndex, 10).toString());
    txtsoluong.setText(modelSPCT.getValueAt(selectedIndex, 11).toString());
    txtdongia.setText(modelSPCT.getValueAt(selectedIndex, 12).toString());
    
    String maQR = modelSPCT.getValueAt(selectedIndex, 1).toString();
    hienAnhQR(maQR);
    }//GEN-LAST:event_tblchitietsanphambangMouseClicked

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
            java.util.logging.Logger.getLogger(quetMaQR.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(quetMaQR.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(quetMaQR.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(quetMaQR.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                quetMaQR dialog = new quetMaQR(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btlsuasanphamchitiet;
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
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbqrcode;
    private javax.swing.JPanel panelcammeraQR;
    private javax.swing.JTable tblchitietsanphambang;
    private javax.swing.JTextField txtdongia;
    private javax.swing.JTextField txtmasanphamchitiet;
    private javax.swing.JTextField txtsoluong;
    // End of variables declaration//GEN-END:variables
}
