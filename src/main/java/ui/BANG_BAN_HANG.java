/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package ui;

import DUAN1_SD20306.*;
import class_ma_TU_sinh.matusinh_hoadon;
import class_ma_TU_sinh.thanhtoantusinh;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.BarcodeQRCode;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import controller_banhang.banhangcontrollre;
import dao.SessionData;
import static dao.SessionData.saveGioHangToFile;
import dao.hoadonchitietdao;
import dao.hoadondao;
import dao.phieu_giam_giadao;
import entity.SanPham;
import entity.chiTietSanPham;
import entity.chitietgiohang;
import entity.coao;
import entity.hoadon;
import entity.hoadonchitiet;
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
import java.awt.Desktop;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import util.XAuth;
import util.XJdbc;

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
    private DefaultTableModel modelTTSP;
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

    /**
     * Creates new form BAN_HANG
     */
    public BANG_BAN_HANG() {
        initComponents();
        SwingUtilities.invokeLater(() -> {
            lbcoao.requestFocusInWindow();
        });
        SessionData.maHDdangChon = null;
        addMoneyFieldListeners();
        xuLyHoaDonHetHan();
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

        txttimkiem.setText("Tìm kiếm mã SPCT,tên SP,giá cả,số lượng......");
        txttimkiem.setForeground(java.awt.Color.GRAY);
        modelSPCT = new DefaultTableModel();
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
        tbldanhsachsanphamchitiet.setModel(modelSPCT);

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

        SwingUtilities.invokeLater(() -> {
            lbmakh.requestFocusInWindow();
        });

        cbohinhthucthanhtoan.removeAllItems();
        cbohinhthucthanhtoan.addItem("Tiền mặt");
        cbohinhthucthanhtoan.addItem("Chuyển khoản");
        cbohinhthucthanhtoan.addItem("Khác");

        cbophieugiamgia.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                tongTatCa();
            }
        });
        SessionData.loadGioHangFromFile();

        capNhatTongTien();

        loadPhieuGiamGia();
        fillTableSanphamChitiet();
        loadKhachHangMacDinh();
        filltablehodon();

        txttenkh.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                sync();
            }

            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                sync();
            }

            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                sync();
            }

            private void sync() {
                txttenkhachhang.setText(txttenkh.getText());
            }
        });

        javax.swing.event.DocumentListener tienListener = new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                tinhTienThua();
            }

            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                tinhTienThua();
            }

            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                tinhTienThua();
            }
        };
        txttienkhachdua.getDocument().addDocumentListener(tienListener);
        txttienkhachchuyenkhoan.getDocument().addDocumentListener(tienListener);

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

    private void timKiemSanPhamChiTiet() {
        String tuKhoa = txttimkiem.getText().trim().toUpperCase();
        modelSPCT.setRowCount(0);

        List<chiTietSanPham> danhSachCTSP = daoChitietsanpham.fillAllctsp();
        int stt = 1;

        for (chiTietSanPham ct : danhSachCTSP) {
            String maCT = ct.getMa_chi_tiet_san_pham().toUpperCase();
            String tenSP = daoSanPham.fillByidSp(ct.getId_san_pham()).getTen_san_pham().toUpperCase();
//            String mau = daomausac.fillByidmausac(ct.getId_mau()).getTen_mau().toUpperCase();
//            String kichThuoc = daokichthuoc.fillByidkichthuoc(ct.getId_kich_thuoc()).getKich_thuoc().toUpperCase();
//            String thuongHieu = daothuonghieu.fillByidthuonghieu(ct.getId_thuong_hieu()).getTen_thuong_hieu().toUpperCase();
            String loaiSP = daoloaisanpham.fillByidLoaiSP(ct.getId_loai_san_pham()).getTen_loai_san_pham().toUpperCase();
            String coAo = daocoao.fillByidcoao(ct.getId_co_ao()).getCo_ao().toUpperCase();
            String tayAo = daotayao.fillByidtayao(ct.getId_tay_ao()).getTay_ao().toUpperCase();
            String vaiAo = daovaiao.fillByidvaiao(ct.getId_vai_ao()).getVai_ao().toUpperCase();
            String vatLieu = daovatlieu.fillByidvatlieu(ct.getId_vat_lieu()).getTen_vat_lieu().toUpperCase();
            String soLuong = String.valueOf(ct.getSo_luong_ton_kho());
            String gia = ct.getGia_nhap().toPlainString();
//            String trangThai = ct.isTrang_thai() ? "còn hàng" : "hết hàng";

            // Nếu từ khóa xuất hiện ở bất kỳ trường nào
            if (tuKhoa.isEmpty()
                    || maCT.contains(tuKhoa)
                    || tenSP.contains(tuKhoa)
                    //                    || mau.contains(tuKhoa)
                    //                    || kichThuoc.contains(tuKhoa)
                    //                    || thuongHieu.contains(tuKhoa)
                    || loaiSP.contains(tuKhoa)
                    || coAo.contains(tuKhoa)
                    || tayAo.contains(tuKhoa)
                    || vaiAo.contains(tuKhoa)
                    || vatLieu.contains(tuKhoa)
                    || soLuong.contains(tuKhoa)
                    || gia.contains(tuKhoa) //                    || trangThai.toLowerCase().contains(tuKhoa)
                    ) {

                modelSPCT.addRow(new Object[]{
                    stt++,
                    maCT,
                    tenSP,
                    //                    mau,
                    //                    kichThuoc,
                    //                    thuongHieu,
                    loaiSP,
                    coAo,
                    tayAo,
                    vaiAo,
                    vatLieu,
                    ct.getSo_luong_ton_kho(),
                    ct.getGia_nhap(), //                    trangThai
                });
            }
        }
    }

    public void fillTableSanphamChitiet() {
        modelSPCT.setRowCount(0);

        List<chiTietSanPham> chitietsanphams = daoChitietsanpham.fillAllctsp();
        DefaultTableModel model = (DefaultTableModel) tbldanhsachsanphamchitiet.getModel();
        model.setRowCount(0);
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
        for (vaiao va  : vaiaoList) {
            cbovaiao.addItem(va.getVai_ao());

        }
    }

    private BigDecimal chuyenChuoiThanhSo(String text) {
        if (text == null || text.trim().isEmpty()) {
            return BigDecimal.ZERO;
        }
        try {
            // Xoá VND, dấu phẩy, khoảng trắng
            String cleaned = text.replace("VND", "")
                    .replace("₫", "")
                    .replaceAll("[^\\d.,]", "") // bỏ ký tự không phải số
                    .replace(".", "") // bỏ dấu chấm (ngăn cách hàng nghìn)
                    .replace(",", "."); // nếu có dấu phẩy, chuyển thành dấu thập phân
            return new BigDecimal(cleaned);
        } catch (NumberFormatException e) {
            System.err.println("Không chuyển được: " + text);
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

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbldanhsachgiohang = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        btlticktatca = new javax.swing.JButton();
        btlhuynuttick = new javax.swing.JButton();
        btlxoagiohang1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbldanhsachsanphamchitiet = new javax.swing.JTable();
        txttimkiem = new javax.swing.JTextField();
        jCheckBox1 = new javax.swing.JCheckBox();
        lbcoao = new javax.swing.JLabel();
        cbocoao = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        cbotayao = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        cbovaiao = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        lbmakh = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtmakh = new javax.swing.JTextField();
        txttenkh = new javax.swing.JTextField();
        btnchonkhachhang = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        cbophieugiamgia = new javax.swing.JComboBox<>();
        jLabel16 = new javax.swing.JLabel();
        cbohinhthucthanhtoan = new javax.swing.JComboBox<>();
        jLabel17 = new javax.swing.JLabel();
        txttienkhachdua = new javax.swing.JTextField();
        jLabel18 = new javax.swing.JLabel();
        txttienkhachchuyenkhoan = new javax.swing.JTextField();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        txtmahoadon = new javax.swing.JTextField();
        txtngaytao = new javax.swing.JTextField();
        txtngaythanhtoan = new javax.swing.JTextField();
        txttenkhachhang = new javax.swing.JTextField();
        txttongtien = new javax.swing.JTextField();
        txttongtientatca = new javax.swing.JTextField();
        btnhuythanhtoan = new javax.swing.JButton();
        btnthanhtoan = new javax.swing.JButton();
        jLabel21 = new javax.swing.JLabel();
        txtmanhanvien = new javax.swing.JTextField();
        txttienthua = new javax.swing.JTextField();
        lbphieugiamgiatotnhat = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        txttiengiam = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblhoadon = new javax.swing.JTable();
        txtthemhoadon = new javax.swing.JButton();
        btlquetma = new javax.swing.JButton();

        setPreferredSize(new java.awt.Dimension(1120, 660));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("GIỎ HÀNG"));

        tbldanhsachgiohang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã SPCT", "Tên SP", "Màu sắc", "Chất liệu", "Size", "Số lượng ", "Giá bán", "Thành Tiền", "Xóa"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Boolean.class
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
        jScrollPane3.setViewportView(tbldanhsachgiohang);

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
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btlxoagiohang1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btlhuynuttick, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btlticktatca, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btlticktatca, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btlhuynuttick, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btlxoagiohang1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(10, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
            .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder("SẢN PHẨM"));

        tbldanhsachsanphamchitiet.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã SPCT", "Tên SP", "Màu sắc", "Chất liệu", "Kích cỡ", "Thương hiệu", "số lượng SP ", "Gia bán"
            }
        ));
        tbldanhsachsanphamchitiet.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbldanhsachsanphamchitietMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbldanhsachsanphamchitiet);

        txttimkiem.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txttimkiem.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txttimkiemFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txttimkiemFocusLost(evt);
            }
        });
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

        jCheckBox1.setText("Tất cả");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });

        lbcoao.setText("Cổ áo:");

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

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jScrollPane2)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(txttimkiem, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jCheckBox1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbcoao, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbocoao, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbotayao, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbovaiao, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txttimkiem, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jCheckBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbcoao)
                    .addComponent(cbocoao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(cbotayao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(cbovaiao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("ĐƠN HÀNG"));

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin khách hàng"));

        lbmakh.setText("Mã KH:");

        jLabel2.setText("Tên KH:");

        txtmakh.setEditable(false);
        txtmakh.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        txttenkh.setEditable(false);
        txttenkh.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        btnchonkhachhang.setBackground(new java.awt.Color(255, 153, 102));
        btnchonkhachhang.setText("Chọn");
        btnchonkhachhang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnchonkhachhangActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(lbmakh)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtmakh, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnchonkhachhang))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txttenkh, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbmakh)
                    .addComponent(txtmakh, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnchonkhachhang, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txttenkh, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addContainerGap(8, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder("Thông tin đơn hàng"));

        jLabel3.setText("Ngày tạo:");

        jLabel4.setText("Mã HD:");

        jLabel5.setText("Ngày TT:");

        jLabel13.setText("Tên KH:");

        jLabel14.setText("Thành tiền:");

        jLabel15.setText("HT thanh toán:");

        cbophieugiamgia.setBackground(new java.awt.Color(255, 153, 102));
        cbophieugiamgia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbophieugiamgia.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cbophieugiamgiaMouseClicked(evt);
            }
        });
        cbophieugiamgia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbophieugiamgiaActionPerformed(evt);
            }
        });

        jLabel16.setText("Phiếu giảm giá:");

        cbohinhthucthanhtoan.setBackground(new java.awt.Color(255, 153, 102));
        cbohinhthucthanhtoan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbohinhthucthanhtoan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbohinhthucthanhtoanActionPerformed(evt);
            }
        });

        jLabel17.setText("Tiền Khách Đưa:");

        txttienkhachdua.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        jLabel18.setText("Tiền khách CK:");

        txttienkhachchuyenkhoan.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txttienkhachchuyenkhoan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttienkhachchuyenkhoanActionPerformed(evt);
            }
        });

        jLabel19.setText("Tiền thừa:");

        jLabel20.setText("Tổng tiền:");

        txtmahoadon.setEditable(false);
        txtmahoadon.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtmahoadon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmahoadonActionPerformed(evt);
            }
        });

        txtngaytao.setEditable(false);
        txtngaytao.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtngaytao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtngaytaoActionPerformed(evt);
            }
        });

        txtngaythanhtoan.setEditable(false);
        txtngaythanhtoan.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtngaythanhtoan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtngaythanhtoanActionPerformed(evt);
            }
        });

        txttenkhachhang.setEditable(false);
        txttenkhachhang.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txttenkhachhang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttenkhachhangActionPerformed(evt);
            }
        });

        txttongtien.setEditable(false);
        txttongtien.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txttongtien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttongtienActionPerformed(evt);
            }
        });

        txttongtientatca.setEditable(false);
        txttongtientatca.setBackground(new java.awt.Color(255, 255, 255));
        txttongtientatca.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txttongtientatca.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txttongtientatca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttongtientatcaActionPerformed(evt);
            }
        });

        btnhuythanhtoan.setBackground(new java.awt.Color(255, 153, 102));
        btnhuythanhtoan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnhuythanhtoan.setText("Hủy TT");
        btnhuythanhtoan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnhuythanhtoanActionPerformed(evt);
            }
        });

        btnthanhtoan.setBackground(new java.awt.Color(255, 153, 102));
        btnthanhtoan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnthanhtoan.setText("Thanh toán");
        btnthanhtoan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnthanhtoanActionPerformed(evt);
            }
        });

        jLabel21.setText("Mã NV");

        txtmanhanvien.setEditable(false);
        txtmanhanvien.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtmanhanvien.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmanhanvienActionPerformed(evt);
            }
        });

        txttienthua.setEditable(false);
        txttienthua.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txttienthua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttienthuaActionPerformed(evt);
            }
        });

        lbphieugiamgiatotnhat.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lbphieugiamgiatotnhat.setForeground(new java.awt.Color(255, 51, 0));
        lbphieugiamgiatotnhat.setText("jLabel1");

        jLabel22.setText("Tiền giảm:");

        txttiengiam.setEditable(false);
        txttiengiam.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txttiengiam.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttiengiamActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(btnhuythanhtoan, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnthanhtoan, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel21)
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lbphieugiamgiatotnhat, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel16)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel5)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel14)
                                        .addComponent(jLabel13))
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txttongtien)
                                        .addComponent(cbophieugiamgia, 0, 146, Short.MAX_VALUE)
                                        .addComponent(txtmahoadon)
                                        .addComponent(txtngaytao)
                                        .addComponent(txtngaythanhtoan)
                                        .addComponent(txtmanhanvien)
                                        .addComponent(txttenkhachhang)))))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel17)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txttienkhachdua, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel18)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txttienkhachchuyenkhoan, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                                    .addComponent(jLabel20)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txttongtientatca, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                                    .addComponent(jLabel19)
                                    .addGap(36, 36, 36)
                                    .addComponent(txttienthua, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel15)
                                    .addComponent(jLabel22))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txttiengiam, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cbohinhthucthanhtoan, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtmahoadon, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtngaytao, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtngaythanhtoan, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21)
                    .addComponent(txtmanhanvien, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txttenkhachhang, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txttongtien, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel14))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(cbophieugiamgia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbphieugiamgiatotnhat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(cbohinhthucthanhtoan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22)
                    .addComponent(txttiengiam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(txttienkhachdua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel18)
                    .addComponent(txttienkhachchuyenkhoan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(txttienthua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel20)
                    .addComponent(txttongtientatca, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnhuythanhtoan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnthanhtoan, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 8, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("HÓA ĐƠN"));

        tblhoadon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "STT", "Mã hóa đơn", "Mã nhân viên", "Ngày tạo", "Tổng sp", "Trạng thái"
            }
        ));
        tblhoadon.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblhoadonMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblhoadon);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 99, Short.MAX_VALUE)
                .addContainerGap())
        );

        txtthemhoadon.setBackground(new java.awt.Color(255, 153, 102));
        txtthemhoadon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        txtthemhoadon.setText("Thêm hóa đơn");
        txtthemhoadon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtthemhoadonActionPerformed(evt);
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

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(3, 3, 3))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(txtthemhoadon)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btlquetma, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(113, 113, 113))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtthemhoadon, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btlquetma, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(42, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txttienkhachchuyenkhoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttienkhachchuyenkhoanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttienkhachchuyenkhoanActionPerformed

    private void txtmahoadonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmahoadonActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmahoadonActionPerformed

    private void txtngaytaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtngaytaoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtngaytaoActionPerformed

    private void txtngaythanhtoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtngaythanhtoanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtngaythanhtoanActionPerformed

    private void txttenkhachhangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttenkhachhangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttenkhachhangActionPerformed

    private void txttongtienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttongtienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttongtienActionPerformed

    private void txttongtientatcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttongtientatcaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttongtientatcaActionPerformed

    private void tbldanhsachsanphamchitietMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbldanhsachsanphamchitietMouseClicked
        // TODO add your handling code here:
        chonPhieuGiamGiaTotNhat();
        int row = tbldanhsachsanphamchitiet.getSelectedRow();

        if (evt.getClickCount() == 2 && row != -1) {
            if (SessionData.maHDdangChon == null || SessionData.maHDdangChon.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn trước!");
                return;
            }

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
            }
            if (soLuongMua <= 0) {
                JOptionPane.showMessageDialog(this, "Số lượng không được âm!");
                return;
            }

            boolean daTruTrongDB = daoChitietsanpham.truSoLuongTonKho(maCTSP, soLuongMua);
            if (!daTruTrongDB) {
                JOptionPane.showMessageDialog(this, "Không thể trừ số lượng trong CSDL.");
                return;
            }

            DefaultTableModel gioHang = SessionData.gioHangMap.get(SessionData.maHDdangChon);
            if (gioHang == null) {
                gioHang = new DefaultTableModel(new Object[]{
                    "STT", "Mã CTSP", "Tên SP", "Màu sắc", "Kích thước", "Thương hiệu", "Số lượng", "Đơn giá", "Thành tiền"
                }, 0);
                SessionData.gioHangMap.put(SessionData.maHDdangChon, gioHang);
            }

            BigDecimal thanhTien = giaNhap.multiply(new BigDecimal(soLuongMua));
            boolean found = false;

            for (int i = 0; i < gioHang.getRowCount(); i++) {
                String maCTSPGH = gioHang.getValueAt(i, 1).toString();
                if (maCTSPGH.equals(maCTSP)) {
                    // Sản phẩm đã có trong giỏ hàng, cộng dồn số lượng
                    int soLuongCu = Integer.parseInt(gioHang.getValueAt(i, 6).toString());
                    int soLuongMoi = soLuongCu + soLuongMua;
                    gioHang.setValueAt(soLuongMoi, i, 6);
                    gioHang.setValueAt(dinhDangTienViet(giaNhap.multiply(new BigDecimal(soLuongMoi))), i, 8);
                    found = true;
                    break;
                }
            }

            if (!found) {
                // Sản phẩm chưa có trong giỏ hàng, thêm mới
                int sttGH = gioHang.getRowCount() + 1;
                gioHang.addRow(new Object[]{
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
            }

            // 8. Luôn cập nhật lại bảng giỏ hàng hiển thị
            modelGH.setRowCount(0);
            for (int i = 0; i < gioHang.getRowCount(); i++) {
                Vector rowData = (Vector) gioHang.getDataVector().get(i);
                modelGH.addRow(rowData.toArray());
            }

            // 9. Lưu giỏ hàng, làm mới bảng sản phẩm, hóa đơn, tổng tiền
            SessionData.saveGioHangToFile();
            fillTableSanphamChitiet();
            filltablehodon();
            capNhatTongTien();
        }
    }//GEN-LAST:event_tbldanhsachsanphamchitietMouseClicked

    private void tbldanhsachgiohangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbldanhsachgiohangMouseClicked
        // TODO add your handling code here:
        chonPhieuGiamGiaTotNhat();
        int row = tbldanhsachgiohang.getSelectedRow();

        if (evt.getClickCount() == 2 && row != -1) {
            if (SessionData.maHDdangChon == null) {
                return;
            }

            DefaultTableModel gioHang = SessionData.gioHangMap.get(SessionData.maHDdangChon);
            if (gioHang == null) {
                return;
            }

            String maCTSP = modelGH.getValueAt(row, 1).toString();
            int soLuongHienTai = Integer.parseInt(modelGH.getValueAt(row, 6).toString());
            BigDecimal giaNhap = chuyenChuoiThanhSo(modelGH.getValueAt(row, 7).toString());

            String input = JOptionPane.showInputDialog(this, "Nhập số lượng mới:");
            if (input == null || input.trim().isEmpty()) {
                return;
            }

            int soLuongMoi;
            try {
                soLuongMoi = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Số lượng không hợp lệ!");
                return;
            }

            if (soLuongMoi <= 0) {
                JOptionPane.showMessageDialog(this, "Số lượng phải lớn hơn 0");
                return;
            }

            int chenhLech = soLuongMoi - soLuongHienTai;

            chiTietSanPham ctsp = daoChitietsanpham.findByMaCTSP(maCTSP);
            int tonKho = ctsp.getSo_luong_ton_kho();

            if (chenhLech > 0) {
                if (chenhLech > tonKho) {
                    JOptionPane.showMessageDialog(this, "Số lượng vượt quá tồn kho hiện tại!");
                    return;
                }
                daoChitietsanpham.truSoLuongTonKho(maCTSP, chenhLech);
            } else if (chenhLech < 0) {
                daoChitietsanpham.congSoLuongTonKho(maCTSP, -chenhLech);
            }

            BigDecimal thanhTienMoi = giaNhap.multiply(new BigDecimal(soLuongMoi));

            gioHang.setValueAt(soLuongMoi, row, 6);
            gioHang.setValueAt(dinhDangTienViet(thanhTienMoi), row, 8);

            // Lưu lại file
            saveGioHangToFile();

            // Cập nhật bảng
            modelGH.setRowCount(0);
            for (int i = 0; i < gioHang.getRowCount(); i++) {
                Vector rowData = (Vector) gioHang.getDataVector().get(i);
                modelGH.addRow(rowData.toArray());
            }
            capNhatTongTien();
            fillTableSanphamChitiet();
            filltablehodon();
    }//GEN-LAST:event_tbldanhsachgiohangMouseClicked
        }
    private void btnchonkhachhangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnchonkhachhangActionPerformed
        // TODO add your handling code here:
        Point buttonLocation = btnchonkhachhang.getLocationOnScreen();

        // Tạo và hiển thị JDialog tại vị trí nút
        chonkhachhangjdialog dialog = new chonkhachhangjdialog(null, true);
        dialog.setAlwaysOnTop(true);               // luôn nổi lên trên
        dialog.setLocationRelativeTo(null);        // canh giữa màn hình
        dialog.setVisible(true);

