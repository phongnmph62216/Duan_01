/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package ui;

import DUAN1_SD20306.*;
import controller_banhang.banhangcontrollre;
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
import java.awt.event.ItemEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

/**
 *
 * @author admin
 */
public class BANG_BAN_HANG extends javax.swing.JInternalFrame implements banhangcontrollre {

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
    private DefaultTableModel modelGH;
    private DefaultTableModel modelSPCT;
    private DefaultTableModel modelHD;
    private TableRowSorter<DefaultTableModel> rowSorter;
    private List<chiTietSanPham> chiTietSanPhamlist;
    private List<loaisanpham> loaisanphamList;
    private List<coao> coaoList;
    private List<kichthuoc> kichthuocList;
    private List<mausac> mausacList;
    private List<tayao> tayaoList;
    private List<thuonghieu> thuonghieuList;
    private List<vaiao> vaiaoList;
    private List<vatlieu> vatlieuList;
    private List<SanPham> sanphamList;
private javax.swing.JComboBox<String> cbocoaoloc;
private javax.swing.JComboBox<String> cbotayaoloc;
private javax.swing.JComboBox<String> cbovaiaoloc;
    /**
     * Creates new form BAN_HANG
     */
    public BANG_BAN_HANG() {
        initComponents();
        this.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        BasicInternalFrameUI ui1 = (BasicInternalFrameUI) this.getUI();
        ui1.setNorthPane(null);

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

    // ✅ Gán modelSPCT đúng cách, hỗ trợ checkbox
    modelSPCT = new DefaultTableModel() ;

    // ✅ Thêm cột cho modelSPCT
    modelSPCT.addColumn("STT");
    modelSPCT.addColumn("Mã chi tiết");
    modelSPCT.addColumn("tên sản phẩm");
    modelSPCT.addColumn("loại sản phẩm");
    modelSPCT.addColumn("cổ áo");
    modelSPCT.addColumn("tay áo");
    modelSPCT.addColumn("vai áo");
    modelSPCT.addColumn("vật liệu");
    modelSPCT.addColumn("Số lượng");
    modelSPCT.addColumn("giá SP");
    tbldanhsachsanphamchitiet.setModel(modelSPCT); // ✅ Gán model vào bảng

    // Giữ nguyên model giỏ hàng như cũ (nếu muốn thêm checkbox thì nói nhé)
    modelGH = new DefaultTableModel() {
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        if (columnIndex == getColumnCount() - 1) {
            return Boolean.class; // ✅ Cột "Hành động" là checkbox
        }
        return String.class;
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return column == getColumnCount() - 1; // ✅ Chỉ cho tick ở cột cuối
    }
};
    modelGH.addColumn("STT");
    modelGH.addColumn("Mã chi tiết");
    modelGH.addColumn("tên sản phẩm");
    modelGH.addColumn("màu sắc");
    modelGH.addColumn("kích thước");
    modelGH.addColumn("thương hiệu");
    modelGH.addColumn("Số lượng ");
    modelGH.addColumn("giá SP");
    modelGH.addColumn("Thanh tiền");
    modelGH.addColumn("Hành động");
    tbldanhsachgiohang.setModel(modelGH);
    
    
    
    
   modelHD = new DefaultTableModel() {
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        if (columnIndex == getColumnCount() - 1) {
            return Boolean.class; // ✅ Cột "Hành động" là checkbox
        }
        return String.class;
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return column == getColumnCount() - 1; // ✅ Chỉ cho tick checkbox
    }
};

    modelHD.addColumn("STT");
    modelHD.addColumn("Mã hóa đơn");
    modelHD.addColumn("Mã nhân viên");
    modelHD.addColumn("Ngày tạo");
    modelHD.addColumn("Tổng SP");
    modelHD.addColumn("Trang thái");
    modelHD.addColumn("Hành động");
    tblhoadon.setModel(modelHD);
    
    
    
    
    

    // Load dữ liệu bảng
    fillTableSanphamChitiet();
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
                daoloaisanpham.fillByidLoaiSP(chitietsanpham.getId_loai_san_pham()).getTen_loai_san_pham(),
                daocoao.fillByidcoao(chitietsanpham.getId_co_ao()).getCo_ao(),
                daotayao.fillByidtayao(chitietsanpham.getId_tay_ao()).getTay_ao(),
                daovaiao.fillByidvaiao(chitietsanpham.getId_vai_ao()).getVai_ao(),
                daovatlieu.fillByidvatlieu(chitietsanpham.getId_vat_lieu()).getTen_vat_lieu(),
                chitietsanpham.getSo_luong_ton_kho(),
                dinhDangTienViet(chitietsanpham.getGia_nhap()),});
        }

        fillcomboboxCTSP();

    }

    private String dinhDangTienViet(BigDecimal soTien) {
        if (soTien == null) {
            return "0 VND";
        }

        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("vi", "VN"));
        symbols.setGroupingSeparator('.'); // Dấu ngăn cách hàng nghìn là dấu chấm

        DecimalFormat formatter = new DecimalFormat("#,###", symbols);
        return formatter.format(soTien) + " VND";
    }

    public void fillcomboboxCTSP() {

        this.coaoList = daocoao.fillAllcoao();
cbocoao.removeAllItems();
for (coao ca : coaoList) {
    cbocoao.addItem(ca.getCo_ao());
}

// Đổ dữ liệu tay áo
this.tayaoList = daotayao.fillAlltayao();
cbotayao.removeAllItems();
for (tayao ta : tayaoList) {
    cbotayao.addItem(ta.getTay_ao());
}

// Đổ dữ liệu vai áo
this.vaiaoList = daovaiao.fillAllvaiao();
cbovaiao.removeAllItems();
for (vaiao va : vaiaoList) {
    cbovaiao.addItem(va.getVai_ao());

    }
    }
    
    
    private void locSanPhamChiTietTheoBoLocThem() {
    List<chiTietSanPham> danhSachGoc = daoChitietsanpham.fillAllctsp();
    List<chiTietSanPham> danhSachLoc = new ArrayList<>();

    int indexCoAo = cbocoao.getSelectedIndex();
    int indexTayAo = cbotayao.getSelectedIndex();
    int indexVaiAo = cbovaiao.getSelectedIndex();

    for (chiTietSanPham ctsp : danhSachGoc) {
        boolean hopLe = true;

        if (indexCoAo >= 0 && coaoList != null && !coaoList.isEmpty()) {
            int idCoAo = coaoList.get(indexCoAo).getId();
            if (ctsp.getId_co_ao() != idCoAo) {
                hopLe = false;
            }
        }

        if (indexTayAo >= 0 && tayaoList != null && !tayaoList.isEmpty()) {
            int idTayAo = tayaoList.get(indexTayAo).getId();
            if (ctsp.getId_tay_ao() != idTayAo) {
                hopLe = false;
            }
        }

        if (indexVaiAo >= 0 && vaiaoList != null && !vaiaoList.isEmpty()) {
            int idVaiAo = vaiaoList.get(indexVaiAo).getId();
            if (ctsp.getId_vai_ao() != idVaiAo) {
                hopLe = false;
            }
        }

        if (hopLe) {
            danhSachLoc.add(ctsp);
        }
    }

    loadCTSPToTable(danhSachLoc); // đổ lại dữ liệu vào bảng
}
  
    
    private void loadCTSPToTable(List<chiTietSanPham> list) {
    modelSPCT.setRowCount(0);
    int stt = 1;

    for (chiTietSanPham ctsp : list) {
        modelSPCT.addRow(new Object[]{
            stt++,
            ctsp.getMa_chi_tiet_san_pham(),
            daoSanPham.fillByidSp(ctsp.getId_san_pham()).getTen_san_pham(),
            daoloaisanpham.fillByidLoaiSP(ctsp.getId_loai_san_pham()).getTen_loai_san_pham(),
            daocoao.fillByidcoao(ctsp.getId_co_ao()).getCo_ao(),
            daotayao.fillByidtayao(ctsp.getId_tay_ao()).getTay_ao(),
            daovaiao.fillByidvaiao(ctsp.getId_vai_ao()).getVai_ao(),
            daovatlieu.fillByidvatlieu(ctsp.getId_vat_lieu()).getTen_vat_lieu(),
            ctsp.getSo_luong_ton_kho(),
            dinhDangTienViet(ctsp.getGia_nhap())
        });
    }
}

    

    private BigDecimal chuyenChuoiThanhSo(String text) {
        try {
            String cleaned = text.replaceAll("[^\\d]", ""); // Xóa hết ký tự không phải số
            return new BigDecimal(cleaned);
        } catch (Exception e) {
            return BigDecimal.ZERO;
        }
    }

    private void timVaThemVaoGioHang(String maCTSP) {
        DefaultTableModel modelSPCT = (DefaultTableModel) tbldanhsachsanphamchitiet.getModel();

        for (int i = 0; i < modelSPCT.getRowCount(); i++) {
            String ma = modelSPCT.getValueAt(i, 1).toString(); // cột mã chi tiết
            if (ma.equals(maCTSP)) {
                tbldanhsachsanphamchitiet.setRowSelectionInterval(i, i);
                tbldanhsachsanphamchitiet.scrollRectToVisible(tbldanhsachsanphamchitiet.getCellRect(i, 0, true));

                // Gọi cùng logic double click để thêm vào giỏ
                themSPvaoGioTuBang(i);
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Không tìm thấy mã QR trong bảng sản phẩm.");
    }

    private void themSPvaoGioTuBang(int row) {
        String ten = tbldanhsachsanphamchitiet.getValueAt(row, 2).toString();
        String ma = tbldanhsachsanphamchitiet.getValueAt(row, 1).toString();
        int slton = Integer.parseInt(tbldanhsachsanphamchitiet.getValueAt(row, 8).toString());
        double dongia = Double.parseDouble(tbldanhsachsanphamchitiet.getValueAt(row, 9).toString());

        // Ví dụ mặc định số lượng = 1
        int soluong = 1;
        if (slton < soluong) {
            JOptionPane.showMessageDialog(this, "Sản phẩm hết hàng.");
            return;
        }

        // Trừ kho
        daoChitietsanpham.truSoLuongTonKho(ma, soluong);
        modelGH.addRow(new Object[]{ten, ma, soluong, dongia, soluong * dongia});
        fillTableSanphamChitiet();
    }

    public void xuLySauKhiQuetMa(String maSPCT) {
        for (int i = 0; i < modelSPCT.getRowCount(); i++) {
            String maTrongBang = modelSPCT.getValueAt(i, 1).toString(); // Cột mã chi tiết
            if (maSPCT.equalsIgnoreCase(maTrongBang)) {
                tbldanhsachsanphamchitiet.setRowSelectionInterval(i, i);

                // Tạo MouseEvent giả lập click 2 lần
                MouseEvent evt = new MouseEvent(
                        tbldanhsachsanphamchitiet, MouseEvent.MOUSE_CLICKED,
                        System.currentTimeMillis(), 0, 0, 0, 2, false
                );

                for (MouseListener listener : tbldanhsachsanphamchitiet.getMouseListeners()) {
                    listener.mouseClicked(evt);
                }

                break;
            }
        }
    }
    
   
     private void timKiemSanPhamChiTiet() {
        String tuKhoa = txttimkiem.getText().trim().toUpperCase();
        modelSPCT.setRowCount(0);

        List<chiTietSanPham> danhSachCTSP = daoChitietsanpham.fillAllctsp();
        int stt = 1;

        for (chiTietSanPham ct : danhSachCTSP) {
            String maCT = ct.getMa_chi_tiet_san_pham().toUpperCase();
            String tenSP = daoSanPham.fillByidSp(ct.getId_san_pham()).getTen_san_pham().toUpperCase();
            String mau = daomausac.fillByidmausac(ct.getId_mau()).getTen_mau().toUpperCase();
            String kichThuoc = daokichthuoc.fillByidkichthuoc(ct.getId_kich_thuoc()).getKich_thuoc().toUpperCase();
            String thuongHieu = daothuonghieu.fillByidthuonghieu(ct.getId_thuong_hieu()).getTen_thuong_hieu().toUpperCase();
            String loaiSP = daoloaisanpham.fillByidLoaiSP(ct.getId_loai_san_pham()).getTen_loai_san_pham().toUpperCase();
            String coAo = daocoao.fillByidcoao(ct.getId_co_ao()).getCo_ao().toUpperCase();
            String tayAo = daotayao.fillByidtayao(ct.getId_tay_ao()).getTay_ao().toUpperCase();
            String vaiAo = daovaiao.fillByidvaiao(ct.getId_vai_ao()).getVai_ao().toUpperCase();
            String vatLieu = daovatlieu.fillByidvatlieu(ct.getId_vat_lieu()).getTen_vat_lieu().toUpperCase();
            String soLuong = String.valueOf(ct.getSo_luong_ton_kho());
            String gia = ct.getGia_nhap().toPlainString();
            String trangThai = ct.isTrang_thai() ? "còn hàng" : "hết hàng";

            // Nếu từ khóa xuất hiện ở bất kỳ trường nào
            if (tuKhoa.isEmpty()
                    || maCT.contains(tuKhoa)
                    || tenSP.contains(tuKhoa)
                    || mau.contains(tuKhoa)
                    || kichThuoc.contains(tuKhoa)
                    || thuongHieu.contains(tuKhoa)
                    || loaiSP.contains(tuKhoa)
                    || coAo.contains(tuKhoa)
                    || tayAo.contains(tuKhoa)
                    || vaiAo.contains(tuKhoa)
                    || vatLieu.contains(tuKhoa)
                    || soLuong.contains(tuKhoa)
                    || gia.contains(tuKhoa)
                    || trangThai.toLowerCase().contains(tuKhoa)) {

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
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblhoadon = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbldanhsachgiohang = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        btlticktatca = new javax.swing.JButton();
        btlhuynuttick = new javax.swing.JButton();
        btlxoagiohang1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbldanhsachsanphamchitiet = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jButton8 = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel16 = new javax.swing.JLabel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jLabel17 = new javax.swing.JLabel();
        jTextField11 = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        jTextField12 = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        jTextField13 = new javax.swing.JTextField();
        jLabel20 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jTextField7 = new javax.swing.JTextField();
        jTextField8 = new javax.swing.JTextField();
        jTextField9 = new javax.swing.JTextField();
        jTextField14 = new javax.swing.JTextField();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        cbocoao = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        cbotayao = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        cbovaiao = new javax.swing.JComboBox<>();
        btlquetma = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        txttimkiem = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jCheckBox1 = new javax.swing.JCheckBox();

        setPreferredSize(new java.awt.Dimension(1120, 660));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("HÓA ĐƠN"));

        tblhoadon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã hóa đơn", "Mã nhân viên", "Ngày tạo", "Trạng thái"
            }
        ));
        jScrollPane4.setViewportView(tblhoadon);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jScrollPane4)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 102, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("GIỎ HÀNG"));

        tbldanhsachgiohang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã hóa đơn", "Mã nhân viên", "Ngày tạo", "Trạng thái", "Hành động"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Boolean.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tbldanhsachgiohang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbldanhsachgiohangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbldanhsachgiohang);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        btlticktatca.setBackground(new java.awt.Color(255, 153, 102));
        btlticktatca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/ALLCHECK.png"))); // NOI18N
        btlticktatca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlticktatcaActionPerformed(evt);
            }
        });

        btlhuynuttick.setBackground(new java.awt.Color(255, 153, 102));
        btlhuynuttick.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/DELETECHECK.png"))); // NOI18N
        btlhuynuttick.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlhuynuttickActionPerformed(evt);
            }
        });

        btlxoagiohang1.setBackground(new java.awt.Color(255, 153, 102));
        btlxoagiohang1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/xoa.png"))); // NOI18N
        btlxoagiohang1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlxoagiohang1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btlticktatca, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btlxoagiohang1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btlhuynuttick, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(10, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btlticktatca, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btlhuynuttick, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btlxoagiohang1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 681, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE))
                .addContainerGap())
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder("SẢN PHẨM"));

        tbldanhsachsanphamchitiet.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã SPCT", "Tên SP", "Màu sắc", "Chất liệu", "Kích cỡ", "Thương hiệu", "số lượng SP ", "Gia bán", "Hành động"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Boolean.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tbldanhsachsanphamchitiet.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbldanhsachsanphamchitietMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbldanhsachsanphamchitiet);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("ĐƠN HÀNG"));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin khách hàng"));

        jLabel1.setText("Mã KH:");

        jLabel2.setText("Tên KH:");

        jButton8.setBackground(new java.awt.Color(255, 153, 102));
        jButton8.setText("Chọn");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(12, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin đơn hàng"));

        jLabel3.setText("Ngày tạo:");

        jLabel4.setText("Mã HD:");

        jLabel5.setText("Ngày TT:");

        jLabel13.setText("Tên KH:");

        jLabel14.setText("Tổng tiền:");

        jLabel15.setText("HT thanh toán:");

        jComboBox1.setBackground(new java.awt.Color(255, 153, 102));
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel16.setText("Phiếu giảm giá:");

        jComboBox2.setBackground(new java.awt.Color(255, 153, 102));
        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel17.setText("Tiền Khách Đưa:");

        jTextField11.setEditable(false);

        jLabel18.setText("Tiền khách CK:");

        jTextField12.setEditable(false);
        jTextField12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField12ActionPerformed(evt);
            }
        });

        jLabel19.setText("Tiền thừa:");

        jTextField13.setEditable(false);
        jTextField13.setEnabled(false);
        jTextField13.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField13ActionPerformed(evt);
            }
        });

        jLabel20.setText("Tổng tiền:");

        jTextField5.setEditable(false);
        jTextField5.setBorder(null);
        jTextField5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField5ActionPerformed(evt);
            }
        });

        jTextField6.setEditable(false);
        jTextField6.setBorder(null);
        jTextField6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField6ActionPerformed(evt);
            }
        });

        jTextField7.setEditable(false);
        jTextField7.setBorder(null);
        jTextField7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField7ActionPerformed(evt);
            }
        });

        jTextField8.setEditable(false);
        jTextField8.setBorder(null);
        jTextField8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField8ActionPerformed(evt);
            }
        });

        jTextField9.setEditable(false);
        jTextField9.setBorder(null);
        jTextField9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField9ActionPerformed(evt);
            }
        });

        jTextField14.setEditable(false);
        jTextField14.setBorder(null);
        jTextField14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField14ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(255, 153, 102));
        jButton6.setForeground(new java.awt.Color(255, 0, 51));
        jButton6.setText("Hủy TT");

        jButton7.setBackground(new java.awt.Color(255, 153, 102));
        jButton7.setForeground(new java.awt.Color(255, 0, 0));
        jButton7.setText("Thanh toán");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel17)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField11, javax.swing.GroupLayout.DEFAULT_SIZE, 171, Short.MAX_VALUE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel18)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextField12))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel19)
                        .addGap(38, 38, 38)
                        .addComponent(jTextField13))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(17, 17, 17))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addGap(18, 18, 18)
                                .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                                    .addComponent(jLabel14)
                                    .addGap(43, 43, 43)
                                    .addComponent(jTextField9))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                                    .addComponent(jLabel13)
                                    .addGap(55, 55, 55)
                                    .addComponent(jTextField8))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel16)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel5)
                                        .addComponent(jLabel3))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jComboBox1, 0, 146, Short.MAX_VALUE)
                                        .addComponent(jTextField5)
                                        .addComponent(jTextField6)
                                        .addComponent(jTextField7)))))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel20)
                        .addGap(38, 38, 38)
                        .addComponent(jTextField14)))
                .addContainerGap())
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16))
                .addGap(12, 12, 12)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel17)
                    .addComponent(jTextField11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(jTextField13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel20)
                    .addComponent(jTextField14, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton6, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                    .addComponent(jButton7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        cbocoao.setBackground(new java.awt.Color(255, 153, 102));
        cbocoao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbocoao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cbocoaoMouseClicked(evt);
            }
        });
        cbocoao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbocoaoActionPerformed(evt);
            }
        });

        jLabel6.setText("Cổ áo:");

        jLabel7.setText("Tay áo:");

        cbotayao.setBackground(new java.awt.Color(255, 153, 102));
        cbotayao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbotayao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cbotayaoMouseClicked(evt);
            }
        });

        jLabel8.setText("Vai áo:");

        cbovaiao.setBackground(new java.awt.Color(255, 153, 102));
        cbovaiao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbovaiao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cbovaiaoMouseClicked(evt);
            }
        });

        btlquetma.setBackground(new java.awt.Color(255, 153, 102));
        btlquetma.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/qr-code.png"))); // NOI18N
        btlquetma.setText("Quét mã");
        btlquetma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlquetmaActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(255, 153, 102));
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/reset.png"))); // NOI18N
        jButton3.setText("Làm mới");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(255, 153, 102));
        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        jButton4.setText("Thêm hóa đơn");

        txttimkiem.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txttimkiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttimkiemActionPerformed(evt);
            }
        });
        txttimkiem.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txttimkiemKeyReleased(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setText("Tìm kiếm");

        jCheckBox1.setText("Tất cả");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(txttimkiem, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jCheckBox1)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 62, Short.MAX_VALUE)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbocoao, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(31, 31, 31)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(cbotayao, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(cbovaiao, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(25, 25, 25))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jButton4)
                        .addGap(18, 18, 18)
                        .addComponent(btlquetma, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton3)
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(12, 12, 12)))
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btlquetma, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel6)
                                .addComponent(jLabel7)
                                .addComponent(jLabel8)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cbocoao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbotayao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbovaiao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txttimkiem, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jCheckBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(12, 12, 12)))
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(41, 41, 41))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField12ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField12ActionPerformed

    private void jTextField13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField13ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField13ActionPerformed

    private void jTextField5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField5ActionPerformed

    private void jTextField6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField6ActionPerformed

    private void jTextField7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField7ActionPerformed

    private void jTextField8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField8ActionPerformed

    private void jTextField9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField9ActionPerformed

    private void jTextField14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField14ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField14ActionPerformed

    private void cbocoaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbocoaoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbocoaoActionPerformed

    private void tbldanhsachsanphamchitietMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbldanhsachsanphamchitietMouseClicked
        // TODO add your handling code here:
        int row = tbldanhsachsanphamchitiet.getSelectedRow();

        if (evt.getClickCount() == 2 && row != -1) {
            String maCTSP = modelSPCT.getValueAt(row, 1).toString();
            chiTietSanPham chitietsanpham = daoChitietsanpham.findByMaCTSP(maCTSP);
            if (chitietsanpham == null) {
                JOptionPane.showMessageDialog(this, "Không tìm thấy sản phẩm chi tiết!");
                return;
            }

            String tenSP = daoSanPham.fillByidSp(chitietsanpham.getId_san_pham()).getTen_san_pham();
            String mauSac = daomausac.fillByidmausac(chitietsanpham.getId_mau()).getTen_mau();
            String kichThuoc = daokichthuoc.fillByidkichthuoc(chitietsanpham.getId_kich_thuoc()).getKich_thuoc();
            String thuongHieu = daothuonghieu.fillByidthuonghieu(chitietsanpham.getId_thuong_hieu()).getTen_thuong_hieu();
            int soLuongTon = chitietsanpham.getSo_luong_ton_kho();
            BigDecimal giaNhap = chitietsanpham.getGia_nhap();

            String input = JOptionPane.showInputDialog(this, "Nhập số lượng cần mua:");
            if (input == null || input.trim().isEmpty()) {
                return;
            }

            int soLuongMua;
            try {
                soLuongMua = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Số lượng không hợp lệ!");
                return;
            }

            if (soLuongMua > soLuongTon) {
                JOptionPane.showMessageDialog(this, "Số lượng mua đã quá số lượng tồn!");
                return;
            } else if (soLuongMua <= 0) {
                JOptionPane.showMessageDialog(this, "Số lượng không được nhập âm!");
                return;
            }

            // === TRỪ SỐ LƯỢNG TRONG DATABASE ===
            boolean daTruTrongDB = daoChitietsanpham.truSoLuongTonKho(maCTSP, soLuongMua);
            if (!daTruTrongDB) {
                JOptionPane.showMessageDialog(this, "Không thể trừ số lượng trong CSDL. Có thể đã hết hàng.");
                return;
            }

            // === THÊM VÀO GIỎ HÀNG (tạm) ===
            BigDecimal thanhTien = giaNhap.multiply(new BigDecimal(soLuongMua));
            int sttGH = modelGH.getRowCount() + 1;
            modelGH.addRow(new Object[]{
                sttGH,
                maCTSP,
                tenSP,
                mauSac,
                kichThuoc,
                thuongHieu,
                soLuongMua,
                dinhDangTienViet(giaNhap),
                dinhDangTienViet(thanhTien)
            });

            // === CẬP NHẬT GIAO DIỆN: FILL LẠI BẢNG TỪ DATABASE ===
            fillTableSanphamChitiet();
        }
    }//GEN-LAST:event_tbldanhsachsanphamchitietMouseClicked

    private void btlquetmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlquetmaActionPerformed
        // TODO add your handling code here:
        this.showquetmabanhangJDialog((JFrame) SwingUtilities.getWindowAncestor(this));

        String maCTSP = quetmabanhang.resultQR;
        if (maCTSP != null) {
            // Giả lập click 2 lần vào dòng tìm thấy sau khi quét
            xuLySauKhiQuetMa(maCTSP);
            quetmabanhang.resultQR = null; // reset sau khi xử lý
        }
    }//GEN-LAST:event_btlquetmaActionPerformed

    private void txttimkiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttimkiemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttimkiemActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        // TODO add your handling code here:
        fillTableSanphamChitiet();
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void tbldanhsachgiohangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbldanhsachgiohangMouseClicked
        // TODO add your handling code here:
        int row = tbldanhsachgiohang.getSelectedRow();

        if (evt.getClickCount() == 2 && row != -1) {
            String maCTSP = modelGH.getValueAt(row, 1).toString();
            String tenSP = modelGH.getValueAt(row, 2).toString();
            int soLuongHienTai = Integer.parseInt(modelGH.getValueAt(row, 6).toString());
            BigDecimal giaNhap = chuyenChuoiThanhSo(modelGH.getValueAt(row, 7).toString());

            String input = JOptionPane.showInputDialog(this, "Nhập số lượng muốn thay đổi:");
            if (input == null || input.trim().isEmpty()) {
                return;
            }

            int soLuongThem;
            try {
                soLuongThem = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Số lượng không hợp lệ!");
                return;
            }

            if (soLuongThem <= 0) {
                JOptionPane.showMessageDialog(this, "Số lượng phải lớn hơn 0");
                return;
            }

            // Kiểm tra lại số lượng tồn kho hiện tại trong database
            chiTietSanPham ctsp = daoChitietsanpham.findByMaCTSP(maCTSP);
            int tonKho = ctsp.getSo_luong_ton_kho();
            if (soLuongThem > tonKho) {
                JOptionPane.showMessageDialog(this, "Số lượng vượt quá tồn kho hiện tại!");
                return;
            }

            JOptionPane.showMessageDialog(this, "thay dổi thành công!");
            // Cập nhật số lượng mới
            int soLuongMoi = soLuongHienTai + soLuongThem;
            BigDecimal thanhTienMoi = giaNhap.multiply(new BigDecimal(soLuongMoi));

            modelGH.setValueAt(soLuongMoi, row, 6); // Cập nhật số lượng
            modelGH.setValueAt(dinhDangTienViet(thanhTienMoi), row, 8); // Cập nhật thành tiền

            // Trừ số lượng trong database
            daoChitietsanpham.truSoLuongTonKho(maCTSP, soLuongThem);

            // Cập nhật lại bảng chi tiết sản phẩm
            fillTableSanphamChitiet();

        }
    }//GEN-LAST:event_tbldanhsachgiohangMouseClicked

    private void btlticktatcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlticktatcaActionPerformed
        // TODO add your handling code here:
         int result = JOptionPane.showConfirmDialog(
        this,
        "Bạn có chắc muốn tick tất cả sản phẩm trong giỏ hàng không?",
        "Xác nhận",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE
    );

    if (result == JOptionPane.YES_OPTION) {
        for (int i = 0; i < modelGH.getRowCount(); i++) {
            modelGH.setValueAt(true, i, modelGH.getColumnCount() - 1); // ✅ Tick checkbox
        }
        JOptionPane.showMessageDialog(this, "Đã tick tất cả sản phẩm!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(this, "Hành động bị huỷ.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }
    }//GEN-LAST:event_btlticktatcaActionPerformed

    private void btlhuynuttickActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlhuynuttickActionPerformed
        // TODO add your handling code here:
        int result = JOptionPane.showConfirmDialog(
        this,
        "Bạn có chắc muốn hủy toàn bộ các lựa chọn đã tick?",
        "Xác nhận hủy chọn",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE
    );

    if (result == JOptionPane.YES_OPTION) {
        for (int i = 0; i < modelGH.getRowCount(); i++) {
            modelGH.setValueAt(false, i, modelGH.getColumnCount() - 1); // ❌ Bỏ tick
        }
        JOptionPane.showMessageDialog(this, "Đã hủy toàn bộ tick.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(this, "Hành động bị huỷ.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
    }
    }//GEN-LAST:event_btlhuynuttickActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void btlxoagiohang1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlxoagiohang1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btlxoagiohang1ActionPerformed

    private void cbocoaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbocoaoMouseClicked
        // TODO add your handling code here:
        locSanPhamChiTietTheoBoLocThem();
      
    }//GEN-LAST:event_cbocoaoMouseClicked

    private void cbotayaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbotayaoMouseClicked
        // TODO add your handling code here:
   locSanPhamChiTietTheoBoLocThem();
    }//GEN-LAST:event_cbotayaoMouseClicked

    private void cbovaiaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbovaiaoMouseClicked
        // TODO add your handling code here:
        locSanPhamChiTietTheoBoLocThem();
    }//GEN-LAST:event_cbovaiaoMouseClicked

    private void txttimkiemKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txttimkiemKeyReleased
        // TODO add your handling code here:
          timKiemSanPhamChiTiet();
    }//GEN-LAST:event_txttimkiemKeyReleased


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btlhuynuttick;
    private javax.swing.JButton btlquetma;
    private javax.swing.JButton btlticktatca;
    private javax.swing.JButton btlxoagiohang1;
    private javax.swing.JComboBox<String> cbocoao;
    private javax.swing.JComboBox<String> cbotayao;
    private javax.swing.JComboBox<String> cbovaiao;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField12;
    private javax.swing.JTextField jTextField13;
    private javax.swing.JTextField jTextField14;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JTextField jTextField9;
    private javax.swing.JTable tbldanhsachgiohang;
    private javax.swing.JTable tbldanhsachsanphamchitiet;
    private javax.swing.JTable tblhoadon;
    private javax.swing.JTextField txttimkiem;
    // End of variables declaration//GEN-END:variables
}