// Lấy dữ liệu khách hàng sau khi dialog đóng
        String maKH = dialog.getMaKH();
        String tenKH = dialog.getTenKH();

        if (maKH != null && !maKH.trim().isEmpty()) {
            txtmakh.setText(maKH);
            txttenkh.setText(tenKH);
        } else {
            // ✅ Nếu không chọn khách hàng → gán mặc định
            loadKhachHangMacDinh();
        }
    }//GEN-LAST:event_btnchonkhachhangActionPerformed

    private void tblhoadonMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblhoadonMouseClicked
        // TODO add your handling code here:
        int row = tblhoadon.getSelectedRow();
        if (row != -1) {
            SessionData.maHDdangChon = tblhoadon.getValueAt(row, 1).toString();

            DefaultTableModel model = SessionData.gioHangMap.get(SessionData.maHDdangChon);
            if (model != null) {
                modelGH.setRowCount(0);
                for (int i = 0; i < model.getRowCount(); i++) {
                    Vector rowData = (Vector) model.getDataVector().get(i);
                    modelGH.addRow(rowData.toArray());
                }
            } else {
                modelGH.setRowCount(0);
            }
        }
        if (row >= 0) {
            String maHD = tblhoadon.getValueAt(row, 1).toString(); // giả sử cột 1 là mã hóa đơn
            fillThongTinHoaDon(maHD);
        }

        capNhatTongTien();
    }//GEN-LAST:event_tblhoadonMouseClicked

    private void btlquetmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlquetmaActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc chắn muốn quét mã không?",
                "Xác nhận quét mã",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return; // Thoát nếu chọn "Không"
        }
        this.showquetmabanhangJDialog((JFrame) SwingUtilities.getWindowAncestor(this));

        String maCTSP = quetmabanhang.resultQR;
        if (maCTSP != null) {
            // Giả lập click 2 lần vào dòng tìm thấy sau khi quét
            xuLySauKhiQuetMa(maCTSP);
            quetmabanhang.resultQR = null; // reset sau khi xử lý
        }
    }//GEN-LAST:event_btlquetmaActionPerformed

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

    private void btlxoagiohang1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlxoagiohang1ActionPerformed
        // TODO add your handling code here:
        xoaSanPhamKhoiGioHang();

    }//GEN-LAST:event_btlxoagiohang1ActionPerformed

    private void txttimkiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttimkiemActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_txttimkiemActionPerformed

    private void txttimkiemKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txttimkiemKeyReleased
        // TODO add your handling code here:
        timKiemSanPhamChiTiet();
    }//GEN-LAST:event_txttimkiemKeyReleased

    private void cbocoaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbocoaoMouseClicked
        // TODO add your handling code here:
        locSanPhamChiTietTheoBoLocThem();

    }//GEN-LAST:event_cbocoaoMouseClicked

    private void cbocoaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbocoaoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbocoaoActionPerformed

    private void cbotayaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbotayaoMouseClicked
        // TODO add your handling code here:
        locSanPhamChiTietTheoBoLocThem();
    }//GEN-LAST:event_cbotayaoMouseClicked

    private void cbovaiaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbovaiaoMouseClicked
        // TODO add your handling code here:
        locSanPhamChiTietTheoBoLocThem();
    }//GEN-LAST:event_cbovaiaoMouseClicked

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        // TODO add your handling code here:
        fillTableSanphamChitiet();
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void txtthemhoadonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtthemhoadonActionPerformed
        // TODO add your handling code here:
        chonPhieuGiamGiaTotNhat();
        DefaultTableModel model = (DefaultTableModel) tblhoadon.getModel();
        int soDongTrenBang = model.getRowCount();

        if (soDongTrenBang >= 10) {
            JOptionPane.showMessageDialog(this, "Chỉ được thêm tối đa 10 hóa đơn trong bảng!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc chắn muốn thêm không?",
                "Xác nhận thêm",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm != JOptionPane.YES_OPTION) {
            return; // Thoát nếu chọn "Không"
        }

        hoadondao dao = new hoadondao();
        hoadon hd = new hoadon();

        String maHD = matusinh_hoadon.generatehoadon();
        hd.setMa_hoa_don(maHD);
        hd.setId_nhan_vien(XAuth.user.getId());
        hd.setNgay_tao(new Date());
        hd.setTrang_thai_don_hang("Chờ thanh toán");

        dao.taohd(hd);

        DefaultTableModel modelMoi = new DefaultTableModel(new Object[]{
            "STT", "Mã CTSP", "Tên SP", "Màu sắc", "Kích thước", "Thương hiệu", "Số lượng", "Đơn giá", "Thành tiền"
        }, 0);

        SessionData.gioHangMap.put(maHD, modelMoi);

        filltablehodon();
        if (tblhoadon.getRowCount() > 0) {
            tblhoadon.setRowSelectionInterval(0, 0); // chọn dòng đầu
            tblhoadon.scrollRectToVisible(tblhoadon.getCellRect(0, 0, true));
            fillThongTinHoaDon(maHD);
            // ✅ Cập nhật hóa đơn đang chọn
            SessionData.maHDdangChon = tblhoadon.getValueAt(0, 1).toString();

            // ✅ Cập nhật giỏ hàng tương ứng
            DefaultTableModel gioHang = SessionData.gioHangMap.get(SessionData.maHDdangChon);
            if (gioHang != null) {
                modelGH.setRowCount(0);
                for (int i = 0; i < gioHang.getRowCount(); i++) {
                    Vector rowData = (Vector) gioHang.getDataVector().get(i);
                    modelGH.addRow(rowData.toArray());
                }
            } else {
                modelGH.setRowCount(0);
            }
        }

    }//GEN-LAST:event_txtthemhoadonActionPerformed

    private void txtmanhanvienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmanhanvienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmanhanvienActionPerformed

    private void txttienthuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttienthuaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttienthuaActionPerformed

    private void cbophieugiamgiaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbophieugiamgiaMouseClicked
        // TODO add your handling code here:


    }//GEN-LAST:event_cbophieugiamgiaMouseClicked

    private void cbophieugiamgiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbophieugiamgiaActionPerformed
        // TODO add your handling code here:
        isUserSelectingPhieu = true;
        lbphieugiamgiatotnhat.setText(""); 
        tongTatCa();
        isUserSelectingPhieu = false;
    }//GEN-LAST:event_cbophieugiamgiaActionPerformed

    private void btnthanhtoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnthanhtoanActionPerformed
        // TODO add your handling code here:
        BigDecimal tongPhaiTra = chuyenChuoiThanhSo(txttongtientatca.getText());
        BigDecimal tienMat = chuyenChuoiThanhSo(txttienkhachdua.getText());
        BigDecimal ck = chuyenChuoiThanhSo(txttienkhachchuyenkhoan.getText());
        BigDecimal tongKhachTra = tienMat.add(ck);

        if (tongKhachTra.compareTo(tongPhaiTra) < 0) {
            JOptionPane.showMessageDialog(this, "Khách trả chưa đủ tiền! Không thể thanh toán.");
            return;
        }

        String item = cbophieugiamgia.getSelectedItem() != null ? cbophieugiamgia.getSelectedItem().toString() : "";
        if (!item.equalsIgnoreCase("Không áp dụng") && danhSachPhieu.containsKey(item)) {
            Map<String, Object> data = danhSachPhieu.get(item);
            BigDecimal dieuKien = (BigDecimal) data.get("dieu_kien");
            Date ngayBatDau = (Date) data.get("ngay_bat_dau");
            Date ngayKetThuc = (Date) data.get("ngay_ket_thuc");
            BigDecimal tong = parseMoney(txttongtien.getText());
            Date now = new Date();

            if ((dieuKien != null && tong.compareTo(dieuKien) < 0)
                    || (ngayBatDau != null && now.before(ngayBatDau))
                    || (ngayKetThuc != null && now.after(ngayKetThuc))) {
                JOptionPane.showMessageDialog(this, "Phiếu giảm giá không còn hợp lệ. Vui lòng chọn phiếu khác!");
                cbophieugiamgia.setSelectedIndex(0);
                tongTatCa();
                return;
            }
        }

        btnthanhtoant();

    }//GEN-LAST:event_btnthanhtoanActionPerformed

    private void btnhuythanhtoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnhuythanhtoanActionPerformed
        // TODO add your handling code here:
        huyHoaDon();
    }//GEN-LAST:event_btnhuythanhtoanActionPerformed

    private void cbohinhthucthanhtoanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbohinhthucthanhtoanActionPerformed
        // TODO add your handling code here:
        Object selectedItem = cbohinhthucthanhtoan.getSelectedItem();
        if (selectedItem == null) {

            return;
        }

        String hinhThuc = selectedItem.toString();

        switch (hinhThuc) {
            case "Chuyển khoản":
                txttienkhachchuyenkhoan.setEnabled(true);
                txttienkhachdua.setEnabled(false);
                txttienkhachchuyenkhoan.setText(txttongtientatca.getText());
                txttienkhachdua.setText("0");
                break;

            case "Tiền mặt":
                txttienkhachdua.setEnabled(true);
                txttienkhachchuyenkhoan.setEnabled(false);
                txttienkhachchuyenkhoan.setText("0");
                txttienkhachdua.setText("");

                break;

            case "Khác":
                txttienkhachdua.setEnabled(true);
                txttienkhachchuyenkhoan.setEnabled(true);
                txttienkhachchuyenkhoan.setText("");
                txttienkhachdua.setText("");
                break;

            default:
                txttienkhachdua.setText("");
                txttienkhachchuyenkhoan.setText("");
                txttienthua.setText("");
        }
    }//GEN-LAST:event_cbohinhthucthanhtoanActionPerformed

    private void txttimkiemFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txttimkiemFocusGained
        // TODO add your handling code here:
        if (txttimkiem.getText().equals("Tìm kiếm mã SPCT,tên SP,giá cả,số lượng......")) {
            txttimkiem.setText("");
            txttimkiem.setForeground(java.awt.Color.BLACK);
        }
    }//GEN-LAST:event_txttimkiemFocusGained

    private void txttimkiemFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txttimkiemFocusLost
        // TODO add your handling code here:

        if (txttimkiem.getText().isEmpty()) {
            txttimkiem.setText("Tìm kiếm mã SPCT,tên SP,giá cả,số lượng......");
            txttimkiem.setForeground(java.awt.Color.GRAY);
        }
    }//GEN-LAST:event_txttimkiemFocusLost

    private void txttiengiamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttiengiamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttiengiamActionPerformed
        private void loadKhachHangMacDinh() {
            txtmakh.setText("KH01");
            txttenkh.setText("Khách bán lẻ");
        }

        private void filltablehodon() {
            DefaultTableModel model = (DefaultTableModel) tblhoadon.getModel();
            model.setRowCount(0); // Xóa dữ liệu cũ

            hoadondao dao = new hoadondao();
            List<hoadon> list = dao.getHoaDonDangChoThanhToan();
            Collections.reverse(list);
            int stt = 1;

            for (hoadon hd : list) {
                int tongsl = tinhTongSoLuongTrongGio(hd.getMa_hoa_don()); // 👈 gọi hàm tính tổng số lượng

                model.addRow(new Object[]{
                    stt++,
                    hd.getMa_hoa_don(),
                    dao.fillidnv(String.valueOf(hd.getId_nhan_vien())).getMa_nhan_vien(),
                    hd.getNgay_tao(),
                    tongsl,
                    hd.getTrang_thai_don_hang()
                });
            }
        }

        private int tinhTongSoLuongTrongGio(String maHD) {
            int tong = 0;
            DefaultTableModel model = SessionData.gioHangMap.get(maHD);
            if (model == null) {
                return 0;
            }

            for (int i = 0; i < model.getRowCount(); i++) {
                try {
                    int sl = Integer.parseInt(model.getValueAt(i, 6).toString());
                    tong += sl;
                } catch (Exception e) {
                    // ignore
                }
            }
            return tong;
        }

        private void xoaSanPhamKhoiGioHang() {

            DefaultTableModel model = (DefaultTableModel) tbldanhsachgiohang.getModel();
            DefaultTableModel gioHang = SessionData.gioHangMap.get(SessionData.maHDdangChon);

            boolean daTick = false;

// Duyệt ngược để xóa đúng chỉ số
            for (int row = model.getRowCount() - 1; row >= 0; row--) {
                Boolean isChecked = (Boolean) model.getValueAt(row, 9); // Cột "Hành động"

                if (Boolean.TRUE.equals(isChecked)) {
                    daTick = true;

                    String maCT = model.getValueAt(row, 1).toString();
                    int soLuongXoa = Integer.parseInt(model.getValueAt(row, 6).toString());

                    // ✅ Cập nhật số lượng tồn kho trong DB
                    daoChitietsanpham.updateSoLuongTon(maCT, soLuongXoa);

                    // ✅ Xóa khỏi JTable
                    model.removeRow(row);

                    // ✅ Xóa khỏi gioHangMap nếu tồn tại
                    if (gioHang != null && row < gioHang.getRowCount()) {
                        gioHang.removeRow(row);
                    }
                    capNhatTongTien();
                }
            }

            if (!daTick) {
                JOptionPane.showMessageDialog(this, "Vui lòng tick vào các sản phẩm cần xóa.");
                return;
            }

// ✅ Ghi file JSON nếu bạn dùng
            saveGioHangToFile();

// ✅ Load lại bảng sản phẩm & hóa đơn
            fillTableSanphamChitiet();
            filltablehodon();
        }

        public boolean updateSoLuongTon(String maChiTietSP, int soLuongThemVao) {
            String sql = "UPDATE chi_tiet_san_pham SET so_luong_ton_kho = so_luong_ton_kho + ? WHERE ma_chi_tiet_san_pham = ?";
            try (Connection conn = XJdbc.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, soLuongThemVao);
                ps.setString(2, maChiTietSP);
                return ps.executeUpdate() > 0;
            } catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        }

        private Map<String, Map<String, Object>> danhSachPhieu = new HashMap<>();

        private void loadPhieuGiamGia() {
            danhSachPhieu.clear();
            cbophieugiamgia.removeAllItems();

            cbophieugiamgia.addItem("Không áp dụng");

            try (Connection conn = XJdbc.getConnection(); PreparedStatement ps = conn.prepareStatement("SELECT * FROM phieu_giam_gia\n"
                    + "    WHERE trang_thai LIKE N'Đang diễn ra'\n"
                    + "    AND ngay_bat_dau <= GETDATE()\n"
                    + "    AND ngay_ket_thuc >= GETDATE()"); ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    String tenPhieu = rs.getString("ten_phieu_giam_gia");
                    BigDecimal giaGiam = rs.getBigDecimal("gia_giam");
                    boolean loai = rs.getBoolean("loai_giam_gia"); // true = phần trăm
                    BigDecimal dieuKien = rs.getBigDecimal("dieu_kien_giam");
                    Date ngayBatDau = rs.getDate("ngay_bat_dau");
                    Date ngayKetThuc = rs.getDate("ngay_ket_thuc");

                    String loaiStr = loai ? "PHẦN TRĂM" : "TIỀN MẶT";
                    String giaStr = loai ? giaGiam + "%" : giaGiam + " VND";

                    String item = tenPhieu + " - " + loaiStr + " - " + giaStr;

                    cbophieugiamgia.addItem(item);

                    Map<String, Object> data = new HashMap<>();
                    data.put("gia", giaGiam);
                    data.put("loai", loai);
                    data.put("dieu_kien", dieuKien);
                    data.put("ngay_bat_dau", ngayBatDau);
                    data.put("ngay_ket_thuc", ngayKetThuc);
                    danhSachPhieu.put(item, data);
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btlhuynuttick;
    private javax.swing.JButton btlquetma;
    private javax.swing.JButton btlticktatca;
    private javax.swing.JButton btlxoagiohang1;
    private javax.swing.JButton btnchonkhachhang;
    private javax.swing.JButton btnhuythanhtoan;
    private javax.swing.JButton btnthanhtoan;
    private javax.swing.JComboBox<String> cbocoao;
    private javax.swing.JComboBox<String> cbohinhthucthanhtoan;
    private javax.swing.JComboBox<String> cbophieugiamgia;
    private javax.swing.JComboBox<String> cbotayao;
    private javax.swing.JComboBox<String> cbovaiao;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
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
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lbcoao;
    private javax.swing.JLabel lbmakh;
    private javax.swing.JLabel lbphieugiamgiatotnhat;
    private javax.swing.JTable tbldanhsachgiohang;
    private javax.swing.JTable tbldanhsachsanphamchitiet;
    private javax.swing.JTable tblhoadon;
    private javax.swing.JTextField txtmahoadon;
    private javax.swing.JTextField txtmakh;
    private javax.swing.JTextField txtmanhanvien;
    private javax.swing.JTextField txtngaytao;
    private javax.swing.JTextField txtngaythanhtoan;
    private javax.swing.JTextField txttenkh;
    private javax.swing.JTextField txttenkhachhang;
    private javax.swing.JButton txtthemhoadon;
    private javax.swing.JTextField txttiengiam;
    private javax.swing.JTextField txttienkhachchuyenkhoan;
    private javax.swing.JTextField txttienkhachdua;
    private javax.swing.JTextField txttienthua;
    private javax.swing.JTextField txttimkiem;
    private javax.swing.JTextField txttongtien;
    private javax.swing.JTextField txttongtientatca;
    // End of variables declaration//GEN-END:variables
private final DecimalFormat df = new DecimalFormat("#,### VNĐ");

// 1. Fill thông tin hóa đơn
    public void fillThongTinHoaDon(String maHD) {
        try (Connection conn = XJdbc.getConnection(); PreparedStatement ps = conn.prepareStatement("SELECT * FROM hoa_don WHERE ma_hoa_don = ?")) {

            ps.setString(1, maHD);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                txtmahoadon.setText(rs.getString("ma_hoa_don"));
                txtngaytao.setText(rs.getDate("ngay_tao").toString());

                java.util.Date today = new java.util.Date();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                txtngaythanhtoan.setText(sdf.format(today));

                int idNhanVien = rs.getInt("id_nhan_vien");
                try (PreparedStatement psNV = conn.prepareStatement("SELECT ma_nhan_vien FROM nhan_vien WHERE id = ?")) {
                    psNV.setInt(1, idNhanVien);
                    ResultSet rsNV = psNV.executeQuery();
                    if (rsNV.next()) {
                        txtmanhanvien.setText(rsNV.getString("ma_nhan_vien"));
                    }
                }

                // Gán tên khách hàng từ field đang hiển thị sẵn
                String tenKH = txttenkh.getText();
                txttenkhachhang.setText(tenKH);

                // Tính tổng tiền giỏ hàng
                BigDecimal tongTien = BigDecimal.ZERO;
                DefaultTableModel model = (DefaultTableModel) tbldanhsachgiohang.getModel();
                for (int i = 0; i < model.getRowCount(); i++) {
                    Object thanhTienObj = model.getValueAt(i, 8);
                    if (thanhTienObj != null) {
                        try {
                            String raw = thanhTienObj.toString().replaceAll("[^\\d]", "");
                            if (!raw.isEmpty()) {
                                BigDecimal thanhTien = new BigDecimal(raw);
                                tongTien = tongTien.add(thanhTien);
                            }
                        } catch (NumberFormatException ex) {
                            System.err.println("Lỗi chuyển thành tiền dòng " + i + ": " + ex.getMessage());
                        }
                    }
                }
                txttongtien.setText(df.format(tongTien));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

// 3. Cập nhật tổng tiền
// 4. Tính tổng tất cả tiền trong giỏ
// 5. Tổng tất cả (gốc + sau giảm)
    private void btnthanhtoant() {
        Connection conn = null;
        PreparedStatement psHD = null, psCT = null, psTT = null, psUpdateSL = null;

        try {
            // 1. Mở kết nối
            conn = XJdbc.getConnection();
            conn.setAutoCommit(false); // Bắt đầu transaction

            String tienKhachDuaStr = txttienkhachdua.getText().trim();
            String tienChuyenKhoanStr = txttienkhachchuyenkhoan.getText().trim();
            String tienThuaStr = txttienthua.getText().trim();

            // 2. Đọc dữ liệu từ form
            String maHoaDon = txtmahoadon.getText().trim();
            String tenKhachHang = txttenkhachhang.getText().trim();
            String sdtKhachHang = getSdtKhachHangTheoTen(tenKhachHang);
            LocalDate ngayTao = LocalDate.now();
            int idHoaDon = getIdHoaDonTheoMa(maHoaDon);
            BigDecimal tongTien = parseMoney(txttongtientatca.getText());
//BigDecimal giamGia = parseMoney(txtGiamGia.getText());
            BigDecimal thanhTien = parseMoney(txttongtien.getText());
            BigDecimal tienKhachDua = parseMoney(txttienkhachdua.getText());
            BigDecimal tienchuyenkhoan = parseMoney(txttienkhachchuyenkhoan.getText());
            BigDecimal tienThua = parseMoney(txttienthua.getText());
            String hinhThucThanhToan = cbohinhthucthanhtoan.getSelectedItem().toString();
            BigDecimal tienGiam = parseMoney(txttiengiam.getText());
            // 3. Lấy danh sách sản phẩm trong giỏ
            DefaultTableModel modelGioHang = SessionData.gioHangMap.get(maHoaDon);
            if (modelGioHang == null || modelGioHang.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Giỏ hàng đang trống!");
                return;
            }

            if (tienKhachDuaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập Tiền khách đưa.");
                return;
            }
            if (tienChuyenKhoanStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập Tiền chuyển khoản.");
                return;
            }
            if (tienThuaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Tiền thừa chưa được tính hoặc chưa nhập.");
                return;
            }

// KIỂM TRA ÂM + ĐỊNH DẠNG SỐ
            try {

                if (tienKhachDua.compareTo(BigDecimal.ZERO) < 0) {
                    JOptionPane.showMessageDialog(this, "Tiền khách đưa không được âm.");
                    return;
                }

                if (tienchuyenkhoan.compareTo(BigDecimal.ZERO) < 0) {
                    JOptionPane.showMessageDialog(this, "Tiền chuyển khoản không được âm.");
                    return;
                }

                if (tienThua.compareTo(BigDecimal.ZERO) < 0) {
                    JOptionPane.showMessageDialog(this, "Tiền thừa không được âm.");
                    return;
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số trong các ô tiền.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Bạn có chắc chắn muốn thanh toán không?",
                    "Xác nhận thanh toán",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm != JOptionPane.YES_OPTION) {
                return; // Thoát nếu chọn "Không"
            }

            // 4. Thêm hóa đơn
            String sqlHD = "UPDATE hoa_don SET id_khach_hang = ?, id_nhan_vien = ?,ten_nguoi_nhan=?,so_dien_thoai=? ,ngay_nhan_hang = ?, thanh_tien = ?,tong_gia_giam=?, trang_thai_don_hang = N'Đã thanh toán' WHERE ma_hoa_don = ?";
            psHD = conn.prepareStatement(sqlHD);
            String mathanhtoan = thanhtoantusinh.generatethanhtoan();
            int idKhach = getIdKhachHangTheoTen(txttenkhachhang.getText().trim());
            int idNhanVien = getIdNhanVienTheoMa(txtmanhanvien.getText().trim());

            psHD.setInt(1, idKhach);
            psHD.setInt(2, idNhanVien);
            psHD.setString(3, tenKhachHang);
            psHD.setString(4, sdtKhachHang);
            psHD.setDate(5, java.sql.Date.valueOf(ngayTao));
            psHD.setBigDecimal(6, tongTien);
            psHD.setBigDecimal(7, tienGiam); // Thêm dòng này
            psHD.setString(8, maHoaDon);
            psHD.executeUpdate();

            // 5. Thêm từng sản phẩm vào chi tiết hóa đơn + cập nhật số lượng
            String sqlCT = "INSERT INTO hoa_don_chi_tiet (id_hoa_don, id_chi_tiet_san_pham, so_luong, don_gia,thanh_tien) VALUES (?, ?, ?, ?,?)";
            psCT = conn.prepareStatement(sqlCT);

            int idhoadon = getIdHoaDonTheoMa(txtmahoadon.getText().trim());
            int row = tbldanhsachgiohang.getSelectedRow(); // hoặc lặp for từng dòng
            if (row != -1) {
                String maCTSP = tbldanhsachgiohang.getValueAt(row, 1).toString();
                int idChiTietSP = getIDChiTietSanPham(conn, maCTSP); // <-- Truyền mã từ bảng vào

            }
            for (int i = 0; i < modelGioHang.getRowCount(); i++) {

                String maCTSP = modelGioHang.getValueAt(i, 1).toString();
                int idChiTietSP = getIDChiTietSanPham(conn, maCTSP);
                int soLuong = Integer.parseInt(modelGioHang.getValueAt(i, 6).toString());

                String donGiaStr = modelGioHang.getValueAt(i, 7).toString().trim().replace("\u00A0", "") // loại bỏ khoảng trắng Unicode (non-breaking space)
                        .replaceAll("[^\\d.,]", "") // loại bỏ các ký tự không phải số, chấm, hoặc phẩy
                        .replace(".", "") // bỏ dấu chấm nếu là phân cách hàng nghìn
                        .replace(",", ".") // nếu dùng dấu phẩy cho phần thập phân, chuyển sang chấm
                        .trim();
                if (donGiaStr.isEmpty()) {
                    donGiaStr = "0";
                }
                BigDecimal donGia = new BigDecimal(donGiaStr);
                String thanhtienStr = modelGioHang.getValueAt(i, 8).toString().replace("\u00A0", "") // loại bỏ khoảng trắng Unicode (non-breaking space)
                        .replaceAll("[^\\d.,]", "") // loại bỏ các ký tự không phải số, chấm, hoặc phẩy
                        .replace(".", "") // bỏ dấu chấm nếu là phân cách hàng nghìn
                        .replace(",", ".") // nếu dùng dấu phẩy cho phần thập phân, chuyển sang chấm
                        .trim();
                if (thanhtienStr.isEmpty()) {
                    thanhtienStr = "0";
                }

                BigDecimal thanhtien = new BigDecimal(thanhtienStr);

                // Insert chi tiết
                psCT.setInt(1, idhoadon);
                psCT.setInt(2, idChiTietSP);
                psCT.setInt(3, soLuong);
                psCT.setBigDecimal(4, donGia);
                psCT.setBigDecimal(5, thanhtien);
                psCT.executeUpdate();

                // Update số lượng
//            psUpdateSL.setInt(1, soLuong);
//            psUpdateSL.setString(2, maCTSP);
//            psUpdateSL.executeUpdate();
            }

            // 6. Lưu thông tin thanh toán
            String sqlTT = "INSERT INTO thanh_toan (id_hoa_don, ma_thanh_toan,phuong_thuc, tien_mat, chuyen_khoan,tong_tien) VALUES (?,?, ?, ?,?, ?)";
            psTT = conn.prepareStatement(sqlTT);
            psTT.setInt(1, idhoadon);
            psTT.setString(2, mathanhtoan);
            psTT.setString(3, hinhThucThanhToan);
            psTT.setBigDecimal(4, tienKhachDua);
            psTT.setBigDecimal(5, tienchuyenkhoan);
            psTT.setBigDecimal(6, tienThua);
            psTT.executeUpdate();

            String sqlUpdateTrangThai = "UPDATE hoa_don SET trang_thai_don_hang = N'Đã thanh toán' WHERE ma_hoa_don = ?";
            PreparedStatement psTrangThai = conn.prepareStatement(sqlUpdateTrangThai);
            psTrangThai.setString(1, maHoaDon);
            psTrangThai.executeUpdate();
            psTrangThai.close();

            String sqlls = "INSERT INTO lich_su_hoa_don (id_hoa_don, ngay_tao,ngay_sua,mo_ta_hoa_don) VALUES (?, ?, getDate(),N'Đã thanh toán')";
            PreparedStatement psLS = conn.prepareStatement(sqlls);
            psLS.setInt(1, idHoaDon);
            psLS.setDate(2, java.sql.Date.valueOf(ngayTao));
            psLS.executeUpdate();

            int inHD = JOptionPane.showConfirmDialog(
                    this,
                    "Bạn có muốn in hóa đơn không?",
                    "Xác nhận in hóa đơn",
                    JOptionPane.YES_NO_OPTION
            );
            // 7. Commit và dọn dẹp
            conn.commit();
            String item = cbophieugiamgia.getSelectedItem() != null ? cbophieugiamgia.getSelectedItem().toString() : "";
            if (!item.equalsIgnoreCase("Không áp dụng") && danhSachPhieu.containsKey(item)) {
                String tenPhieu = item.split(" - ")[0].trim();
                try (Connection conn2 = XJdbc.getConnection()) {
                    // Trừ số lần
                    String sqlUpdate = "UPDATE phieu_giam_gia SET so_lan = so_lan - 1 WHERE ten_phieu_giam_gia = ? AND so_lan > 0";
                    try (PreparedStatement ps = conn2.prepareStatement(sqlUpdate)) {
                        ps.setString(1, tenPhieu);
                        ps.executeUpdate();
                    }
                    // Nếu số lần = 0 thì cập nhật trạng thái
                    String sqlCheck = "SELECT so_lan FROM phieu_giam_gia WHERE ten_phieu_giam_gia = ?";
                    try (PreparedStatement ps = conn2.prepareStatement(sqlCheck)) {
                        ps.setString(1, tenPhieu);
                        ResultSet rs = ps.executeQuery();
                        if (rs.next() && rs.getInt("so_lan") <= 0) {
                            String sqlTrangThai = "UPDATE phieu_giam_gia SET trang_thai = N'Đã kết thúc' WHERE ten_phieu_giam_gia = ?";
                            try (PreparedStatement ps2 = conn2.prepareStatement(sqlTrangThai)) {
                                ps2.setString(1, tenPhieu);
                                ps2.executeUpdate();
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            if (inHD == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(this, "Thanh toán thành công!");
                inHoaDon();
            } else {
                JOptionPane.showMessageDialog(this, "Thanh toán thành công!");
            }

            SessionData.gioHangMap.remove(maHoaDon); // Xóa giỏ hàng
            // Optional: Làm mới form

        } catch (Exception ex) {
            ex.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
            JOptionPane.showMessageDialog(this, "Thanh toán thất bại!");
        } finally {
            try {
                if (psHD != null) {
                    psHD.close();
                }
            } catch (Exception e) {
            }
            try {
                if (psCT != null) {
                    psCT.close();
                }
            } catch (Exception e) {
            }
            try {
                if (psTT != null) {
                    psTT.close();
                }
            } catch (Exception e) {
            }
            try {
                if (psUpdateSL != null) {
                    psUpdateSL.close();
                }
            } catch (Exception e) {
            }
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
            }
        }

        DefaultTableModel modelGH = (DefaultTableModel) tbldanhsachgiohang.getModel();
        modelGH.setRowCount(0);  // Xóa hết bảng

        clearFormThanhToan();
        fillTableSanphamChitiet();
        filltablehodon();
    }

    private void huyHoaDon() {
        Connection conn = null;
        PreparedStatement psUpdateTrangThai = null;
        PreparedStatement psUpdateSL = null;
        PreparedStatement psHD = null, psCT = null, psTT = null;

        try {
            conn = XJdbc.getConnection();
            conn.setAutoCommit(false);

            String maHoaDon = txtmahoadon.getText().trim();
            int idHoaDon = getIdHoaDonTheoMa(maHoaDon);

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Bạn có chắc chắn muốn hủy thanh toán không?",
                    "Xác nhận thanh toán",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirm != JOptionPane.YES_OPTION) {
                return; // Thoát nếu chọn "Không"
            }

            // Lấy giỏ hàng từ RAM
            DefaultTableModel modelGioHang = SessionData.gioHangMap.get(maHoaDon);

            if (modelGioHang != null && modelGioHang.getRowCount() > 0) {
                // Cập nhật lại số lượng trong kho cho từng sản phẩm
                String sqlUpdateSL = "UPDATE chi_tiet_san_pham SET so_luong_ton_kho = so_luong_ton_kho + ? WHERE id = ?";
                psUpdateSL = conn.prepareStatement(sqlUpdateSL);

                for (int i = 0; i < modelGioHang.getRowCount(); i++) {
                    String maCTSP = modelGioHang.getValueAt(i, 1).toString(); // mã chi tiết sản phẩm
                    int soLuong = Integer.parseInt(modelGioHang.getValueAt(i, 6).toString());
                    int idCTSP = getIDChiTietSanPham(conn, maCTSP);

                    psUpdateSL.setInt(1, soLuong);
                    psUpdateSL.setInt(2, idCTSP);
                    psUpdateSL.executeUpdate();
                }
            }

            String tenKhachHang = txttenkhachhang.getText().trim();
            String sdtKhachHang = getSdtKhachHangTheoTen(tenKhachHang);
            LocalDate ngayTao = LocalDate.now();

            BigDecimal tongTien = parseMoney(txttongtientatca.getText());
//BigDecimal giamGia = parseMoney(txtGiamGia.getText());
            BigDecimal thanhTien = parseMoney(txttongtien.getText());
            BigDecimal tienKhachDua = parseMoney(txttienkhachdua.getText());
            BigDecimal tienchuyenkhoan = parseMoney(txttienkhachchuyenkhoan.getText());
            BigDecimal tienThua = parseMoney(txttienthua.getText());
            String hinhThucThanhToan = cbohinhthucthanhtoan.getSelectedItem().toString();
            // 3. Lấy danh sách sản phẩm trong giỏ

            if (modelGioHang == null || modelGioHang.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "Giỏ hàng đang trống!");
                return;
            }

//      String tienKhachDuaStr = txttienkhachdua.getText().trim();
//String tienChuyenKhoanStr = txttienkhachchuyenkhoan.getText().trim();
//String tienThuaStr = txttienthua.getText().trim();
//   if (tienKhachDuaStr.isEmpty()) {
//    JOptionPane.showMessageDialog(this, "Vui lòng nhập Tiền khách đưa.");
//    return;
//}
//if (tienChuyenKhoanStr.isEmpty()) {
//    JOptionPane.showMessageDialog(this, "Vui lòng nhập Tiền chuyển khoản.");
//    return;
//}
//if (tienThuaStr.isEmpty()) {
//    JOptionPane.showMessageDialog(this, "Tiền thừa chưa được tính hoặc chưa nhập.");
//    return;
//}
//
            //// KIỂM TRA ÂM + ĐỊNH DẠNG SỐ
//try {
//   
//
//    if (tienKhachDua.compareTo(BigDecimal.ZERO) < 0) {
//        JOptionPane.showMessageDialog(this, "Tiền khách đưa không được âm.");
//        return;
//    }
//
//    if (tienchuyenkhoan.compareTo(BigDecimal.ZERO) < 0) {
//        JOptionPane.showMessageDialog(this, "Tiền chuyển khoản không được âm.");
//        return;
//    }
//
//    if (tienThua.compareTo(BigDecimal.ZERO) < 0) {
//        JOptionPane.showMessageDialog(this, "Tiền thừa không được âm.");
//        return;
//    }
//
//} catch (NumberFormatException ex) {
//    JOptionPane.showMessageDialog(this, "Vui lòng nhập đúng định dạng số trong các ô tiền.");
//    return;
//}
          
        
        
        
        
        
        
        
        
        
        
        
        
        

        // 4. Thêm hóa đơn
        String sqlHD = "UPDATE hoa_don SET id_khach_hang = ?, id_nhan_vien = ?,ten_nguoi_nhan=?,so_dien_thoai=? ,ngay_nhan_hang = ?, thanh_tien = ?, trang_thai_don_hang = N'Đã hủy' WHERE ma_hoa_don = ?";
            psHD = conn.prepareStatement(sqlHD);
            String mathanhtoan = thanhtoantusinh.generatethanhtoan();
            int idKhach = getIdKhachHangTheoTen(txttenkhachhang.getText().trim());
            int idNhanVien = getIdNhanVienTheoMa(txtmanhanvien.getText().trim());

            psHD.setInt(1, idKhach);
            psHD.setInt(2, idNhanVien);
            psHD.setString(3, tenKhachHang);
            psHD.setString(4, sdtKhachHang);
            psHD.setDate(5, java.sql.Date.valueOf(ngayTao));
            psHD.setBigDecimal(6, tongTien);
            psHD.setString(7, maHoaDon);
            psHD.executeUpdate();

            // 5. Thêm từng sản phẩm vào chi tiết hóa đơn + cập nhật số lượng
            String sqlCT = "INSERT INTO hoa_don_chi_tiet (id_hoa_don, id_chi_tiet_san_pham, so_luong, don_gia,thanh_tien) VALUES (?, ?, ?, ?,?)";
            psCT = conn.prepareStatement(sqlCT);

//        String sqlUpdate = "UPDATE chi_tiet_san_pham SET so_luong_ton_kho = so_luong_ton_kho - ? WHERE id = ?";
//        psUpdateSL = conn.prepareStatement(sqlUpdate);
            int idhoadon = getIdHoaDonTheoMa(txtmahoadon.getText().trim());
            int row = tbldanhsachgiohang.getSelectedRow(); // hoặc lặp for từng dòng
            if (row != -1) {
                String maCTSP = tbldanhsachgiohang.getValueAt(row, 1).toString();
                int idChiTietSP = getIDChiTietSanPham(conn, maCTSP); // <-- Truyền mã từ bảng vào

            }
            for (int i = 0; i < modelGioHang.getRowCount(); i++) {

                String maCTSP = modelGioHang.getValueAt(i, 1).toString();
                int idChiTietSP = getIDChiTietSanPham(conn, maCTSP);
                int soLuong = Integer.parseInt(modelGioHang.getValueAt(i, 6).toString());

                String donGiaStr = modelGioHang.getValueAt(i, 7).toString().trim().replace("\u00A0", "") // loại bỏ khoảng trắng Unicode (non-breaking space)
                        .replaceAll("[^\\d.,]", "") // loại bỏ các ký tự không phải số, chấm, hoặc phẩy
                        .replace(".", "") // bỏ dấu chấm nếu là phân cách hàng nghìn
                        .replace(",", ".") // nếu dùng dấu phẩy cho phần thập phân, chuyển sang chấm
                        .trim();
                if (donGiaStr.isEmpty()) {
                    donGiaStr = "0";
                }
                BigDecimal donGia = new BigDecimal(donGiaStr);
                String thanhtienStr = modelGioHang.getValueAt(i, 8).toString().replace("\u00A0", "") // loại bỏ khoảng trắng Unicode (non-breaking space)
                        .replaceAll("[^\\d.,]", "") // loại bỏ các ký tự không phải số, chấm, hoặc phẩy
                        .replace(".", "") // bỏ dấu chấm nếu là phân cách hàng nghìn
                        .replace(",", ".") // nếu dùng dấu phẩy cho phần thập phân, chuyển sang chấm
                        .trim();
                if (thanhtienStr.isEmpty()) {
                    thanhtienStr = "0";
                }

                BigDecimal thanhtien = new BigDecimal(thanhtienStr);

                // Insert chi tiết
                psCT.setInt(1, idhoadon);
                psCT.setInt(2, idChiTietSP);
                psCT.setInt(3, soLuong);
                psCT.setBigDecimal(4, donGia);
                psCT.setBigDecimal(5, thanhtien);
                psCT.executeUpdate();

                // Update số lượng
//            psUpdateSL.setInt(1, soLuong);
//            psUpdateSL.setString(2, maCTSP);
//            psUpdateSL.executeUpdate();
            }

            // 6. Lưu thông tin thanh toán
            String sqlTT = "INSERT INTO thanh_toan (id_hoa_don, ma_thanh_toan,phuong_thuc, tien_mat, chuyen_khoan,tong_tien) VALUES (?,?, ?, ?,?, ?)";
            psTT = conn.prepareStatement(sqlTT);
            psTT.setInt(1, idhoadon);
            psTT.setString(2, mathanhtoan);
            psTT.setString(3, hinhThucThanhToan);
            psTT.setBigDecimal(4, tienKhachDua);
            psTT.setBigDecimal(5, tienchuyenkhoan);
            psTT.setBigDecimal(6, tienThua);
            psTT.executeUpdate();

            String sqlls = "INSERT INTO lich_su_hoa_don (id_hoa_don, ngay_tao,ngay_sua,mo_ta_hoa_don) VALUES (?, ?, getDate(),N'Đã hủy')";
            PreparedStatement psLS = conn.prepareStatement(sqlls);
            psLS.setInt(1, idHoaDon);
            psLS.setDate(2, java.sql.Date.valueOf(ngayTao));
            psLS.executeUpdate();

            String sqlUpdateTrangThai = "UPDATE hoa_don SET trang_thai_don_hang = N'Đã hủy' WHERE ma_hoa_don = ?";
            PreparedStatement psTrangThai = conn.prepareStatement(sqlUpdateTrangThai);
            psTrangThai.setString(1, maHoaDon);
            psTrangThai.executeUpdate();
            psTrangThai.close();

            conn.commit();
            SessionData.gioHangMap.remove(maHoaDon); // Xóa giỏ hàng trong RAM

            JOptionPane.showMessageDialog(this, "Hủy hóa đơn thành công!");

            // Optional: Làm mới form
            DefaultTableModel modelGH = (DefaultTableModel) tbldanhsachgiohang.getModel();
            modelGH.setRowCount(0);  // Xóa hết bảng

        } catch (Exception ex) {
            ex.printStackTrace();
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
            JOptionPane.showMessageDialog(this, "Hủy hóa đơn thất bại!");
        } finally {
            try {
                if (psUpdateTrangThai != null) {
                    psUpdateTrangThai.close();
                }
            } catch (Exception e) {
            }
            try {
                if (psUpdateSL != null) {
                    psUpdateSL.close();
                }
            } catch (Exception e) {
            }
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
            }
        }
        clearFormThanhToan();
        filltablehodon();
        fillTableSanphamChitiet();
    }

    private void clearFormThanhToan() {
        txtmakh.setText("");
        txttenkh.setText("");
        txtmahoadon.setText("");
        txttongtien.setText("0 VND");
        txtngaytao.setText("");
        txtngaythanhtoan.setText("");
        txtmanhanvien.setText("");
        cbophieugiamgia.setSelectedIndex(0);
        txttongtientatca.setText("0 VND");
        txttienkhachdua.setText("");
        txttienthua.setText("0");
        txttenkhachhang.setText("");
        txttienkhachchuyenkhoan.setText("");
        cbohinhthucthanhtoan.setSelectedIndex(0);
        // Làm mới bảng giỏ hàng nếu cần
    }

    public static BigDecimal parseMoney(String moneyStr) {
        if (moneyStr == null || moneyStr.isBlank()) {
            return BigDecimal.ZERO;
        }

        // Loại bỏ các ký tự không phải số, dấu chấm hoặc dấu phẩy
        // VD: bỏ ký tự đặc biệt, khoảng trắng không phải SPACE, v.v.
        String cleaned = moneyStr
                .replaceAll("[^\\d,\\.]", "") // chỉ giữ số, dấu phẩy, dấu chấm
                .replaceAll("\\s+", "") // xóa tất cả khoảng trắng
                .replace(".", "") // xóa dấu chấm phân cách nghìn
                .replace(",", ".");           // đổi dấu phẩy sang dấu chấm nếu cần

        return new BigDecimal(cleaned);
    }

    public int getIdKhachHangTheoTen(String tenKhachHang) {
        int id = -1;
        try (Connection conn = XJdbc.getConnection()) {
            String sql = "SELECT id FROM khach_hang WHERE ho_va_ten like ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + tenKhachHang + "%");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                id = rs.getInt("id");
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return id;
    }

    public int getIdNhanVienTheoMa(String maNV) {
        try (Connection conn = XJdbc.getConnection()) {
            String sql = "SELECT id FROM nhan_vien WHERE ma_nhan_vien like ? ";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + maNV + "%");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public int getIdHoaDonTheoMa(String maHoaDon) {
        int idHoaDon = -1;
        String sql = "SELECT id FROM hoa_don WHERE ma_hoa_don = ?";
        try (
                Connection conn = XJdbc.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maHoaDon);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    idHoaDon = rs.getInt("id");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return idHoaDon;
    }

    public int getIDChiTietSanPham(Connection conn, String maCTSP) throws SQLException {
        String sql = "SELECT id FROM chi_tiet_san_pham WHERE ma_chi_tiet_san_pham = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maCTSP);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        }
        return -1; // Không tìm thấy
    }

    public String getSdtKhachHangTheoTen(String tenKH) {
        String sdt = "";
        try (Connection conn = XJdbc.getConnection()) {
            String sql = "SELECT so_dien_thoai FROM khach_hang WHERE ho_va_ten = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, tenKH);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                sdt = rs.getString("so_dien_thoai");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sdt;
    }

    private void inHoaDon() {
       try {
        String mahd = txtmahoadon.getText().trim();
        String manv = txtmanhanvien.getText().trim();
        String tenkh = txttenkhachhang.getText().trim();
        String sdt = getSdtKhachHangTheoTen(tenkh);
        String ngaytao = LocalDate.now().toString();
        String tongtientatca = txttongtientatca.getText().trim();
        String tongtien = txttongtien.getText().trim();
        String tienkhachdua = txttienkhachdua.getText().trim();
        String tienchuyenkhoan = txttienkhachchuyenkhoan.getText().trim();
        String tienthua = txttienthua.getText().trim();
        String tiengiam = txttiengiam.getText().trim();

        // Làm sạch chuỗi số tiền trước khi parseDouble
        tienkhachdua = tienkhachdua.replaceAll("[^\\d,]", "").replace(".", "").replace(",", ".");
tienchuyenkhoan = tienchuyenkhoan.replaceAll("[^\\d,]", "").replace(".", "").replace(",", ".");
        // Format tiền Việt
        NumberFormat currencyFormat = NumberFormat.getInstance(new Locale("vi", "VN"));
        String tienkhachduaFormatted = currencyFormat.format(Double.parseDouble(tienkhachdua)) + " VND";
        String tienchuyenkhoanFormatted = currencyFormat.format(Double.parseDouble(tienchuyenkhoan)) + " VND";
            // Font Unicode
            Document document = new Document(new Rectangle(400, 600), 10, 10, 10, 10);
            String filename = "hoadon_" + mahd + ".pdf";
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(filename));
            document.open();

            BaseFont bf = BaseFont.createFont("fonts/arial.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
            Font font = new Font(bf, 10);
            Font fontTitle = new Font(bf, 14, Font.BOLD);
            Font tableFont = new Font(bf, 8);

            // Header
            Paragraph title = new Paragraph("THỜI TRANG BEE-THREAD", fontTitle);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph("\n"));
            Paragraph diachi = new Paragraph("ĐC:Tòa nhà FPT Polytechnic-Phố Trịnh Văn Bô-Xuân Phương-Nam Từ Liêm-Hà Nội\nĐT: 0900 000 000\n\n", font);
            diachi.setAlignment(Element.ALIGN_LEFT);
            document.add(diachi);
            document.add(new Paragraph("         ---------------------------------------------------------------------------------"));
            Paragraph hoaDon = new Paragraph("HÓA ĐƠN THANH TOÁN\n", fontTitle);
            hoaDon.setAlignment(Element.ALIGN_CENTER);
            document.add(hoaDon);

            // Info
            document.add(new Paragraph("Mã Hóa Đơn: " + mahd, font));
            document.add(new Paragraph("Nhân viên: " + manv, font));
            document.add(new Paragraph("Khách Hàng: " + tenkh, font));
            document.add(new Paragraph("SĐT: " + sdt, font));
            document.add(new Paragraph("Ngày Tạo: " + ngaytao + "\n", font));
            document.add(new Paragraph(" "));

            // Bảng sản phẩm
            PdfPTable table = new PdfPTable(7);
            table.setWidths(new float[]{2, 4, 3, 4, 1, 3, 3});
            table.setWidthPercentage(100);

            table.addCell(new PdfPCell(new Phrase("STT", font)));
            table.addCell(new PdfPCell(new Phrase("TÊN SP", font)));
            table.addCell(new PdfPCell(new Phrase("MÀU SẮC", font)));
            table.addCell(new PdfPCell(new Phrase("THƯƠNG HIỆU", font)));
            table.addCell(new PdfPCell(new Phrase("SL", font)));
            table.addCell(new PdfPCell(new Phrase("Giá", font)));
            table.addCell(new PdfPCell(new Phrase("Tổng", font)));

            DefaultTableModel modelGH = SessionData.gioHangMap.get(mahd);
            for (int i = 0; i < modelGH.getRowCount(); i++) {
                table.addCell(new PdfPCell(new Phrase(String.valueOf(i + 1), tableFont))); // STT
                table.addCell(new PdfPCell(new Phrase(modelGH.getValueAt(i, 2).toString(), tableFont))); // Tên SP
                table.addCell(new PdfPCell(new Phrase(modelGH.getValueAt(i, 3).toString(), tableFont))); // Màu sắc
                table.addCell(new PdfPCell(new Phrase(modelGH.getValueAt(i, 4).toString(), tableFont))); // Thương hiệu
                table.addCell(new PdfPCell(new Phrase(modelGH.getValueAt(i, 6).toString(), tableFont))); // Số lượng
                table.addCell(new PdfPCell(new Phrase(modelGH.getValueAt(i, 7).toString(), tableFont))); // Đơn giá
                table.addCell(new PdfPCell(new Phrase(modelGH.getValueAt(i, 8).toString(), tableFont))); // Thành tiền
            }

            document.add(table);
            document.add(new Paragraph("         ---------------------------------------------------------------------------------"));

            // QR
            BarcodeQRCode qrcode = new BarcodeQRCode("Mã HĐ: " + mahd + " Tổng: " + tongtien + " VND", 100, 100, null);
            Image qrImage = qrcode.getImage();
            qrImage.scaleAbsolute(120, 120);
            qrImage.setAlignment(Image.ALIGN_LEFT);

            // Bảng 2 cột: QR + thông tin
            PdfPTable tabl = new PdfPTable(2);
            tabl.setWidthPercentage(100);
            tabl.setSpacingBefore(10);
            tabl.setWidths(new int[]{2, 2});

            PdfPTable textTable = new PdfPTable(1);
            textTable.addCell(createTextCell("TỔNG Hóa Đơn: " + tongtien, font));
            textTable.addCell(createTextCell("Tiền giảm: " + tiengiam, font));
            textTable.addCell(createTextCell("Tiền khách đưa: " + tienkhachduaFormatted, font));
            textTable.addCell(createTextCell("Tiền chuyển khoản: " + tienchuyenkhoanFormatted, font));
            textTable.addCell(createTextCell("Tiền thừa: " + tienthua, font));
            textTable.addCell(createTextCell("TỔNG TIỀN: " + tongtientatca, fontTitle));
            textTable.addCell(createTextCell("*********************************************", font));
            textTable.addCell(createTextCell("       XIN CẢM ƠN QUÝ KHÁCH!        ", font));
            textTable.addCell(createTextCell("*********************************************", font));
            textTable.addCell(createTextCell("   ĐƯỢC LÀM BỞI: NHÓM 6", font));
            textTable.addCell(createTextCell("   LIÊN HỆ: NHOM6@abc.com", font));

            PdfPCell textCell = new PdfPCell(textTable);
            textCell.setBorder(Rectangle.NO_BORDER);
            tabl.addCell(textCell);

            PdfPCell qrCell = new PdfPCell(qrImage, false);
            qrCell.setBorder(Rectangle.NO_BORDER);
            qrCell.setRowspan(6);
            qrCell.setVerticalAlignment(Element.ALIGN_TOP);
            tabl.addCell(qrCell);

            document.add(tabl);
            document.close();

            JOptionPane.showMessageDialog(this, "In hóa đơn thành công!");
            Desktop.getDesktop().open(new File(filename));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi in hóa đơn: " + e.getMessage());
        }
    }

    private PdfPCell createTextCell(String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBorder(Rectangle.NO_BORDER);
        return cell;
    }

    private void tinhTienThua() {
        try {
            BigDecimal tongPhaiTra = chuyenChuoiThanhSo(txttongtientatca.getText());
            BigDecimal tienMat = chuyenChuoiThanhSo(txttienkhachdua.getText());
            BigDecimal ck = chuyenChuoiThanhSo(txttienkhachchuyenkhoan.getText());
            BigDecimal tongKhachTra = tienMat.add(ck);

            if (tongKhachTra.compareTo(tongPhaiTra) < 0) {
                BigDecimal thieu = tongPhaiTra.subtract(tongKhachTra);
                txttienthua.setText("0");
                txttienthua.setForeground(java.awt.Color.black);
                txttienthua.setToolTipText("Khách còn thiếu: " + dinhDangTienViet(thieu));
                // Có thể hiện thông báo popup nếu muốn:
                // JOptionPane.showMessageDialog(this, "Khách còn thiếu: " + dinhDangTienViet(thieu));
            } else {
                BigDecimal thua = tongKhachTra.subtract(tongPhaiTra);
                txttienthua.setText(dinhDangTienViet(thua));
                txttienthua.setForeground(java.awt.Color.black);
                txttienthua.setToolTipText("Tiền thừa trả khách: " + dinhDangTienViet(thua));
            }
            if (tongKhachTra.compareTo(tongPhaiTra) == 0) {
                txttienthua.setText("0");
                txttienthua.setForeground(java.awt.Color.BLACK);
                txttienthua.setToolTipText("Đã đủ tiền.");
            }
        } catch (Exception e) {
            txttienthua.setText("0");
            txttienthua.setToolTipText("Lỗi nhập tiền!");
        }
    }
    private boolean isUserSelectingPhieu = false;

    private void capNhatTongTien() {
        BigDecimal tong = BigDecimal.ZERO;
        for (int i = 0; i < tbldanhsachgiohang.getRowCount(); i++) {
            String thanhTienStr = tbldanhsachgiohang.getValueAt(i, 8).toString();
            BigDecimal thanhTien = chuyenChuoiThanhSo(thanhTienStr);
            tong = tong.add(thanhTien);
        }
        txttongtien.setText(df.format(tong));
        tongTatCa();
        // Chỉ tự động chọn phiếu tốt nhất nếu không phải do người dùng chọn
        if (!isUserSelectingPhieu) {
            chonPhieuGiamGiaTotNhat();
        }
    }
// Sự kiện chọn combobox giảm giá KHÔNG gọi lại chonPhieuGiamGiaTotNhat

    private void tongTatCa() {
        BigDecimal tong = BigDecimal.ZERO;
        for (int i = 0; i < tbldanhsachgiohang.getRowCount(); i++) {
            try {
                String value = tbldanhsachgiohang.getValueAt(i, 8).toString().trim();
                value = value.replaceAll("[^0-9]", "");
                if (!value.isEmpty()) {
                    BigDecimal tien = new BigDecimal(value);
                    tong = tong.add(tien);
                }
            } catch (Exception e) {
                System.out.println("Lỗi khi lấy dữ liệu hàng " + i + ": " + e.getMessage());
            }
        }

        String item = cbophieugiamgia.getSelectedItem() != null ? cbophieugiamgia.getSelectedItem().toString() : "";
        BigDecimal tienSauGiam = tong;
        BigDecimal tienGiam = BigDecimal.ZERO;

        if (!item.equalsIgnoreCase("Không áp dụng") && danhSachPhieu.containsKey(item)) {
            Map<String, Object> data = danhSachPhieu.get(item);
            BigDecimal giaGiam = (BigDecimal) data.get("gia");
            boolean laPhanTram = (Boolean) data.get("loai");
            BigDecimal dieuKien = (BigDecimal) data.get("dieu_kien");
            Date ngayBatDau = (Date) data.get("ngay_bat_dau");
            Date ngayKetThuc = (Date) data.get("ngay_ket_thuc");
            Date now = new Date();

            if ((dieuKien != null && tong.compareTo(dieuKien) < 0)
                    || (ngayBatDau != null && now.before(ngayBatDau))
                    || (ngayKetThuc != null && now.after(ngayKetThuc))) {
                JOptionPane.showMessageDialog(this, "Phiếu giảm giá không hợp lệ với hóa đơn này. Vui lòng chọn phiếu khác!");
                cbophieugiamgia.setSelectedIndex(0);
                tongTatCa();
                return;
            }

            if (laPhanTram) {
                tienGiam = tong.multiply(giaGiam).divide(BigDecimal.valueOf(100));
                tienSauGiam = tong.subtract(tienGiam);
            } else {
                tienGiam = giaGiam;
                tienSauGiam = tong.subtract(giaGiam);
            }
            if (tienSauGiam.compareTo(BigDecimal.ZERO) < 0) {
                tienSauGiam = BigDecimal.ZERO;
            }
            if (tienGiam.compareTo(tong) > 0) {
                tienGiam = tong;
            }
        }

        txttongtien.setText(dinhDangTienViet(tong));
        txttongtientatca.setText(dinhDangTienViet(tienSauGiam));
        txttiengiam.setText(dinhDangTienViet(tienGiam)); // Cập nhật tiền giảm
    }

    private void chonPhieuGiamGiaTotNhat() {
        BigDecimal tong = BigDecimal.ZERO;
        for (int i = 0; i < tbldanhsachgiohang.getRowCount(); i++) {
            String thanhTienStr = tbldanhsachgiohang.getValueAt(i, 8).toString();
            BigDecimal thanhTien = chuyenChuoiThanhSo(thanhTienStr);
            tong = tong.add(thanhTien);
        }

        String phieuTotNhat = "Không áp dụng";
        BigDecimal tienSauGiamTotNhat = tong;

        Date now = new Date();

        for (Map.Entry<String, Map<String, Object>> entry : danhSachPhieu.entrySet()) {
            String item = entry.getKey();
            Map<String, Object> data = entry.getValue();
            BigDecimal giaGiam = (BigDecimal) data.get("gia");
            boolean laPhanTram = (Boolean) data.get("loai");
            BigDecimal dieuKien = (BigDecimal) data.get("dieu_kien");
            Date ngayBatDau = (Date) data.get("ngay_bat_dau");
            Date ngayKetThuc = (Date) data.get("ngay_ket_thuc");

            // Kiểm tra điều kiện và thời gian
            if ((dieuKien != null && tong.compareTo(dieuKien) < 0)
                    || (ngayBatDau != null && now.before(ngayBatDau))
                    || (ngayKetThuc != null && now.after(ngayKetThuc))) {
                continue;
            }

            BigDecimal tienSauGiam;
            if (laPhanTram) {
                BigDecimal tienGiam = tong.multiply(giaGiam).divide(BigDecimal.valueOf(100));
                tienSauGiam = tong.subtract(tienGiam);
            } else {
                tienSauGiam = tong.subtract(giaGiam);
            }
            if (tienSauGiam.compareTo(BigDecimal.ZERO) < 0) {
                tienSauGiam = BigDecimal.ZERO;
            }

            if (tienSauGiam.compareTo(tienSauGiamTotNhat) < 0) {
                tienSauGiamTotNhat = tienSauGiam;
                phieuTotNhat = item;
            }
        }

        cbophieugiamgia.setSelectedItem(phieuTotNhat);
        if (!phieuTotNhat.equals("Không áp dụng")) {
            cbophieugiamgia.setToolTipText("Đây là phiếu giảm giá phù hợp nhất với hóa đơn.");
            lbphieugiamgiatotnhat.setText("Đây là phiếu giảm giá tốt nhất!");
        } else if (phieuTotNhat.equals("Không áp dụng")) {
            lbphieugiamgiatotnhat.setText("");
        } else {
            cbophieugiamgia.setToolTipText("");
            lbphieugiamgiatotnhat.setText("");
        }
    }

private boolean isFormatting = false;

private void addMoneyFieldListeners() {
    java.awt.event.FocusListener moneyFocusListener = new java.awt.event.FocusAdapter() {
        @Override
        public void focusLost(java.awt.event.FocusEvent e) {
            javax.swing.JTextField field = (javax.swing.JTextField) e.getSource();
            String text = field.getText().replaceAll("[^\\d]", "");
            if (text.isEmpty()) {
                field.setText("");
            } else {
                try {
                    BigDecimal value = new BigDecimal(text);
                    field.setText(dinhDangTienViet(value));
                } catch (Exception ex) {
                    field.setText("");
                }
            }
        }
    };

    txttienkhachdua.addFocusListener(moneyFocusListener);
    txttienkhachchuyenkhoan.addFocusListener(moneyFocusListener);
}
public void xuLyHoaDonHetHan() {
    try (Connection conn = XJdbc.getConnection()) {
        // 1. Lấy danh sách hóa đơn "Chờ thanh toán" của ngày trước hôm nay
        String sqlHD = "SELECT id, ma_hoa_don FROM hoa_don WHERE trang_thai_don_hang = N'Chờ thanh toán' AND CAST(ngay_tao AS DATE) < CAST(GETDATE() AS DATE)";
        try (PreparedStatement psHD = conn.prepareStatement(sqlHD);
             ResultSet rsHD = psHD.executeQuery()) {

            while (rsHD.next()) {
                int idHoaDon = rsHD.getInt("id");
                String maHoaDon = rsHD.getString("ma_hoa_don");

                // 2. Lấy chi tiết hóa đơn để trả lại kho
                String sqlCT = "SELECT id_chi_tiet_san_pham, so_luong FROM hoa_don_chi_tiet WHERE id_hoa_don = ?";
                try (PreparedStatement psCT = conn.prepareStatement(sqlCT)) {
                    psCT.setInt(1, idHoaDon);
                    try (ResultSet rsCT = psCT.executeQuery()) {
                        while (rsCT.next()) {
                            int idCTSP = rsCT.getInt("id_chi_tiet_san_pham");
                            int soLuong = rsCT.getInt("so_luong");

                            // 3. Trả lại số lượng về kho
                            String sqlUpdateKho = "UPDATE chi_tiet_san_pham SET so_luong_ton_kho = so_luong_ton_kho + ? WHERE id = ?";
                            try (PreparedStatement psUpdate = conn.prepareStatement(sqlUpdateKho)) {
                                psUpdate.setInt(1, soLuong);
                                psUpdate.setInt(2, idCTSP);
                                psUpdate.executeUpdate();
                            }
                        }
                    }
                }

                // 4. Xóa chi tiết hóa đơn
                try (PreparedStatement psDelCT = conn.prepareStatement("DELETE FROM hoa_don_chi_tiet WHERE id_hoa_don = ?")) {
                    psDelCT.setInt(1, idHoaDon);
                    psDelCT.executeUpdate();
                }

                // 5. Xóa hóa đơn
                try (PreparedStatement psDelHD = conn.prepareStatement("DELETE FROM hoa_don WHERE id = ?")) {
                    psDelHD.setInt(1, idHoaDon);
                    psDelHD.executeUpdate();
                }
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
