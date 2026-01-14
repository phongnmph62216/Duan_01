/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package ui;

import controller_sanpham.sanPhamcontroller;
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
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author admin
 */
public final class BANG_SAN_PHAM extends javax.swing.JInternalFrame implements sanPhamcontroller {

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
    private chitietsanphamJDialog currentDialog = null;

    /**
     * Creates new form SAN_PHAM
     */
    public BANG_SAN_PHAM() {
        initComponents();
        this.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        BasicInternalFrameUI ui = (BasicInternalFrameUI) this.getUI();
        ui.setNorthPane(null);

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
        modelSP = new DefaultTableModel();
        modelSP.addColumn("STT");
        modelSP.addColumn("Mã sản phẩm");
        modelSP.addColumn("Tên sản phẩm");
        modelSP.addColumn("số lượng");
        modelSP.addColumn("Trạng thái");
        tbldanhsachsanpham.setModel(modelSP);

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
        tbldanhsachsanphamchitiet.setModel(modelSPCT);

        modelTTSP = new DefaultTableModel();
        modelTTSP.addColumn("STT");
        modelTTSP.addColumn("Mã thuộc tính");
        modelTTSP.addColumn("Tên thuộc tính");
        tblthuoctinhsanpham.setModel(modelTTSP);

        fillTableSanpham();

        fillcomboboxCTSP();
        fillTablevatlieu();

        SwingUtilities.invokeLater(() -> {
            lbtimsanphamtimkiem.requestFocusInWindow();
        });

        SwingUtilities.invokeLater(() -> {
            lbtimkiemchitietsanpham.requestFocusInWindow();
        });

        tbldanhsachsanphamchitiet.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbldanhsachsanphamchitietMouseClicked(evt);
            }
        });

    }

// Khởi tạo sorter
      public void fillTableSanpham() {
    modelSP.setRowCount(0);  // Clear existing rows

    List<SanPham> sanpham = daoSanPham.fillallsp();

    Collections.reverse(sanpham); // Optionally reverse the list if needed
    int stt = 1;

    for (SanPham sp : sanpham) {
        // Check if quantity is greater than 0 to set the status
        String trangThai = sp.getSo_luong() > 0 ? "còn hàng" : "hết hàng";

        // Add product data to the table
        modelSP.addRow(new Object[]{
            stt++, 
            sp.getMa_san_pham(), 
            sp.getTen_san_pham(),
            sp.getSo_luong(), 
            trangThai  // Set status based on quantity
        });
    }
}

   public void fillTableSanphamChitiet() {
    modelSPCT.setRowCount(0);

    List<chiTietSanPham> chitietsanphams = daoChitietsanpham.fillAllctsp();

    Collections.reverse(chitietsanphams);
    int stt = 1;
    for (chiTietSanPham chitietsanpham : chitietsanphams) {
        // Check the quantity to determine the status (còn hàng or hết hàng)
        String trangThai = chitietsanpham.getSo_luong_ton_kho() > 0 ? "còn hàng" : "hết hàng";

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
            dinhDangTienViet(chitietsanpham.getGia_nhap()),
            trangThai // Use the computed status here
        });
    }

    fillcomboboxCTSP();
}


    public void fillTablecoao() {

        modelTTSP.setRowCount(0);
        coaoList = daocoao.fillAllcoao();

        Collections.reverse(coaoList);
        int stt = 1;
        for (coao object : coaoList) {

            modelTTSP.addRow(new Object[]{
                stt++,
                object.getMa_co_ao(),
                object.getCo_ao(),});
        }

    }

    public void fillTablekichthuoc() {

        modelTTSP.setRowCount(0);
        kichthuocList = daokichthuoc.fillAllkichthuoc();

        Collections.reverse(kichthuocList);
        int stt = 1;

        for (kichthuoc object : kichthuocList) {
            modelTTSP.addRow(new Object[]{
                stt++,
                object.getMa_kich_thuoc(),
                object.getKich_thuoc(),});
        }

    }

    public void fillTableloaisanpham() {

        modelTTSP.setRowCount(0);
        loaisanphamList = daoloaisanpham.fillAllloaiSP();

        Collections.reverse(loaisanphamList);
        int stt = 1;

        for (loaisanpham object : loaisanphamList) {
            modelTTSP.addRow(new Object[]{
                stt++,
                object.getMa_loai_san_pham(),
                object.getTen_loai_san_pham(),});
        }

    }

    public void fillTablemausac() {

        modelTTSP.setRowCount(0);
        mausacList = daomausac.fillAllmausac();

        Collections.reverse(mausacList);
        int stt = 1;

        for (mausac object : mausacList) {
            modelTTSP.addRow(new Object[]{
                stt++,
                object.getMa_mau_sac(),
                object.getTen_mau(),});
        }

    }

    public void fillTabletayao() {

        modelTTSP.setRowCount(0);
        tayaoList = daotayao.fillAlltayao();

        Collections.reverse(tayaoList);
        int stt = 1;

        for (tayao object : tayaoList) {
            modelTTSP.addRow(new Object[]{
                stt++,
                object.getMa_tay_ao(),
                object.getTay_ao(),});
        }

    }

    public void fillTablethuonghieu() {

        modelTTSP.setRowCount(0);
        thuonghieuList = daothuonghieu.fillAllthuonghieu();

        Collections.reverse(thuonghieuList);
        int stt = 1;

        for (thuonghieu object : thuonghieuList) {
            modelTTSP.addRow(new Object[]{
                stt++,
                object.getMa_thuong_hieu(),
                object.getTen_thuong_hieu(),});
        }

    }

    public void fillTablevaiao() {

        modelTTSP.setRowCount(0);
        vaiaoList = daovaiao.fillAllvaiao();

        Collections.reverse(vaiaoList);
        int stt = 1;

        for (vaiao object : vaiaoList) {
            modelTTSP.addRow(new Object[]{
                stt++,
                object.getMa_vai_ao(),
                object.getVai_ao(),});
        }

    }

    public void fillTablevatlieu() {

        modelTTSP.setRowCount(0);
        vatlieuList = daovatlieu.fillAllvatlieu();

        Collections.reverse(vatlieuList);
        int stt = 1;

        for (vatlieu object : vatlieuList) {
            modelTTSP.addRow(new Object[]{
                stt++,
                object.getMa_vat_lieu(),
                object.getTen_vat_lieu(),});
        }

    }

    private SanPham readFrom() {
        String masanpham = txtmasanpham.getText().trim();
        String tensanpham = txttensanpham.getText().trim();

        return new SanPham(WIDTH, masanpham, tensanpham, 0, false);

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
        int soluong = Integer.parseInt(txtsoluong.getText().trim());
        BigDecimal giaca = new BigDecimal(txtdongia.getText().trim());

        return new chiTietSanPham(idSP, idVL, idKT, idMau, idLSP, idTH, idCA, idTA, idVA, masanphamCT, soluong, giaca, true);

    }

    private coao readFromcoao() {

        String macoao = txtmathuoctinh.getText().trim();
        String tencoao = txttenthuoctinh.getText().trim();

        return new coao(WIDTH, macoao, tencoao);

    }

    private kichthuoc readFromkichthuoc() {

        String makichthuoc = txtmathuoctinh.getText().trim();
        String tenkichthuoc = txttenthuoctinh.getText().trim();

        return new kichthuoc(WIDTH, makichthuoc, tenkichthuoc);

    }

    private loaisanpham readFromloaisanpham() {

        String maloaisanpham = txtmathuoctinh.getText().trim();
        String tenloaisanpham = txttenthuoctinh.getText().trim();

        return new loaisanpham(WIDTH, maloaisanpham, tenloaisanpham);

    }

    private mausac readFrommausac() {

        String mamausac = txtmathuoctinh.getText().trim();
        String tenmausac = txttenthuoctinh.getText().trim();

        return new mausac(WIDTH, mamausac, tenmausac);

    }

    private tayao readFromtayao() {

        String matayao = txtmathuoctinh.getText().trim();
        String tentayao = txttenthuoctinh.getText().trim();

        return new tayao(WIDTH, matayao, tentayao);

    }

    private thuonghieu readFromthuonghieu() {

        String macoao = txtmathuoctinh.getText().trim();
        String tencoao = txttenthuoctinh.getText().trim();

        return new thuonghieu(WIDTH, macoao, tencoao);

    }

    private vaiao readFromvaiao() {

        String macoao = txtmathuoctinh.getText().trim();
        String tencoao = txttenthuoctinh.getText().trim();

        return new vaiao(WIDTH, macoao, tencoao);

    }

    private vatlieu readFromvatlieu() {

        String macoao = txtmathuoctinh.getText().trim();
        String tencoao = txttenthuoctinh.getText().trim();

        return new vatlieu(WIDTH, macoao, tencoao);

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

        this.mausacList = daomausac.fillAllmausac();
        cbomausacloc.removeAllItems();
        for (mausac ms : mausacList) {
            cbomausacloc.addItem(ms.getTen_mau());
        }
    }

    private void locSanPhamChiTietTheoComboBox() {
        List<chiTietSanPham> danhSachGoc = daoChitietsanpham.fillAllctsp();
        List<chiTietSanPham> danhSachLoc = new ArrayList<>();

        int indexTH = cbothuonghieuloc.getSelectedIndex();
        int indexVL = cbovatlieuloc.getSelectedIndex();
        int indexMS = cbomausacloc.getSelectedIndex();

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

            // Lọc theo màu sắc nếu đã chọn
            if (indexMS >= 0 && mausacList != null && !mausacList.isEmpty()) {
                int idMS = mausacList.get(indexMS).getId();
                if (ctsp.getId_mau() != idMS) {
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
                dinhDangTienViet(ct.getGia_nhap()),
                ct.isTrang_thai() ? "còn hàng" : "hết hàng"
            });
        }
    }

    private void timKiemSanPham() {
        String tuKhoa = txtTimkiemSP.getText().trim().toLowerCase();
        modelSP.setRowCount(0); // Xóa dữ liệu cũ

        List<SanPham> danhSachSanPham = daoSanPham.fillallsp();
        int stt = 1;

        for (SanPham sp : danhSachSanPham) {
            String maSP = sp.getMa_san_pham().toLowerCase();
            String tenSP = sp.getTen_san_pham().toLowerCase();
            String soLuong = String.valueOf(sp.getSo_luong()).toLowerCase();
            String trangThai = sp.isTrang_thai() ? "còn hàng" : "hết hàng";

            // Nếu từ khóa là rỗng thì hiển thị tất cả
            if (tuKhoa.isEmpty()
                    || maSP.contains(tuKhoa)
                    || tenSP.contains(tuKhoa)
                    || soLuong.contains(tuKhoa)
                    || trangThai.toLowerCase().contains(tuKhoa)) {

                modelSP.addRow(new Object[]{
                    stt++,
                    sp.getMa_san_pham(),
                    sp.getTen_san_pham(),
                    sp.getSo_luong(),
                    trangThai
                });
            }
        }
    }

    private void timKiemSanPhamChiTiet() {
        String tuKhoa = txttimkiemSpchitiet.getText().trim().toUpperCase();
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

    private void locTheoTrangThai(String trangThaiCanTim) {
        fillTableSanpham(); // load toàn bộ lại từ DB
        List<Object[]> danhSach = new ArrayList<>();

        for (int i = 0; i < modelSP.getRowCount(); i++) {
            String trangThai = modelSP.getValueAt(i, 4).toString().toUpperCase(); // sửa số cột đúng
            if (trangThai.equals(trangThaiCanTim.toUpperCase())) {
                Object[] rowData = new Object[modelSP.getColumnCount()];
                for (int j = 0; j < rowData.length; j++) {
                    rowData[j] = modelSP.getValueAt(i, j);
                }
                danhSach.add(rowData);
            }
        }

        modelSP.setRowCount(0);
        for (Object[] row : danhSach) {
            modelSP.addRow(row);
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

        buttonGroup1 = new javax.swing.ButtonGroup();
        buttonGroup2 = new javax.swing.ButtonGroup();
        buttonGroup3 = new javax.swing.ButtonGroup();
        buttonGroup4 = new javax.swing.ButtonGroup();
        buttonGroup5 = new javax.swing.ButtonGroup();
        buttonGroup6 = new javax.swing.ButtonGroup();
        buttonGroup7 = new javax.swing.ButtonGroup();
        buttonGroup8 = new javax.swing.ButtonGroup();
        buttonGroup9 = new javax.swing.ButtonGroup();
        buttonGroup10 = new javax.swing.ButtonGroup();
        tab = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtmasanpham = new javax.swing.JTextField();
        txttensanpham = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        btlThemsanpham = new javax.swing.JButton();
        btlxoaSP = new javax.swing.JButton();
        txtsuasanpham = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbldanhsachsanpham = new javax.swing.JTable();
        lbtimsanphamtimkiem = new javax.swing.JLabel();
        txtTimkiemSP = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        rdotatca = new javax.swing.JRadioButton();
        rdoconhang = new javax.swing.JRadioButton();
        rdohethang = new javax.swing.JRadioButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        cbotensanpham = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        txtmasanphamchitiet = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtsoluong = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        cbovatlieu = new javax.swing.JComboBox<>();
        cbomausac = new javax.swing.JComboBox<>();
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
        btlthemvatlieu = new javax.swing.JButton();
        btlthemmausac = new javax.swing.JButton();
        btlthemkichthuoc = new javax.swing.JButton();
        btlthemcoao = new javax.swing.JButton();
        btlthemtayao = new javax.swing.JButton();
        btlthemvaiao = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        btlthemsanphamchitiet = new javax.swing.JButton();
        btlsuasanphamchitiet = new javax.swing.JButton();
        btlquetmachitiet = new javax.swing.JButton();
        btllammoiSPchitiet = new javax.swing.JButton();
        btltaimachitiet = new javax.swing.JButton();
        btlxuatfileexcel = new javax.swing.JButton();
        btlthemloaisanpham = new javax.swing.JButton();
        jLabel22 = new javax.swing.JLabel();
        txtdongia = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        cbokichthuoc = new javax.swing.JComboBox<>();
        btlthemthuonghieu = new javax.swing.JButton();
        btltensanpham = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tbldanhsachsanphamchitiet = new javax.swing.JTable();
        jPanel10 = new javax.swing.JPanel();
        lbtimkiemchitietsanpham = new javax.swing.JLabel();
        txttimkiemSpchitiet = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        cbothuonghieuloc = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        cbovatlieuloc = new javax.swing.JComboBox<>();
        jLabel19 = new javax.swing.JLabel();
        cbomausacloc = new javax.swing.JComboBox<>();
        chktatca = new javax.swing.JCheckBox();
        jPanel3 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        txtmathuoctinh = new javax.swing.JTextField();
        txttenthuoctinh = new javax.swing.JTextField();
        jPanel13 = new javax.swing.JPanel();
        rdovatkieu = new javax.swing.JRadioButton();
        rdomausac = new javax.swing.JRadioButton();
        rdokichthuoc = new javax.swing.JRadioButton();
        rdothuonghieu = new javax.swing.JRadioButton();
        rdocoao = new javax.swing.JRadioButton();
        rdotayao = new javax.swing.JRadioButton();
        rdovaiao = new javax.swing.JRadioButton();
        jPanel14 = new javax.swing.JPanel();
        btlthemthuoctinh = new javax.swing.JButton();
        btlsuathuoctinh = new javax.swing.JButton();
        btlxoathuoctinh = new javax.swing.JButton();
        btllammoithuoctinh = new javax.swing.JButton();
        rdoloaisanpham = new javax.swing.JRadioButton();
        jPanel15 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblthuoctinhsanpham = new javax.swing.JTable();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(1120, 660));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder("THÔNG TIN SẢN PHẨM"));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel1.setText("Mã sản phẩm:");

        txtmasanpham.setEditable(false);
        txtmasanpham.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txtmasanpham.setText("###");
        txtmasanpham.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        txttensanpham.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        txttensanpham.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel4.setText("Tên sản phẩm:");

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        btlThemsanpham.setBackground(new java.awt.Color(255, 153, 102));
        btlThemsanpham.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btlThemsanpham.setText("Thêm");
        btlThemsanpham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlThemsanphamActionPerformed(evt);
            }
        });

        btlxoaSP.setBackground(new java.awt.Color(255, 153, 102));
        btlxoaSP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/xoa.png"))); // NOI18N
        btlxoaSP.setText("Xóa");
        btlxoaSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlxoaSPActionPerformed(evt);
            }
        });

        txtsuasanpham.setBackground(new java.awt.Color(255, 153, 102));
        txtsuasanpham.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/update (1).png"))); // NOI18N
        txtsuasanpham.setText("Sửa");
        txtsuasanpham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtsuasanphamActionPerformed(evt);
            }
        });

        jButton5.setBackground(new java.awt.Color(255, 153, 102));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/reset.png"))); // NOI18N
        jButton5.setText("Làm mới");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtsuasanpham, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btlThemsanpham, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE))
                .addGap(30, 30, 30)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btlxoaSP, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(39, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btlThemsanpham)
                    .addComponent(btlxoaSP))
                .addGap(29, 29, 29)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtsuasanpham)
                    .addComponent(jButton5)))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4))
                .addGap(29, 29, 29)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txttensanpham, javax.swing.GroupLayout.PREFERRED_SIZE, 384, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtmasanpham, javax.swing.GroupLayout.PREFERRED_SIZE, 384, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 105, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtmasanpham, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txttensanpham, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(88, 88, 88))
        );

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder("DANH SÁCH SẢN PHẨM"));

        tbldanhsachsanpham.setModel(new javax.swing.table.DefaultTableModel(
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
        tbldanhsachsanpham.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbldanhsachsanphamMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tbldanhsachsanpham);

        lbtimsanphamtimkiem.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        lbtimsanphamtimkiem.setText("Tìm kiếm:");

        txtTimkiemSP.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txtTimkiemSP.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtTimkiemSPFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtTimkiemSPFocusLost(evt);
            }
        });
        txtTimkiemSP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTimkiemSPActionPerformed(evt);
            }
        });
        txtTimkiemSP.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTimkiemSPKeyReleased(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel5.setText("Trạng thái:");

        buttonGroup1.add(rdotatca);
        rdotatca.setText("Tất cả");
        rdotatca.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rdotatcaMouseClicked(evt);
            }
        });
        rdotatca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdotatcaActionPerformed(evt);
            }
        });

        buttonGroup1.add(rdoconhang);
        rdoconhang.setText("Còn hàng");
        rdoconhang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rdoconhangMouseClicked(evt);
            }
        });

        buttonGroup1.add(rdohethang);
        rdohethang.setText("Hết hàng");
        rdohethang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rdohethangMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(lbtimsanphamtimkiem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTimkiemSP, javax.swing.GroupLayout.PREFERRED_SIZE, 517, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(rdotatca)
                .addGap(24, 24, 24)
                .addComponent(rdoconhang)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(rdohethang)
                .addGap(17, 17, 17))
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 1039, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTimkiemSP, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbtimsanphamtimkiem)
                    .addComponent(jLabel5)
                    .addComponent(rdotatca)
                    .addComponent(rdoconhang)
                    .addComponent(rdohethang))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 225, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(128, Short.MAX_VALUE))
        );

        tab.addTab("SẢN PHẨM", jPanel1);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder("THÔNG TIN SẢN PHẨM"));

        jLabel6.setText("Tên sản phẩm:");

        cbotensanpham.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbotensanpham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbotensanphamActionPerformed(evt);
            }
        });

        jLabel7.setText("Đơn giá:");

        txtmasanphamchitiet.setEditable(false);
        txtmasanphamchitiet.setText("###");
        txtmasanphamchitiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtmasanphamchitietActionPerformed(evt);
            }
        });

        jLabel8.setText("Số lượng:");

        txtsoluong.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtsoluongActionPerformed(evt);
            }
        });

        jLabel9.setText("Vật liệu:");

        jLabel10.setText("Màu sắc:");

        cbovatlieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbomausac.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel11.setText("Thương hiệu:");

        cbothuonghieu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel12.setText("Cổ áo:");

        cbocoao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel13.setText("Tay áo:");

        cbotayao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel14.setText("Vai áo:");

        cbovaiao.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel15.setText("Loại SP:");

        cboloaisanpham.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cboloaisanpham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboloaisanphamActionPerformed(evt);
            }
        });

        btlthemvatlieu.setBackground(new java.awt.Color(255, 153, 102));
        btlthemvatlieu.setForeground(new java.awt.Color(255, 255, 255));
        btlthemvatlieu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btlthemvatlieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlthemvatlieuActionPerformed(evt);
            }
        });

        btlthemmausac.setBackground(new java.awt.Color(255, 153, 102));
        btlthemmausac.setForeground(new java.awt.Color(255, 255, 255));
        btlthemmausac.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btlthemmausac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlthemmausacActionPerformed(evt);
            }
        });

        btlthemkichthuoc.setBackground(new java.awt.Color(255, 153, 102));
        btlthemkichthuoc.setForeground(new java.awt.Color(255, 255, 255));
        btlthemkichthuoc.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btlthemkichthuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlthemkichthuocActionPerformed(evt);
            }
        });

        btlthemcoao.setBackground(new java.awt.Color(255, 153, 102));
        btlthemcoao.setForeground(new java.awt.Color(255, 255, 255));
        btlthemcoao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btlthemcoao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlthemcoaoActionPerformed(evt);
            }
        });

        btlthemtayao.setBackground(new java.awt.Color(255, 153, 102));
        btlthemtayao.setForeground(new java.awt.Color(255, 255, 255));
        btlthemtayao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btlthemtayao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlthemtayaoActionPerformed(evt);
            }
        });

        btlthemvaiao.setBackground(new java.awt.Color(255, 153, 102));
        btlthemvaiao.setForeground(new java.awt.Color(255, 255, 255));
        btlthemvaiao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btlthemvaiao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlthemvaiaoActionPerformed(evt);
            }
        });

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        btlthemsanphamchitiet.setBackground(new java.awt.Color(255, 153, 102));
        btlthemsanphamchitiet.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btlthemsanphamchitiet.setText("Thêm ");
        btlthemsanphamchitiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlthemsanphamchitietActionPerformed(evt);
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

        btlquetmachitiet.setBackground(new java.awt.Color(255, 153, 102));
        btlquetmachitiet.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/qr-code.png"))); // NOI18N
        btlquetmachitiet.setText("Quét mã");
        btlquetmachitiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlquetmachitietActionPerformed(evt);
            }
        });

        btllammoiSPchitiet.setBackground(new java.awt.Color(255, 153, 102));
        btllammoiSPchitiet.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/reset.png"))); // NOI18N
        btllammoiSPchitiet.setText("Làm mới");
        btllammoiSPchitiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btllammoiSPchitietActionPerformed(evt);
            }
        });

        btltaimachitiet.setBackground(new java.awt.Color(255, 153, 102));
        btltaimachitiet.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/qr-code.png"))); // NOI18N
        btltaimachitiet.setText("Tải mã");
        btltaimachitiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btltaimachitietActionPerformed(evt);
            }
        });

        btlxuatfileexcel.setBackground(new java.awt.Color(255, 153, 102));
        btlxuatfileexcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/excel.png"))); // NOI18N
        btlxuatfileexcel.setText("Xuất file excel");
        btlxuatfileexcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlxuatfileexcelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(btlquetmachitiet, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btlthemsanphamchitiet, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btlsuasanphamchitiet, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btltaimachitiet, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btlxuatfileexcel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btllammoiSPchitiet, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(53, 53, 53))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btlthemsanphamchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btltaimachitiet, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btlsuasanphamchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btllammoiSPchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btlxuatfileexcel, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btlquetmachitiet, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19))
        );

        btlthemloaisanpham.setBackground(new java.awt.Color(255, 153, 102));
        btlthemloaisanpham.setForeground(new java.awt.Color(255, 255, 255));
        btlthemloaisanpham.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btlthemloaisanpham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlthemloaisanphamActionPerformed(evt);
            }
        });

        jLabel22.setText("Mã sản phẩm:");

        txtdongia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdongiaActionPerformed(evt);
            }
        });

        jLabel23.setText("kích thước:");

        cbokichthuoc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btlthemthuonghieu.setBackground(new java.awt.Color(255, 153, 102));
        btlthemthuonghieu.setForeground(new java.awt.Color(255, 255, 255));
        btlthemthuonghieu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btlthemthuonghieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlthemthuonghieuActionPerformed(evt);
            }
        });

        btltensanpham.setBackground(new java.awt.Color(255, 153, 102));
        btltensanpham.setForeground(new java.awt.Color(255, 255, 255));
        btltensanpham.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btltensanpham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btltensanphamActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10)
                    .addComponent(jLabel22))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cbovatlieu, 0, 145, Short.MAX_VALUE)
                            .addComponent(cbotensanpham, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cbomausac, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtsoluong)
                            .addComponent(txtdongia))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btlthemvatlieu, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btlthemmausac, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btltensanpham, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(txtmasanphamchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel15)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                                .addComponent(cboloaisanpham, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel14)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cbovaiao, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cbocoao, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cbotayao, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btlthemtayao, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btlthemvaiao, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btlthemloaisanpham, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btlthemcoao, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addComponent(jLabel23))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(cbokichthuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                                .addComponent(btlthemkichthuoc, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(cbothuonghieu, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btlthemthuonghieu, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap(8, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel22)
                                .addComponent(txtmasanphamchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel23)
                                .addComponent(cbokichthuoc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btlthemkichthuoc, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(cbotensanpham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel6))
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel11)
                                .addComponent(cbothuonghieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btlthemthuonghieu, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btltensanpham, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel7)
                                .addComponent(jLabel12)
                                .addComponent(cbocoao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtdongia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btlthemcoao, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(txtsoluong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel8)
                                .addComponent(jLabel13)
                                .addComponent(cbotayao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btlthemtayao, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(cbovatlieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel9))
                                .addComponent(btlthemvatlieu, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel14)
                                .addComponent(cbovaiao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btlthemvaiao, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btlthemmausac, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel15)
                            .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel10)
                                .addComponent(cbomausac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(cboloaisanpham, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btlthemloaisanpham, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20))))
        );

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setBorder(javax.swing.BorderFactory.createTitledBorder("DANH SÁCH SẢN PHẨM"));

        tbldanhsachsanphamchitiet.setModel(new javax.swing.table.DefaultTableModel(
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
        tbldanhsachsanphamchitiet.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbldanhsachsanphamchitietMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tbldanhsachsanphamchitiet);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setBorder(javax.swing.BorderFactory.createTitledBorder(" LỌC SẢN PHẨM CHI TIẾT"));
        jPanel10.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                jPanel10FocusGained(evt);
            }
        });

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
        txttimkiemSpchitiet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttimkiemSpchitietActionPerformed(evt);
            }
        });
        txttimkiemSpchitiet.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txttimkiemSpchitietKeyReleased(evt);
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

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel19.setText("Màu sắc:");

        cbomausacloc.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbomausacloc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cbomausaclocMouseClicked(evt);
            }
        });
        cbomausacloc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbomausaclocActionPerformed(evt);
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

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbtimkiemchitietsanpham)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txttimkiemSpchitiet)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chktatca)
                .addGap(31, 31, 31)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbothuonghieuloc, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbovatlieuloc, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbomausacloc, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbtimkiemchitietsanpham)
                    .addComponent(txttimkiemSpchitiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel17)
                    .addComponent(cbothuonghieuloc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18)
                    .addComponent(cbovatlieuloc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel19)
                    .addComponent(cbomausacloc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chktatca))
                .addContainerGap(11, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3)
                    .addComponent(jPanel10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(67, 67, 67))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(93, Short.MAX_VALUE))
        );

        tab.addTab("SẢN PHẨM CHI TIẾT", jPanel2);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setBorder(javax.swing.BorderFactory.createTitledBorder("THIẾT LẬP THUỘC TÍNH"));

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel20.setText("Mã thuộc tính:");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel21.setText("Tên thuộc tính:");

        txtmathuoctinh.setEditable(false);
        txtmathuoctinh.setText("###");
        txtmathuoctinh.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        txttenthuoctinh.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addComponent(jLabel20)
                        .addGap(18, 18, 18)
                        .addComponent(txtmathuoctinh, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addComponent(jLabel21)
                        .addGap(18, 18, 18)
                        .addComponent(txttenthuoctinh, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtmathuoctinh, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20))
                .addGap(44, 44, 44)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txttenthuoctinh, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel21))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));

        buttonGroup2.add(rdovatkieu);
        rdovatkieu.setSelected(true);
        rdovatkieu.setText("Vật liệu");
        rdovatkieu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rdovatkieuMouseClicked(evt);
            }
        });
        rdovatkieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdovatkieuActionPerformed(evt);
            }
        });

        buttonGroup2.add(rdomausac);
        rdomausac.setText("Màu sắc");
        rdomausac.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rdomausacMouseClicked(evt);
            }
        });
        rdomausac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdomausacActionPerformed(evt);
            }
        });

        buttonGroup2.add(rdokichthuoc);
        rdokichthuoc.setText("Kích thước");
        rdokichthuoc.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rdokichthuocMouseClicked(evt);
            }
        });
        rdokichthuoc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdokichthuocActionPerformed(evt);
            }
        });

        buttonGroup2.add(rdothuonghieu);
        rdothuonghieu.setText("Thương hiệu");
        rdothuonghieu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rdothuonghieuMouseClicked(evt);
            }
        });
        rdothuonghieu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdothuonghieuActionPerformed(evt);
            }
        });

        buttonGroup2.add(rdocoao);
        rdocoao.setText("Cổ áo");
        rdocoao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rdocoaoMouseClicked(evt);
            }
        });
        rdocoao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdocoaoActionPerformed(evt);
            }
        });

        buttonGroup2.add(rdotayao);
        rdotayao.setText("Tay áo");
        rdotayao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rdotayaoMouseClicked(evt);
            }
        });
        rdotayao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdotayaoActionPerformed(evt);
            }
        });

        buttonGroup2.add(rdovaiao);
        rdovaiao.setText("Vai áo");
        rdovaiao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rdovaiaoMouseClicked(evt);
            }
        });
        rdovaiao.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdovaiaoActionPerformed(evt);
            }
        });

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        btlthemthuoctinh.setBackground(new java.awt.Color(255, 153, 102));
        btlthemthuoctinh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/them.png"))); // NOI18N
        btlthemthuoctinh.setText("Thêm");
        btlthemthuoctinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlthemthuoctinhActionPerformed(evt);
            }
        });

        btlsuathuoctinh.setBackground(new java.awt.Color(255, 153, 102));
        btlsuathuoctinh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/update (1).png"))); // NOI18N
        btlsuathuoctinh.setText("Sửa");
        btlsuathuoctinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlsuathuoctinhActionPerformed(evt);
            }
        });

        btlxoathuoctinh.setBackground(new java.awt.Color(255, 153, 102));
        btlxoathuoctinh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/xoa.png"))); // NOI18N
        btlxoathuoctinh.setText("Xóa");
        btlxoathuoctinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btlxoathuoctinhActionPerformed(evt);
            }
        });

        btllammoithuoctinh.setBackground(new java.awt.Color(255, 153, 102));
        btllammoithuoctinh.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ICON/reset.png"))); // NOI18N
        btllammoithuoctinh.setText("Làm mới");
        btllammoithuoctinh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btllammoithuoctinhActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap(54, Short.MAX_VALUE)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btlsuathuoctinh, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btlthemthuoctinh, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(39, 39, 39)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btllammoithuoctinh, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btlxoathuoctinh, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(46, 46, 46))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btlthemthuoctinh)
                    .addComponent(btlxoathuoctinh))
                .addGap(37, 37, 37)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btllammoithuoctinh)
                    .addComponent(btlsuathuoctinh))
                .addContainerGap(47, Short.MAX_VALUE))
        );

        buttonGroup2.add(rdoloaisanpham);
        rdoloaisanpham.setText("Loại SP");
        rdoloaisanpham.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                rdoloaisanphamMouseClicked(evt);
            }
        });
        rdoloaisanpham.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rdoloaisanphamActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(rdovatkieu)
                            .addComponent(rdomausac))
                        .addGap(30, 30, 30)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(rdotayao)
                            .addComponent(rdocoao)))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(rdokichthuoc)
                            .addComponent(rdothuonghieu))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(rdoloaisanpham)
                            .addComponent(rdovaiao))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(57, 57, 57)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdovatkieu)
                    .addComponent(rdocoao))
                .addGap(18, 18, 18)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdomausac)
                    .addComponent(rdotayao))
                .addGap(22, 22, 22)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdokichthuoc)
                    .addComponent(rdovaiao))
                .addGap(18, 18, 18)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdothuonghieu)
                    .addComponent(rdoloaisanpham))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addContainerGap(15, Short.MAX_VALUE)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setBorder(javax.swing.BorderFactory.createTitledBorder("DANH SÁCH THUỘC TÍNH"));

        tblthuoctinhsanpham.setModel(new javax.swing.table.DefaultTableModel(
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
        tblthuoctinhsanpham.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblthuoctinhsanphamMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tblthuoctinhsanpham);

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane4)
                .addContainerGap())
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(91, Short.MAX_VALUE))
        );

        tab.addTab("THUỘC TÍNH SẢN PHẨM", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tab, javax.swing.GroupLayout.DEFAULT_SIZE, 1098, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(tab)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtmasanphamchitietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtmasanphamchitietActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtmasanphamchitietActionPerformed

    private void txtsoluongActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsoluongActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtsoluongActionPerformed

    private void cboloaisanphamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboloaisanphamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboloaisanphamActionPerformed

    private void btlThemsanphamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlThemsanphamActionPerformed
        String tensanpham = txttensanpham.getText().trim();

    // Kiểm tra trống
    if (tensanpham.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Bạn cần nhập tên sản phẩm!");
        txttensanpham.requestFocus();
        return;
    }

    // Kiểm tra độ dài
    if (tensanpham.length() > 30) {
        JOptionPane.showMessageDialog(this, "Tên sản phẩm không được vượt quá 30 ký tự!");
        txttensanpham.requestFocus();
        return;
    }
List<SanPham> list = daoSanPham.fillallsp();
    for (SanPham sp : list) {
        if (sp.getTen_san_pham().trim().equalsIgnoreCase(tensanpham)) {
            JOptionPane.showMessageDialog(this, "Tên sản phẩm đã tồn tại!");
            txttensanpham.requestFocus();
            return;
        }
    }
    // Danh sách từ khóa bị cấm (tùy theo sản phẩm bạn đang bán)
    String[] tuCam = {"quần", "tây", "quần tây", "quần jean", "váy"};

    for (String tu : tuCam) {
        if (tensanpham.toLowerCase().contains(tu)) {
            JOptionPane.showMessageDialog(this, "Không được nhập sản phẩm chứa từ: \"" + tu + "\" vì bạn chỉ đang bán áo.");
            txttensanpham.requestFocus();
            return;
        }
    }

    // Hộp thoại xác nhận
    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc chắn muốn thêm sản phẩm này không?",
            "Xác nhận thêm",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
    );

    if (confirm == JOptionPane.YES_OPTION) {
        daoSanPham.creatSP(readFrom());
        JOptionPane.showMessageDialog(this, "Bạn đã thêm dữ liệu thành công!");
        fillTableSanpham();
    } else {
        JOptionPane.showMessageDialog(this, "Thêm sản phẩm đã bị hủy.");
    }
    fillcomboboxCTSP();
    }//GEN-LAST:event_btlThemsanphamActionPerformed

    private void txtsuasanphamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtsuasanphamActionPerformed
      String tensanpham = txttensanpham.getText().trim();

    // Kiểm tra trống
    if (tensanpham.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Bạn cần nhập tên sản phẩm!");
        txttensanpham.requestFocus();
        return;
    }

    // Kiểm tra độ dài
    if (tensanpham.length() > 30) {
        JOptionPane.showMessageDialog(this, "Tên sản phẩm không được vượt quá 30 ký tự!");
        txttensanpham.requestFocus();
        return;
    }

    // Danh sách từ khóa bị cấm
    String[] tuCam = {"quần", "tây", "quần tây", "quần jean", "váy"};

    for (String tu : tuCam) {
        if (tensanpham.toLowerCase().contains(tu)) {
            JOptionPane.showMessageDialog(this, "Không được cập nhật sản phẩm chứa từ: \"" + tu + "\" vì bạn chỉ đang bán áo.");
            txttensanpham.requestFocus();
            return;
        }
    }

    // Hộp thoại xác nhận sửa
    int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc chắn muốn cập nhật thông tin sản phẩm này không?",
            "Xác nhận sửa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
    );

    if (confirm == JOptionPane.YES_OPTION) {
        daoSanPham.updateSP(readFrom());
        JOptionPane.showMessageDialog(this, "Cập nhật sản phẩm thành công!");
        fillTableSanpham();
    } else {
        JOptionPane.showMessageDialog(this, "Cập nhật sản phẩm đã bị hủy.");
    }

    }//GEN-LAST:event_txtsuasanphamActionPerformed

    private void tbldanhsachsanphamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbldanhsachsanphamMouseClicked
int selectindex = tbldanhsachsanpham.getSelectedRow();
    if (selectindex < 0) return;

    // Lấy thông tin sản phẩm được chọn
    String maSP = tbldanhsachsanpham.getValueAt(selectindex, 1).toString();
    String tenSP = tbldanhsachsanpham.getValueAt(selectindex, 2).toString();

    txtmasanpham.setText(maSP);
    txttensanpham.setText(tenSP);

    if (evt.getClickCount() == 2) {
        tab.setSelectedIndex(1); // Chuyển sang tab chi tiết

        // Gán sản phẩm được chọn vào ComboBox tên sản phẩm
        for (int i = 0; i < cbotensanpham.getItemCount(); i++) {
            if (cbotensanpham.getItemAt(i).equalsIgnoreCase(tenSP)) {
                cbotensanpham.setSelectedIndex(i);
                break;
            }
        }

        // 👉 Gọi hàm lọc chi tiết sản phẩm theo sản phẩm đã chọn
        List<chiTietSanPham> danhSachCTSP = daoChitietsanpham.fillAllctsp();
        List<chiTietSanPham> ketQua = new ArrayList<>();

        for (chiTietSanPham ct : danhSachCTSP) {
            SanPham sp = daoSanPham.fillByidSp(ct.getId_san_pham());
            if (sp != null && sp.getMa_san_pham().equalsIgnoreCase(maSP)) {
                ketQua.add(ct);
            }
        }

        loadCTSPToTable(ketQua);
    }


    }//GEN-LAST:event_tbldanhsachsanphamMouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        txtmasanpham.setText("###");
        txttensanpham.setText("");
        txtTimkiemSP.setText("");
        rdotatca.setSelected(true);
        rdoconhang.setSelected(false);
        rdohethang.setSelected(false);

        fillTableSanpham();

    }//GEN-LAST:event_jButton5ActionPerformed

    private void btlxoaSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlxoaSPActionPerformed
        // TODO add your handling code here:
        // Hộp thoại xác nhận trước khi thêm
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc chắn muốn xóa sản phẩm này không?",
                "Xác nhận xóa",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            daoSanPham.xoaSP(readFrom());
            JOptionPane.showMessageDialog(this, "Bạn đã xóa dữ liệu thành công!");
            fillTableSanpham();
        } else {
            // Người dùng chọn "Không" → không làm gì
            JOptionPane.showMessageDialog(this, "xóa sản phẩm đã bị hủy.");
        }

    }//GEN-LAST:event_btlxoaSPActionPerformed

    private void rdotatcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdotatcaActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_rdotatcaActionPerformed

    private void rdotatcaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rdotatcaMouseClicked
        // TODO add your handling code here:
        fillTableSanpham(); // Hiện lại toàn bộ
    }//GEN-LAST:event_rdotatcaMouseClicked

    private void rdoconhangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rdoconhangMouseClicked
        locTheoTrangThai("còn hàng");
    }//GEN-LAST:event_rdoconhangMouseClicked

    private void rdohethangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rdohethangMouseClicked
        locTheoTrangThai("hết hàng");
    }//GEN-LAST:event_rdohethangMouseClicked

    private void cbotensanphamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbotensanphamActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbotensanphamActionPerformed

    private void txtdongiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdongiaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtdongiaActionPerformed

    private void btlthemsanphamchitietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlthemsanphamchitietActionPerformed
       // Lấy dữ liệu từ form
    String dongiaStr = txtdongia.getText().trim();
    String soluongStr = txtsoluong.getText().trim();
    String maspct = txtmasanphamchitiet.getText().trim();

    // Kiểm tra trống
    if (maspct.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Mã sản phẩm chi tiết không được để trống!");
        txtmasanphamchitiet.requestFocus();
        return;
    }

    if (dongiaStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Đơn giá không được để trống!");
        txtdongia.requestFocus();
        return;
    }

    if (soluongStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Số lượng không được để trống!");
        txtsoluong.requestFocus();
        return;
    }

    // Kiểm tra định dạng và giá trị số
    double dongia = 0;
    int soluong = 0;

    try {
        dongia = Double.parseDouble(dongiaStr);
        if (dongia < 0) {
            JOptionPane.showMessageDialog(this, "Đơn giá không được âm!");
            txtdongia.requestFocus();
            return;
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Đơn giá phải là số!");
        txtdongia.requestFocus();
        return;
    }

    try {
        soluong = Integer.parseInt(soluongStr);
        if (soluong < 0) {
            JOptionPane.showMessageDialog(this, "Số lượng không được âm!");
            txtsoluong.requestFocus();
            return;
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Số lượng phải là số nguyên!");
        txtsoluong.requestFocus();
        return;
    }

    // Hộp thoại xác nhận
    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Bạn có chắc chắn muốn thêm sản phẩm chi tiết này không?",
        "Xác nhận thêm",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE
    );

    if (confirm == JOptionPane.YES_OPTION) {
        daoChitietsanpham.creatSPCT(readFormCTSP());
        JOptionPane.showMessageDialog(this, "Bạn đã thêm dữ liệu thành công!");
         txtmasanphamchitiet.setText("###");
        txtdongia.setText("");
        txtsoluong.setText("");
        fillTableSanphamChitiet();
        fillcomboboxCTSP();

    } else {
        JOptionPane.showMessageDialog(this, "Thêm sản phẩm đã bị hủy.");
    }
    fillTableSanphamChitiet();
    fillTableSanpham();
    }//GEN-LAST:event_btlthemsanphamchitietActionPerformed

    private void btllammoiSPchitietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btllammoiSPchitietActionPerformed
        // TODO add your handling code here:
        txtmasanphamchitiet.setText("###");
        txtdongia.setText("");
        txtsoluong.setText("");
        fillTableSanphamChitiet();
        fillcomboboxCTSP();

    }//GEN-LAST:event_btllammoiSPchitietActionPerformed

    private void rdokichthuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdokichthuocActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_rdokichthuocActionPerformed

    private void rdovatkieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdovatkieuActionPerformed
        // TODO add your handling code heref

    }//GEN-LAST:event_rdovatkieuActionPerformed

    private void rdomausacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdomausacActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_rdomausacActionPerformed

    private void rdothuonghieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdothuonghieuActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_rdothuonghieuActionPerformed

    private void rdocoaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdocoaoActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_rdocoaoActionPerformed

    private void rdotayaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdotayaoActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_rdotayaoActionPerformed

    private void rdovaiaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdovaiaoActionPerformed

    }//GEN-LAST:event_rdovaiaoActionPerformed

    private void rdoloaisanphamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdoloaisanphamActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_rdoloaisanphamActionPerformed

    private void rdovatkieuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rdovatkieuMouseClicked
        // TODO add your handling code here:
        fillTablevatlieu();
    }//GEN-LAST:event_rdovatkieuMouseClicked

    private void rdomausacMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rdomausacMouseClicked
        // TODO add your handling code here:
        fillTablemausac();
    }//GEN-LAST:event_rdomausacMouseClicked

    private void rdokichthuocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rdokichthuocMouseClicked
        // TODO add your handling code here:
        fillTablekichthuoc();
    }//GEN-LAST:event_rdokichthuocMouseClicked

    private void rdothuonghieuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rdothuonghieuMouseClicked
        // TODO add your handling code here:
        fillTablethuonghieu();
    }//GEN-LAST:event_rdothuonghieuMouseClicked

    private void rdocoaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rdocoaoMouseClicked
        // TODO add your handling code here:
        fillTablecoao();
    }//GEN-LAST:event_rdocoaoMouseClicked

    private void rdotayaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rdotayaoMouseClicked
        // TODO add your handling code here:
        fillTabletayao();
    }//GEN-LAST:event_rdotayaoMouseClicked

    private void rdovaiaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rdovaiaoMouseClicked
        // TODO add your handling code here:
        fillTablevaiao();
    }//GEN-LAST:event_rdovaiaoMouseClicked

    private void rdoloaisanphamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rdoloaisanphamMouseClicked
        // TODO add your handling code her
        fillTableloaisanpham();
    }//GEN-LAST:event_rdoloaisanphamMouseClicked

    private void btlxuatfileexcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlxuatfileexcelActionPerformed
        // TODO add your handling code here:
        try {
            this.chiTietSanPhamlist = daoChitietsanpham.fillAllctsp();

            if (chiTietSanPhamlist == null || chiTietSanPhamlist.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Không có dữ liệu để xuất Excel!");
                return;
            }

            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Danh sách SP Chi tiết");

            // Tạo hàng tiêu đề
            XSSFRow row = sheet.createRow(0);
            String[] headers = {
                "STT", "Mã chi tiết", "Tên sản phẩm", "Màu sắc", "Kích thước", "Thương hiệu",
                "Loại sản phẩm", "Cổ áo", "Tay áo", "Vai áo", "Vật liệu",
                "Số lượng", "Giá sản phẩm", "Trạng thái"
            };

            for (int i = 0; i < headers.length; i++) {
                Cell cell = row.createCell(i, CellType.STRING);
                cell.setCellValue(headers[i]);
            }

            // Ghi dữ liệu
            for (int i = 0; i < chiTietSanPhamlist.size(); i++) {
                chiTietSanPham ctsp = chiTietSanPhamlist.get(i);
                row = sheet.createRow(i + 1);

                row.createCell(0).setCellValue(i + 1);
                row.createCell(1).setCellValue(ctsp.getMa_chi_tiet_san_pham());
                row.createCell(2).setCellValue(daoSanPham.fillByidSp(ctsp.getId_san_pham()).getTen_san_pham());
                row.createCell(3).setCellValue(daomausac.fillByidmausac(ctsp.getId_mau()).getTen_mau());
                row.createCell(4).setCellValue(daokichthuoc.fillByidkichthuoc(ctsp.getId_kich_thuoc()).getKich_thuoc());
                row.createCell(5).setCellValue(daothuonghieu.fillByidthuonghieu(ctsp.getId_thuong_hieu()).getTen_thuong_hieu());
                row.createCell(6).setCellValue(daoloaisanpham.fillByidLoaiSP(ctsp.getId_loai_san_pham()).getTen_loai_san_pham());
                row.createCell(7).setCellValue(daocoao.fillByidcoao(ctsp.getId_co_ao()).getCo_ao());
                row.createCell(8).setCellValue(daotayao.fillByidtayao(ctsp.getId_tay_ao()).getTay_ao());
                row.createCell(9).setCellValue(daovaiao.fillByidvaiao(ctsp.getId_vai_ao()).getVai_ao());
                row.createCell(10).setCellValue(daovatlieu.fillByidvatlieu(ctsp.getId_vat_lieu()).getTen_vat_lieu());
                row.createCell(11).setCellValue(ctsp.getSo_luong_ton_kho());
                row.createCell(12).setCellValue(ctsp.getGia_nhap().doubleValue()); // or toString()
                row.createCell(13).setCellValue(ctsp.isTrang_thai() ? "Còn hàng" : "Hết hàng");
            }

            // ✅ Lưu file vào thư mục cố định hoặc thay bằng JFileChooser nếu cần
        JFileChooser folderChooser = new JFileChooser();
folderChooser.setDialogTitle("Chọn thư mục để lưu file Excel");
folderChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
folderChooser.setAcceptAllFileFilterUsed(false);

int userSelection = folderChooser.showSaveDialog(this);
if (userSelection == JFileChooser.APPROVE_OPTION) {
    File selectedFolder = folderChooser.getSelectedFile();

    // Đặt tên file cố định tại thư mục đã chọn
    File fileToSave = new File(selectedFolder, "ds_sanpham_chitiet.xlsx");

    try (FileOutputStream fos = new FileOutputStream(fileToSave)) {
        workbook.write(fos);
    }

    JOptionPane.showMessageDialog(this, "Xuất file Excel thành công:\n" + fileToSave.getAbsolutePath());
}

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi xuất file Excel: " + e.getMessage());
        }

    }//GEN-LAST:event_btlxuatfileexcelActionPerformed

    private void cbothuonghieulocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbothuonghieulocMouseClicked
        // TODO add your handling code here:
        locSanPhamChiTietTheoComboBox();
    }//GEN-LAST:event_cbothuonghieulocMouseClicked

    private void cbovatlieulocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbovatlieulocMouseClicked
        // TODO add your handling code here:
        locSanPhamChiTietTheoComboBox();
    }//GEN-LAST:event_cbovatlieulocMouseClicked

    private void cbomausaclocMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cbomausaclocMouseClicked
        // TODO add your handling code here:
        locSanPhamChiTietTheoComboBox();
    }//GEN-LAST:event_cbomausaclocMouseClicked

    private void cbothuonghieulocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbothuonghieulocActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbothuonghieulocActionPerformed

    private void cbomausaclocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbomausaclocActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbomausaclocActionPerformed

    private void btlthemvatlieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlthemvatlieuActionPerformed
        // TODO add your handling code here:
        
           Object sanPhamDangChon = cbotensanpham.getSelectedItem();
    Object mauDangChon = cbomausac.getSelectedItem();
    Object kichThuocDangChon = cbokichthuoc.getSelectedItem();
    Object coaoDangChon = cbocoao.getSelectedItem();
    Object loaisanphamDangChon = cboloaisanpham.getSelectedItem();
    Object tayaoDangChon = cbotayao.getSelectedItem();
    Object thuonghieuDangChon = cbothuonghieu.getSelectedItem();
    Object vaiaoDangChon = cbovaiao.getSelectedItem();
    
        themvatlieuJDialog dialog = new themvatlieuJDialog((JFrame) SwingUtilities.getWindowAncestor(this), true);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);
    fillcomboboxCTSP();

    // Lấy tên vật liệu vừa thêm (nếu có) và chọn lại combobox
    String tenMoi = dialog.getTenVatLieuMoi();
    if (tenMoi != null && !tenMoi.isEmpty()) {
        cbovatlieu.setSelectedItem(tenMoi);
    }
    cbotensanpham.setSelectedItem(sanPhamDangChon);
    cbomausac.setSelectedItem(mauDangChon);
    cbokichthuoc.setSelectedItem(kichThuocDangChon);
    cbocoao.setSelectedItem(coaoDangChon);
    cbotayao.setSelectedItem(tayaoDangChon);
    cbovaiao.setSelectedItem(vaiaoDangChon);
    cbothuonghieu.setSelectedItem(thuonghieuDangChon);
    cboloaisanpham.setSelectedItem(loaisanphamDangChon);
    }//GEN-LAST:event_btlthemvatlieuActionPerformed

    private void btlthemmausacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlthemmausacActionPerformed
        // TODO add your handling code here:
         Object sanPhamDangChon = cbotensanpham.getSelectedItem();
    Object vatLieuDangChon = cbovatlieu.getSelectedItem();
    Object mauDangChon = cbomausac.getSelectedItem();
    Object kichThuocDangChon = cbokichthuoc.getSelectedItem();
    Object coaoDangChon = cbocoao.getSelectedItem();
    Object tayaoDangChon = cbotayao.getSelectedItem();
    Object vaiaoDangChon = cbovaiao.getSelectedItem();
    Object loaiSanPhamDangChon = cboloaisanpham.getSelectedItem();
    Object thuongHieuDangChon = cbothuonghieu.getSelectedItem();

    themmausacJDialog dialog = new themmausacJDialog((JFrame) SwingUtilities.getWindowAncestor(this), true);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);

    fillcomboboxCTSP();

    String tenMoi = dialog.getTenMauSacMoi();
    if (tenMoi != null && !tenMoi.isEmpty()) {
        cbomausac.setSelectedItem(tenMoi);
    } else {
        cbomausac.setSelectedItem(mauDangChon);
    }
    cbotensanpham.setSelectedItem(sanPhamDangChon);
    cbovatlieu.setSelectedItem(vatLieuDangChon);
    cbokichthuoc.setSelectedItem(kichThuocDangChon);
    cbocoao.setSelectedItem(coaoDangChon);
    cbotayao.setSelectedItem(tayaoDangChon);
    cbovaiao.setSelectedItem(vaiaoDangChon);
    cboloaisanpham.setSelectedItem(loaiSanPhamDangChon);
    cbothuonghieu.setSelectedItem(thuongHieuDangChon);
    }//GEN-LAST:event_btlthemmausacActionPerformed

    private void btlthemkichthuocActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlthemkichthuocActionPerformed
        // TODO add your handling code here:
 Object sanPhamDangChon = cbotensanpham.getSelectedItem();
    Object vatLieuDangChon = cbovatlieu.getSelectedItem();
    Object mauDangChon = cbomausac.getSelectedItem();
    Object kichThuocDangChon = cbokichthuoc.getSelectedItem();
    Object coaoDangChon = cbocoao.getSelectedItem();
    Object tayaoDangChon = cbotayao.getSelectedItem();
    Object vaiaoDangChon = cbovaiao.getSelectedItem();
    Object loaiSanPhamDangChon = cboloaisanpham.getSelectedItem();
    Object thuongHieuDangChon = cbothuonghieu.getSelectedItem();

    themkichthuocJDialog dialog = new themkichthuocJDialog((JFrame) SwingUtilities.getWindowAncestor(this), true);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);

    fillcomboboxCTSP();

    String tenMoi = dialog.getTenKichThuocMoi();
    if (tenMoi != null && !tenMoi.isEmpty()) {
        cbokichthuoc.setSelectedItem(tenMoi);
    } else {
        cbokichthuoc.setSelectedItem(kichThuocDangChon);
    }
    cbotensanpham.setSelectedItem(sanPhamDangChon);
    cbovatlieu.setSelectedItem(vatLieuDangChon);
    cbomausac.setSelectedItem(mauDangChon);
    cbocoao.setSelectedItem(coaoDangChon);
    cbotayao.setSelectedItem(tayaoDangChon);
    cbovaiao.setSelectedItem(vaiaoDangChon);
    cboloaisanpham.setSelectedItem(loaiSanPhamDangChon);
    cbothuonghieu.setSelectedItem(thuongHieuDangChon);
    }//GEN-LAST:event_btlthemkichthuocActionPerformed

    private void btlthemthuonghieuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlthemthuonghieuActionPerformed
        // TODO add your handling code here:
         Object sanPhamDangChon = cbotensanpham.getSelectedItem();
    Object vatLieuDangChon = cbovatlieu.getSelectedItem();
    Object mauDangChon = cbomausac.getSelectedItem();
    Object kichThuocDangChon = cbokichthuoc.getSelectedItem();
    Object coaoDangChon = cbocoao.getSelectedItem();
    Object tayaoDangChon = cbotayao.getSelectedItem();
    Object vaiaoDangChon = cbovaiao.getSelectedItem();
    Object loaiSanPhamDangChon = cboloaisanpham.getSelectedItem();
    Object thuongHieuDangChon = cbothuonghieu.getSelectedItem();

    themthuonghieuJDialog dialog = new themthuonghieuJDialog((JFrame) SwingUtilities.getWindowAncestor(this), true);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);

    fillcomboboxCTSP();

    String tenMoi = dialog.getTenThuongHieuMoi();
    if (tenMoi != null && !tenMoi.isEmpty()) {
        cbothuonghieu.setSelectedItem(tenMoi);
    } else {
        cbothuonghieu.setSelectedItem(thuongHieuDangChon);
    }
    cbotensanpham.setSelectedItem(sanPhamDangChon);
    cbovatlieu.setSelectedItem(vatLieuDangChon);
    cbomausac.setSelectedItem(mauDangChon);
    cbokichthuoc.setSelectedItem(kichThuocDangChon);
    cbocoao.setSelectedItem(coaoDangChon);
    cbotayao.setSelectedItem(tayaoDangChon);
    cbovaiao.setSelectedItem(vaiaoDangChon);
    cboloaisanpham.setSelectedItem(loaiSanPhamDangChon);
    }//GEN-LAST:event_btlthemthuonghieuActionPerformed

    private void btlthemcoaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlthemcoaoActionPerformed
        // TODO add your handling code here:
         Object sanPhamDangChon = cbotensanpham.getSelectedItem();
    Object vatLieuDangChon = cbovatlieu.getSelectedItem();
    Object mauDangChon = cbomausac.getSelectedItem();
    Object kichThuocDangChon = cbokichthuoc.getSelectedItem();
    Object coaoDangChon = cbocoao.getSelectedItem();
    Object tayaoDangChon = cbotayao.getSelectedItem();
    Object vaiaoDangChon = cbovaiao.getSelectedItem();
    Object loaiSanPhamDangChon = cboloaisanpham.getSelectedItem();
    Object thuongHieuDangChon = cbothuonghieu.getSelectedItem();

    themcoaoJDialog dialog = new themcoaoJDialog((JFrame) SwingUtilities.getWindowAncestor(this), true);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);

    fillcomboboxCTSP();

    String tenMoi = dialog.getTenCoAoMoi();
    if (tenMoi != null && !tenMoi.isEmpty()) {
        cbocoao.setSelectedItem(tenMoi);
    } else {
        cbocoao.setSelectedItem(coaoDangChon);
    }
    cbotensanpham.setSelectedItem(sanPhamDangChon);
    cbovatlieu.setSelectedItem(vatLieuDangChon);
    cbomausac.setSelectedItem(mauDangChon);
    cbokichthuoc.setSelectedItem(kichThuocDangChon);
    cbotayao.setSelectedItem(tayaoDangChon);
    cbovaiao.setSelectedItem(vaiaoDangChon);
    cboloaisanpham.setSelectedItem(loaiSanPhamDangChon);
    cbothuonghieu.setSelectedItem(thuongHieuDangChon);
    }//GEN-LAST:event_btlthemcoaoActionPerformed

    private void btlthemtayaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlthemtayaoActionPerformed
        // TODO add your handling code here:
         Object sanPhamDangChon = cbotensanpham.getSelectedItem();
    Object vatLieuDangChon = cbovatlieu.getSelectedItem();
    Object mauDangChon = cbomausac.getSelectedItem();
    Object kichThuocDangChon = cbokichthuoc.getSelectedItem();
    Object coaoDangChon = cbocoao.getSelectedItem();
    Object tayaoDangChon = cbotayao.getSelectedItem();
    Object vaiaoDangChon = cbovaiao.getSelectedItem();
    Object loaiSanPhamDangChon = cboloaisanpham.getSelectedItem();
    Object thuongHieuDangChon = cbothuonghieu.getSelectedItem();

    themtayaoJDialog dialog = new themtayaoJDialog((JFrame) SwingUtilities.getWindowAncestor(this), true);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);

    fillcomboboxCTSP();

    String tenMoi = dialog.getTenTayAoMoi();
    if (tenMoi != null && !tenMoi.isEmpty()) {
        cbotayao.setSelectedItem(tenMoi);
    } else {
        cbotayao.setSelectedItem(tayaoDangChon);
    }
    cbotensanpham.setSelectedItem(sanPhamDangChon);
    cbovatlieu.setSelectedItem(vatLieuDangChon);
    cbomausac.setSelectedItem(mauDangChon);
    cbokichthuoc.setSelectedItem(kichThuocDangChon);
    cbocoao.setSelectedItem(coaoDangChon);
    cbovaiao.setSelectedItem(vaiaoDangChon);
    cboloaisanpham.setSelectedItem(loaiSanPhamDangChon);
    cbothuonghieu.setSelectedItem(thuongHieuDangChon);
    }//GEN-LAST:event_btlthemtayaoActionPerformed

    private void btlthemvaiaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlthemvaiaoActionPerformed
        // TODO add your handling code here:
         Object sanPhamDangChon = cbotensanpham.getSelectedItem();
    Object vatLieuDangChon = cbovatlieu.getSelectedItem();
    Object mauDangChon = cbomausac.getSelectedItem();
    Object kichThuocDangChon = cbokichthuoc.getSelectedItem();
    Object coaoDangChon = cbocoao.getSelectedItem();
    Object tayaoDangChon = cbotayao.getSelectedItem();
    Object vaiaoDangChon = cbovaiao.getSelectedItem();
    Object loaiSanPhamDangChon = cboloaisanpham.getSelectedItem();
    Object thuongHieuDangChon = cbothuonghieu.getSelectedItem();

    themvaiaoJDialog dialog = new themvaiaoJDialog((JFrame) SwingUtilities.getWindowAncestor(this), true);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);

    fillcomboboxCTSP();

    String tenMoi = dialog.getTenVaiAoMoi();
    if (tenMoi != null && !tenMoi.isEmpty()) {
        cbovaiao.setSelectedItem(tenMoi);
    } else {
        cbovaiao.setSelectedItem(vaiaoDangChon);
    }
    cbotensanpham.setSelectedItem(sanPhamDangChon);
    cbovatlieu.setSelectedItem(vatLieuDangChon);
    cbomausac.setSelectedItem(mauDangChon);
    cbokichthuoc.setSelectedItem(kichThuocDangChon);
    cbocoao.setSelectedItem(coaoDangChon);
    cbotayao.setSelectedItem(tayaoDangChon);
    cboloaisanpham.setSelectedItem(loaiSanPhamDangChon);
    cbothuonghieu.setSelectedItem(thuongHieuDangChon);
    }//GEN-LAST:event_btlthemvaiaoActionPerformed

    private void btlthemloaisanphamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlthemloaisanphamActionPerformed
        // TODO add your handling code here:
        Object sanPhamDangChon = cbotensanpham.getSelectedItem();
    Object vatLieuDangChon = cbovatlieu.getSelectedItem();
    Object mauDangChon = cbomausac.getSelectedItem();
    Object kichThuocDangChon = cbokichthuoc.getSelectedItem();
    Object coaoDangChon = cbocoao.getSelectedItem();
    Object tayaoDangChon = cbotayao.getSelectedItem();
    Object vaiaoDangChon = cbovaiao.getSelectedItem();
    Object loaiSanPhamDangChon = cboloaisanpham.getSelectedItem();
    Object thuongHieuDangChon = cbothuonghieu.getSelectedItem();

    themloaisanphamJDialog dialog = new themloaisanphamJDialog((JFrame) SwingUtilities.getWindowAncestor(this), true);
    dialog.setLocationRelativeTo(this);
    dialog.setVisible(true);

    fillcomboboxCTSP();

    String tenMoi = dialog.getTenLoaiSanPhamMoi();
    if (tenMoi != null && !tenMoi.isEmpty()) {
        cboloaisanpham.setSelectedItem(tenMoi);
    } else {
        cboloaisanpham.setSelectedItem(loaiSanPhamDangChon);
    }
    cbotensanpham.setSelectedItem(sanPhamDangChon);
    cbovatlieu.setSelectedItem(vatLieuDangChon);
    cbomausac.setSelectedItem(mauDangChon);
    cbokichthuoc.setSelectedItem(kichThuocDangChon);
    cbocoao.setSelectedItem(coaoDangChon);
    cbotayao.setSelectedItem(tayaoDangChon);
    cbovaiao.setSelectedItem(vaiaoDangChon);
    cbothuonghieu.setSelectedItem(thuongHieuDangChon);
    }//GEN-LAST:event_btlthemloaisanphamActionPerformed

    private void txtTimkiemSPKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTimkiemSPKeyReleased
        // TODO add your handling code here:
        timKiemSanPham();
    }//GEN-LAST:event_txtTimkiemSPKeyReleased

    private void txtTimkiemSPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTimkiemSPActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtTimkiemSPActionPerformed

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

    private void tblthuoctinhsanphamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblthuoctinhsanphamMouseClicked
           int selectindex = tblthuoctinhsanpham.getSelectedRow();
    if (selectindex < 0) return;

    String maTT = tblthuoctinhsanpham.getValueAt(selectindex, 1).toString();
    String tenTT = tblthuoctinhsanpham.getValueAt(selectindex, 2).toString();

    txtmathuoctinh.setText(maTT);
    txttenthuoctinh.setText(tenTT);

    // Nếu double click thì chuyển tab và tìm trong các combobox
    if (evt.getClickCount() == 2) {
        tab.setSelectedIndex(1); // chuyển tab nếu cần

        // Mảng các combobox cần kiểm tra
        JComboBox[] allCombos = {
            cbovatlieu,
            cbocoao,
            cbotayao,
            cbovaiao,
            cbomausac,
            cbokichthuoc,
            cbothuonghieu
        };

        for (JComboBox combo : allCombos) {
            for (int i = 0; i < combo.getItemCount(); i++) {
                if (combo.getItemAt(i).toString().equalsIgnoreCase(tenTT)) {
                    combo.setSelectedIndex(i);
                    break; // chọn xong thì thoát vòng lặp con
                }
            }
        }
    }
    }//GEN-LAST:event_tblthuoctinhsanphamMouseClicked

    private void tbldanhsachsanphamchitietMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbldanhsachsanphamchitietMouseClicked
        int row = tbldanhsachsanphamchitiet.getSelectedRow();

        if (row == -1) {
            return;
        }

        // ✅ Click 1 lần: load lên txt và comboBox ở form chính
        if (evt.getClickCount() == 1) {
            txtmasanphamchitiet.setText(tbldanhsachsanphamchitiet.getValueAt(row, 1).toString());
            cbotensanpham.setSelectedItem(tbldanhsachsanphamchitiet.getValueAt(row, 2).toString());
            cbomausac.setSelectedItem(tbldanhsachsanphamchitiet.getValueAt(row, 3).toString());
            cbokichthuoc.setSelectedItem(tbldanhsachsanphamchitiet.getValueAt(row, 4).toString());
            cbothuonghieu.setSelectedItem(tbldanhsachsanphamchitiet.getValueAt(row, 5).toString());
            cboloaisanpham.setSelectedItem(tbldanhsachsanphamchitiet.getValueAt(row, 6).toString());
            cbocoao.setSelectedItem(tbldanhsachsanphamchitiet.getValueAt(row, 7).toString());
            cbotayao.setSelectedItem(tbldanhsachsanphamchitiet.getValueAt(row, 8).toString());
            cbovaiao.setSelectedItem(tbldanhsachsanphamchitiet.getValueAt(row, 9).toString());
            cbovatlieu.setSelectedItem(tbldanhsachsanphamchitiet.getValueAt(row, 10).toString());
            txtsoluong.setText(tbldanhsachsanphamchitiet.getValueAt(row, 11).toString());
             String gia = tbldanhsachsanphamchitiet.getValueAt(row, 12).toString();
            gia = gia.replace(".", "").replace(" VND", "").trim();
            txtdongia.setText(gia);
        }

        // ✅ Click 2 lần: mở JDialog và truyền dữ liệu
        if (evt.getClickCount() == 2) {
            if (currentDialog != null && currentDialog.isShowing()) {
                return;
            }

            String maSPCT = tbldanhsachsanphamchitiet.getValueAt(row, 1).toString();
            String tenSP = tbldanhsachsanphamchitiet.getValueAt(row, 2).toString();
            String mauSac = tbldanhsachsanphamchitiet.getValueAt(row, 3).toString();
            String kichThuoc = tbldanhsachsanphamchitiet.getValueAt(row, 4).toString();
            String thuongHieu = tbldanhsachsanphamchitiet.getValueAt(row, 5).toString();
            String loaiSP = tbldanhsachsanphamchitiet.getValueAt(row, 6).toString();
            String coAo = tbldanhsachsanphamchitiet.getValueAt(row, 7).toString();
            String tayAo = tbldanhsachsanphamchitiet.getValueAt(row, 8).toString();
            String vaiAo = tbldanhsachsanphamchitiet.getValueAt(row, 9).toString();
            String vatLieu = tbldanhsachsanphamchitiet.getValueAt(row, 10).toString();
            String soLuong = tbldanhsachsanphamchitiet.getValueAt(row, 11).toString();
            String donGia = tbldanhsachsanphamchitiet.getValueAt(row, 12).toString();

            currentDialog = new chitietsanphamJDialog((JFrame) SwingUtilities.getWindowAncestor(this), true);
            currentDialog.setData(maSPCT, tenSP, mauSac, kichThuoc, thuongHieu,
                    loaiSP, coAo, tayAo, vaiAo, vatLieu, soLuong, donGia);
            currentDialog.hienThiAnhQR(maSPCT);
            currentDialog.setLocationRelativeTo(this);

            currentDialog.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    currentDialog = null;
                }
            });

            currentDialog.setVisible(true);
        }

        // In ra số lượng MouseListener đang được gắn
        System.out.println("Số MouseListener đang gắn: " + tbldanhsachsanphamchitiet.getMouseListeners().length);
    }//GEN-LAST:event_tbldanhsachsanphamchitietMouseClicked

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
                txtmasanphamchitiet.setText("###");
        txtdongia.setText("");
        txtsoluong.setText("");
        fillTableSanphamChitiet();
        fillcomboboxCTSP();         // Cập nhật lại bảng
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi khi sửa: " + e.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(this, "Sửa sản phẩm đã bị hủy.");
        }
    }//GEN-LAST:event_btlsuasanphamchitietActionPerformed

    private void btltaimachitietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btltaimachitietActionPerformed
        // TODO add your handling code here:
        this.showthemmaQRJDialog((JFrame) SwingUtilities.getWindowAncestor(this));
    }//GEN-LAST:event_btltaimachitietActionPerformed

    private void btlquetmachitietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlquetmachitietActionPerformed
        // TODO add your handling code here:
        this.showquetmaqrJDialog((JFrame) SwingUtilities.getWindowAncestor(this));
    }//GEN-LAST:event_btlquetmachitietActionPerformed

    private void txtTimkiemSPFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTimkiemSPFocusGained
        // TODO add your handling code here:
        if (txtTimkiemSP.getText().equals("Tìm kiếm mã SPCT,tên sản phẩm,số lượng")) {
            txtTimkiemSP.setText("");
            txtTimkiemSP.setForeground(java.awt.Color.BLACK);
        }
    }//GEN-LAST:event_txtTimkiemSPFocusGained

    private void txtTimkiemSPFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtTimkiemSPFocusLost
        // TODO add your handling code here:
        if (txtTimkiemSP.getText().isEmpty()) {
            txtTimkiemSP.setText("Tìm kiếm mã SPCT,tên sản phẩm,số lượng");
            txtTimkiemSP.setForeground(java.awt.Color.GRAY);
        }
    }//GEN-LAST:event_txtTimkiemSPFocusLost

    private void jPanel10FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jPanel10FocusGained
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel10FocusGained

    private void txttimkiemSpchitietFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txttimkiemSpchitietFocusLost
        // TODO add your handling code here:
        if (txttimkiemSpchitiet.getText().isEmpty()) {
            txttimkiemSpchitiet.setText("Tìm kiếm mã SPCT,tên SP,giá cả,số lượng......");
            txttimkiemSpchitiet.setForeground(java.awt.Color.GRAY);
        }
    }//GEN-LAST:event_txttimkiemSpchitietFocusLost

    private void txttimkiemSpchitietFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txttimkiemSpchitietFocusGained
        // TODO add your handling code here:
        if (txttimkiemSpchitiet.getText().equals("Tìm kiếm mã SPCT,tên SP,giá cả,số lượng......")) {
            txttimkiemSpchitiet.setText("");
            txttimkiemSpchitiet.setForeground(java.awt.Color.BLACK);
        }
    }//GEN-LAST:event_txttimkiemSpchitietFocusGained

    private void btltensanphamActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btltensanphamActionPerformed
        // TODO add your handling code here:
        this.showthemsanphamJDialog((JFrame) SwingUtilities.getWindowAncestor(this));
    }//GEN-LAST:event_btltensanphamActionPerformed

    private void btlthemthuoctinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlthemthuoctinhActionPerformed
        // TODO add your handling code here:
String ma = txtmathuoctinh.getText().trim();
String ten = txttenthuoctinh.getText().trim();

// Kiểm tra rỗng
if (ma.isEmpty() || ten.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ mã và tên thuộc tính!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
    return;
}

// Kiểm tra độ dài ký tự
if (ma.length() > 20) {
    JOptionPane.showMessageDialog(this, "Mã thuộc tính không được vượt quá 20 ký tự!", "Lỗi", JOptionPane.ERROR_MESSAGE);
    return;
}
if (ten.length() > 50) {
    JOptionPane.showMessageDialog(this, "Tên thuộc tính không được vượt quá 50 ký tự!", "Lỗi", JOptionPane.ERROR_MESSAGE);
    return;
}

// Kiểm tra đã chọn loại thuộc tính chưa
if (!rdocoao.isSelected() && !rdokichthuoc.isSelected() && !rdoloaisanpham.isSelected()
        && !rdomausac.isSelected() && !rdotayao.isSelected() && !rdothuonghieu.isSelected()
        && !rdovaiao.isSelected() && !rdovatkieu.isSelected()) {
    JOptionPane.showMessageDialog(this, "Vui lòng chọn một loại thuộc tính trước khi thêm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
    return;
}

// Kiểm tra vật liệu hợp lệ
if (rdovatkieu.isSelected()) {
    List<String> vatlieuHopLe = Arrays.asList(
        "cotton", "lụa", "jean", "kaki", "nỉ", "thun", "polyester", "vải bố",
        "len", "chiffon", "linen", "kate", "voan", "spandex", "vải dù", "nhung",
        "oxford", "dệt kim", "vải lưới", "rayon", "modal", "viscose", "canvas",
        "bamboo", "ren", "lưới thun", "tricot", "da pu", "da lộn", "poplin",
        "crepe", "jacquard", "mesh", "flannel", "terry", "tweed", "gabardine",
        "acrylic", "challis", "organza", "taffeta", "vải kỹ thuật"
    );
    if (!vatlieuHopLe.contains(ten.toLowerCase())) {
        JOptionPane.showMessageDialog(this,
            "Tên vật liệu không hợp lệ!\nChỉ được thêm vật liệu dành cho may mặc như cotton, lụa, kaki, jean, nhung, ren, da PU...",
            "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
}

// Kiểm tra màu sắc hợp lệ
if (rdomausac.isSelected()) {
    List<String> mauHopLe = Arrays.asList(
        "đen", "trắng", "đỏ", "xanh", "vàng", "xám", "hồng", "cam", "nâu", "tím",
        "rêu", "be", "kem", "xanh dương", "xanh lá", "xanh navy", "xanh ngọc"
    );
    if (!mauHopLe.contains(ten.toLowerCase())) {
        JOptionPane.showMessageDialog(this,
            "Tên màu không hợp lệ!\nVui lòng chỉ nhập các màu thông dụng như: " + String.join(", ", mauHopLe),
            "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
}

// Kiểm tra kích thước hợp lệ (chỉ dùng cho người Việt Nam)
if (rdokichthuoc.isSelected()) {
    List<String> kichThuocVN = Arrays.asList("s", "m", "l", "xl", "xxl", "xxxl", "free size");
    if (!kichThuocVN.contains(ten.toLowerCase())) {
        JOptionPane.showMessageDialog(this,
            "Tên kích thước không hợp lệ!\nChỉ được thêm các kích thước phổ biến tại Việt Nam như: S, M, L, XL, XXL, FREE SIZE...",
            "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
}

// Kiểm tra thương hiệu nằm trong danh sách cửa hàng liên kết
if (rdothuonghieu.isSelected()) {
    List<String> thuongHieuHopLe = Arrays.asList(
        "viettel", "ivy moda", "routine", "owen", "ninomaxx", "narsis", "uniqlo", "canifa", "h&m", "zara",
        "couple tx", "fm style", "mt fashion", "yody", "routine", "torano", "biluxury", "kappa", "mlb", "levents"
    );
    if (!thuongHieuHopLe.contains(ten.toLowerCase())) {
        JOptionPane.showMessageDialog(this,
            "Tên thương hiệu không hợp lệ!\nVui lòng chỉ thêm các thương hiệu cửa hàng đang liên kết như: " + String.join(", ", thuongHieuHopLe),
            "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
}

// Kiểm tra cổ áo hợp lệ
if (rdocoao.isSelected()) {
    List<String> coaoHopLe = Arrays.asList("cổ tròn", "cổ tim", "cổ bẻ", "cổ lọ", "cổ chữ v", "cổ vuông", "cổ tàu", "cổ đứng", "cổ sen", "cổ đổ");
    if (!coaoHopLe.contains(ten.toLowerCase())) {
        JOptionPane.showMessageDialog(this,
            "Tên cổ áo không hợp lệ!\nVui lòng chỉ nhập các loại cổ áo như: " + String.join(", ", coaoHopLe),
            "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
}

// Kiểm tra tay áo hợp lệ
if (rdotayao.isSelected()) {
    List<String> tayaoHopLe = Arrays.asList("tay ngắn", "tay dài", "tay lỡ", "tay phồng", "tay chuông", "tay cape", "tay liền", "tay raglan", "sát nách", "tay cánh dơi");
    if (!tayaoHopLe.contains(ten.toLowerCase())) {
        JOptionPane.showMessageDialog(this,
            "Tên tay áo không hợp lệ!\nVui lòng chỉ nhập các kiểu tay áo như: " + String.join(", ", tayaoHopLe),
            "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
}

// Kiểm tra vai áo hợp lệ
if (rdovaiao.isSelected()) {
    List<String> vaiaoHopLe = Arrays.asList("vai thường", "vai độn", "vai xuôi", "vai rũ", "vai chảy", "vai nhún", "vai ngang", "vai lệch", "vai kiểu", "vai đắp");
    if (!vaiaoHopLe.contains(ten.toLowerCase())) {
        JOptionPane.showMessageDialog(this,
            "Tên vai áo không hợp lệ!\nVui lòng chỉ nhập các kiểu vai áo như: " + String.join(", ", vaiaoHopLe),
            "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
}



// Kiểm tra loại sản phẩm hợp lệ (chỉ cho phép các loại áo phổ biến)
if (rdoloaisanpham.isSelected()) {
    List<String> loaiAoHopLe = Arrays.asList(
        "áo thun", "áo sơ mi", "áo hoodie", "áo khoác", "áo vest", "áo dài", "áo kiểu", "áo polo",
        "áo len", "áo tanktop", "áo croptop", "áo sweater", "áo blazer", "áo dạ", "áo gió",
        "áo chống nắng", "áo peplum", "áo choàng", "áo denim", "áo kaki", "áo nỉ", "áo hai dây", "áo yếm"
    );
    if (!loaiAoHopLe.contains(ten.toLowerCase())) {
        JOptionPane.showMessageDialog(this,
            "Tên loại sản phẩm không hợp lệ!\nChỉ được thêm các loại áo phổ biến như: " + String.join(", ", loaiAoHopLe),
            "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
}
 if (rdovatkieu.isSelected()) {
        for (vatlieu vl : daovatlieu.fillAllvatlieu()) {
            if (vl.getTen_vat_lieu().trim().equalsIgnoreCase(ten)) {
                JOptionPane.showMessageDialog(this, "Tên vật liệu đã tồn tại!");
                return;
            }
        }
    }
    if (rdomausac.isSelected()) {
        for (mausac ms : daomausac.fillAllmausac()) {
            if (ms.getTen_mau().trim().equalsIgnoreCase(ten)) {
                JOptionPane.showMessageDialog(this, "Tên màu sắc đã tồn tại!");
                return;
            }
        }
    }
    if (rdokichthuoc.isSelected()) {
        for (kichthuoc kt : daokichthuoc.fillAllkichthuoc()) {
            if (kt.getKich_thuoc().trim().equalsIgnoreCase(ten)) {
                JOptionPane.showMessageDialog(this, "Tên kích thước đã tồn tại!");
                return;
            }
        }
    }
    if (rdothuonghieu.isSelected()) {
        for (thuonghieu th : daothuonghieu.fillAllthuonghieu()) {
            if (th.getTen_thuong_hieu().trim().equalsIgnoreCase(ten)) {
                JOptionPane.showMessageDialog(this, "Tên thương hiệu đã tồn tại!");
                return;
            }
        }
    }
    if (rdocoao.isSelected()) {
        for (coao ca : daocoao.fillAllcoao()) {
            if (ca.getCo_ao().trim().equalsIgnoreCase(ten)) {
                JOptionPane.showMessageDialog(this, "Tên cổ áo đã tồn tại!");
                return;
            }
        }
    }
    if (rdotayao.isSelected()) {
        for (tayao ta : daotayao.fillAlltayao()) {
            if (ta.getTay_ao().trim().equalsIgnoreCase(ten)) {
                JOptionPane.showMessageDialog(this, "Tên tay áo đã tồn tại!");
                return;
            }
        }
    }
    if (rdovaiao.isSelected()) {
        for (vaiao va : daovaiao.fillAllvaiao()) {
            if (va.getVai_ao().trim().equalsIgnoreCase(ten)) {
                JOptionPane.showMessageDialog(this, "Tên vai áo đã tồn tại!");
                return;
            }
        }
    }
    if (rdoloaisanpham.isSelected()) {
        for (loaisanpham lsp : daoloaisanpham.fillAllloaiSP()) {
            if (lsp.getTen_loai_san_pham().trim().equalsIgnoreCase(ten)) {
                JOptionPane.showMessageDialog(this, "Tên loại sản phẩm đã tồn tại!");
                return;
            }
        }
    }

// Xác nhận thêm
int confirm = JOptionPane.showConfirmDialog(
        this,
        "Bạn có chắc chắn muốn thêm thuộc tính này không?",
        "Xác nhận thêm",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE
);

if (confirm == JOptionPane.YES_OPTION) {
    String tenMoi = ten; // Lưu lại tên thuộc tính vừa thêm

    if (rdocoao.isSelected()) {
        coao obj = readFromcoao();
        daocoao.creatcoao(obj);
        fillTablecoao();
        fillcomboboxCTSP();
        cbocoao.setSelectedItem(tenMoi);
    } else if (rdokichthuoc.isSelected()) {
        kichthuoc obj = readFromkichthuoc();
        daokichthuoc.creatkichthuoc(obj);
        fillTablekichthuoc();
        fillcomboboxCTSP();
        cbokichthuoc.setSelectedItem(tenMoi);
    } else if (rdoloaisanpham.isSelected()) {
        loaisanpham obj = readFromloaisanpham();
        daoloaisanpham.creatloaisanpham(obj);
        fillTableloaisanpham();
        fillcomboboxCTSP();
        cboloaisanpham.setSelectedItem(tenMoi);
    } else if (rdomausac.isSelected()) {
        mausac obj = readFrommausac();
        daomausac.creatmausac(obj);
        fillTablemausac();
        fillcomboboxCTSP();
        cbomausac.setSelectedItem(tenMoi);
    } else if (rdotayao.isSelected()) {
        tayao obj = readFromtayao();
        daotayao.creattayao(obj);
        fillTabletayao();
        fillcomboboxCTSP();
        cbotayao.setSelectedItem(tenMoi);
    } else if (rdothuonghieu.isSelected()) {
        thuonghieu obj = readFromthuonghieu();
        daothuonghieu.creatthuonghieu(obj);
        fillTablethuonghieu();
        fillcomboboxCTSP();
        cbothuonghieu.setSelectedItem(tenMoi);
    } else if (rdovaiao.isSelected()) {
        vaiao obj = readFromvaiao();
        daovaiao.creatvaiao(obj);
        fillTablevaiao();
        fillcomboboxCTSP();
        cbovaiao.setSelectedItem(tenMoi);
    } else if (rdovatkieu.isSelected()) {
        vatlieu obj = readFromvatlieu();
        daovatlieu.creatvatlieu(obj);
        fillTablevatlieu();
        fillcomboboxCTSP();
        cbovatlieu.setSelectedItem(tenMoi);
    }

    JOptionPane.showMessageDialog(this, "Thêm thuộc tính thành công!");
} else {
    JOptionPane.showMessageDialog(this, "Thêm thuộc tính đã bị hủy.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
}



    }//GEN-LAST:event_btlthemthuoctinhActionPerformed

    private void btlsuathuoctinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlsuathuoctinhActionPerformed
        // TODO add your handling code here:
         String ma = txtmathuoctinh.getText().trim();
    String ten = txttenthuoctinh.getText().trim();

    // Kiểm tra rỗng
    if (ma.isEmpty() || ten.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ mã và tên thuộc tính!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Kiểm tra độ dài ký tự
    if (ma.length() > 20) {
        JOptionPane.showMessageDialog(this, "Mã thuộc tính không được vượt quá 20 ký tự!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }
    if (ten.length() > 50) {
        JOptionPane.showMessageDialog(this, "Tên thuộc tính không được vượt quá 50 ký tự!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Kiểm tra đã chọn loại thuộc tính chưa
    if (!rdocoao.isSelected() && !rdokichthuoc.isSelected() && !rdoloaisanpham.isSelected()
            && !rdomausac.isSelected() && !rdotayao.isSelected() && !rdothuonghieu.isSelected()
            && !rdovaiao.isSelected() && !rdovatkieu.isSelected()) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn một loại thuộc tính trước khi cập nhật!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // ===== Các kiểm tra hợp lệ theo từng loại (như nút Thêm) =====
    if (rdovatkieu.isSelected()) {
        List<String> vatlieuHopLe = Arrays.asList(
            "cotton","lụa","jean","kaki","nỉ","thun","polyester","vải bố",
            "len","chiffon","linen","kate","voan","spandex","vải dù","nhung",
            "oxford","dệt kim","vải lưới","rayon","modal","viscose","canvas",
            "bamboo","ren","lưới thun","tricot","da pu","da lộn","poplin",
            "crepe","jacquard","mesh","flannel","terry","tweed","gabardine",
            "acrylic","challis","organza","taffeta","vải kỹ thuật"
        );
        if (!vatlieuHopLe.contains(ten.toLowerCase())) {
            JOptionPane.showMessageDialog(this,
                "Tên vật liệu không hợp lệ!\nChỉ được thêm vật liệu dành cho may mặc như cotton, lụa, kaki, jean, nhung, ren, da PU...",
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
    }

    if (rdomausac.isSelected()) {
        List<String> mauHopLe = Arrays.asList(
            "đen","trắng","đỏ","xanh","vàng","xám","hồng","cam","nâu","tím",
            "rêu","be","kem","xanh dương","xanh lá","xanh navy","xanh ngọc"
        );
        if (!mauHopLe.contains(ten.toLowerCase())) {
            JOptionPane.showMessageDialog(this,
                "Tên màu không hợp lệ!\nVui lòng chỉ nhập các màu thông dụng như: " + String.join(", ", mauHopLe),
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
    }

    if (rdokichthuoc.isSelected()) {
        List<String> kichThuocVN = Arrays.asList("s","m","l","xl","xxl","xxxl","free size");
        if (!kichThuocVN.contains(ten.toLowerCase())) {
            JOptionPane.showMessageDialog(this,
                "Tên kích thước không hợp lệ!\nChỉ được thêm các kích thước phổ biến tại Việt Nam như: S, M, L, XL, XXL, FREE SIZE...",
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
    }

    if (rdothuonghieu.isSelected()) {
        List<String> thuongHieuHopLe = Arrays.asList(
            "viettel","ivy moda","routine","owen","ninomaxx","narsis","uniqlo","canifa","h&m","zara",
            "couple tx","fm style","mt fashion","yody","torano","biluxury","kappa","mlb","levents"
        );
        if (!thuongHieuHopLe.contains(ten.toLowerCase())) {
            JOptionPane.showMessageDialog(this,
                "Tên thương hiệu không hợp lệ!\nVui lòng chỉ thêm các thương hiệu cửa hàng đang liên kết như: " + String.join(", ", thuongHieuHopLe),
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
    }

    if (rdocoao.isSelected()) {
        List<String> coaoHopLe = Arrays.asList("cổ tròn","cổ tim","cổ bẻ","cổ lọ","cổ chữ v","cổ vuông","cổ tàu","cổ đứng","cổ sen","cổ đổ");
        if (!coaoHopLe.contains(ten.toLowerCase())) {
            JOptionPane.showMessageDialog(this,
                "Tên cổ áo không hợp lệ!\nVui lòng chỉ nhập các loại cổ áo như: " + String.join(", ", coaoHopLe),
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
    }

    if (rdotayao.isSelected()) {
        List<String> tayaoHopLe = Arrays.asList("tay ngắn","tay dài","tay lỡ","tay phồng","tay chuông","tay cape","tay liền","tay raglan","sát nách","tay cánh dơi");
        if (!tayaoHopLe.contains(ten.toLowerCase())) {
            JOptionPane.showMessageDialog(this,
                "Tên tay áo không hợp lệ!\nVui lòng chỉ nhập các kiểu tay áo như: " + String.join(", ", tayaoHopLe),
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
    }

    if (rdovaiao.isSelected()) {
        List<String> vaiaoHopLe = Arrays.asList("vai thường","vai độn","vai xuôi","vai rũ","vai chảy","vai nhún","vai ngang","vai lệch","vai kiểu","vai đắp");
        if (!vaiaoHopLe.contains(ten.toLowerCase())) {
            JOptionPane.showMessageDialog(this,
                "Tên vai áo không hợp lệ!\nVui lòng chỉ nhập các kiểu vai áo như: " + String.join(", ", vaiaoHopLe),
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
    }

    if (rdoloaisanpham.isSelected()) {
        List<String> loaiAoHopLe = Arrays.asList(
            "áo thun","áo sơ mi","áo hoodie","áo khoác","áo vest","áo dài","áo kiểu","áo polo",
            "áo len","áo tanktop","áo croptop","áo sweater","áo blazer","áo dạ","áo gió",
            "áo chống nắng","áo peplum","áo choàng","áo denim","áo kaki","áo nỉ","áo hai dây","áo yếm"
        );
        if (!loaiAoHopLe.contains(ten.toLowerCase())) {
            JOptionPane.showMessageDialog(this,
                "Tên loại sản phẩm không hợp lệ!\nChỉ được thêm các loại áo phổ biến như: " + String.join(", ", loaiAoHopLe),
                "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }
    }

    // ===== Kiểm tra tồn tại theo MÃ (phải có bản ghi để cập nhật) + chống trùng TÊN với mã khác =====
    try {
        if (rdovatkieu.isSelected()) {
            vatlieu existed = daovatlieu.fillByMaVatLieu(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy vật liệu với mã: " + ma); return; }
            for (vatlieu vl : daovatlieu.fillAllvatlieu()) {
                if (!vl.getMa_vat_lieu().equalsIgnoreCase(ma)
                        && vl.getTen_vat_lieu().trim().equalsIgnoreCase(ten)) {
                    JOptionPane.showMessageDialog(this, "Tên vật liệu đã tồn tại!"); return;
                }
            }
        } else if (rdomausac.isSelected()) {
            mausac existed = daomausac.fillByMaMauSac(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy màu sắc với mã: " + ma); return; }
            for (mausac ms : daomausac.fillAllmausac()) {
                if (!ms.getMa_mau_sac().equalsIgnoreCase(ma)
                        && ms.getTen_mau().trim().equalsIgnoreCase(ten)) {
                    JOptionPane.showMessageDialog(this, "Tên màu sắc đã tồn tại!"); return;
                }
            }
        } else if (rdokichthuoc.isSelected()) {
            kichthuoc existed = daokichthuoc.fillByidkichthuoc(0); // tránh nhầm — KHÔNG dùng by id ở đây
            existed = daokichthuoc.fillByMaKichThuoc(ma);         // dùng theo MÃ (đã thêm ở DAO)
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy kích thước với mã: " + ma); return; }
            for (kichthuoc kt : daokichthuoc.fillAllkichthuoc()) {
                if (!kt.getMa_kich_thuoc().equalsIgnoreCase(ma)
                        && kt.getKich_thuoc().trim().equalsIgnoreCase(ten)) {
                    JOptionPane.showMessageDialog(this, "Tên kích thước đã tồn tại!"); return;
                }
            }
        } else if (rdothuonghieu.isSelected()) {
            thuonghieu existed = daothuonghieu.fillByMaThuongHieu(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy thương hiệu với mã: " + ma); return; }
            for (thuonghieu th : daothuonghieu.fillAllthuonghieu()) {
                if (!th.getMa_thuong_hieu().equalsIgnoreCase(ma)
                        && th.getTen_thuong_hieu().trim().equalsIgnoreCase(ten)) {
                    JOptionPane.showMessageDialog(this, "Tên thương hiệu đã tồn tại!"); return;
                }
            }
        } else if (rdocoao.isSelected()) {
            coao existed = daocoao.fillByMaCoAo(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy cổ áo với mã: " + ma); return; }
            for (coao ca : daocoao.fillAllcoao()) {
                if (!ca.getMa_co_ao().equalsIgnoreCase(ma)
                        && ca.getCo_ao().trim().equalsIgnoreCase(ten)) {
                    JOptionPane.showMessageDialog(this, "Tên cổ áo đã tồn tại!"); return;
                }
            }
        } else if (rdotayao.isSelected()) {
            tayao existed = daotayao.fillByMaTayAo(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy tay áo với mã: " + ma); return; }
            for (tayao ta : daotayao.fillAlltayao()) {
                if (!ta.getMa_tay_ao().equalsIgnoreCase(ma)
                        && ta.getTay_ao().trim().equalsIgnoreCase(ten)) {
                    JOptionPane.showMessageDialog(this, "Tên tay áo đã tồn tại!"); return;
                }
            }
        } else if (rdovaiao.isSelected()) {
            vaiao existed = daovaiao.fillByMaVaiAo(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy vai áo với mã: " + ma); return; }
            for (vaiao va : daovaiao.fillAllvaiao()) {
                if (!va.getMa_vai_ao().equalsIgnoreCase(ma)
                        && va.getVai_ao().trim().equalsIgnoreCase(ten)) {
                    JOptionPane.showMessageDialog(this, "Tên vai áo đã tồn tại!"); return;
                }
            }
        } else if (rdoloaisanpham.isSelected()) {
            loaisanpham existed = daoloaisanpham.fillByMaLoaiSP(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy loại sản phẩm với mã: " + ma); return; }
            for (loaisanpham lsp : daoloaisanpham.fillAllloaiSP()) {
                if (!lsp.getMa_loai_san_pham().equalsIgnoreCase(ma)
                        && lsp.getTen_loai_san_pham().trim().equalsIgnoreCase(ten)) {
                    JOptionPane.showMessageDialog(this, "Tên loại sản phẩm đã tồn tại!"); return;
                }
            }
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Lỗi kiểm tra dữ liệu: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Xác nhận cập nhật
    int confirm = JOptionPane.showConfirmDialog(
        this,
        "Bạn có chắc chắn muốn cập nhật thuộc tính này không?",
        "Xác nhận cập nhật",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.QUESTION_MESSAGE
    );
    if (confirm != JOptionPane.YES_OPTION) {
        JOptionPane.showMessageDialog(this, "Cập nhật đã bị hủy.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    // Thực hiện cập nhật theo loại
    try {
        String tenMoi = ten;

        if (rdocoao.isSelected()) {
            coao obj = new coao();
            obj.setMa_co_ao(ma);
            obj.setCo_ao(tenMoi);
            daocoao.updateCoAoByMa(obj);
            fillTablecoao();
            fillcomboboxCTSP();
            cbocoao.setSelectedItem(tenMoi);

        } else if (rdokichthuoc.isSelected()) {
            kichthuoc obj = new kichthuoc();
            obj.setMa_kich_thuoc(ma);
            obj.setKich_thuoc(tenMoi);
            daokichthuoc.updateKichThuocByMa(obj);
            fillTablekichthuoc();
            fillcomboboxCTSP();
            cbokichthuoc.setSelectedItem(tenMoi);

        } else if (rdoloaisanpham.isSelected()) {
            loaisanpham obj = new loaisanpham();
            obj.setMa_loai_san_pham(ma);
            obj.setTen_loai_san_pham(tenMoi);
            daoloaisanpham.updateLoaiSPByMa(obj);
            fillTableloaisanpham();
            fillcomboboxCTSP();
            cboloaisanpham.setSelectedItem(tenMoi);

        } else if (rdomausac.isSelected()) {
            mausac obj = new mausac();
            obj.setMa_mau_sac(ma);
            obj.setTen_mau(tenMoi);
            daomausac.updateMauSacByMa(obj);
            fillTablemausac();
            fillcomboboxCTSP();
            cbomausac.setSelectedItem(tenMoi);

        } else if (rdotayao.isSelected()) {
            tayao obj = new tayao();
            obj.setMa_tay_ao(ma);
            obj.setTay_ao(tenMoi);
            daotayao.updateTayAoByMa(obj);
            fillTabletayao();
            fillcomboboxCTSP();
            cbotayao.setSelectedItem(tenMoi);

        } else if (rdothuonghieu.isSelected()) {
            thuonghieu obj = new thuonghieu();
            obj.setMa_thuong_hieu(ma);
            obj.setTen_thuong_hieu(tenMoi);
            daothuonghieu.updateThuongHieuByMa(obj);
            fillTablethuonghieu();
            fillcomboboxCTSP();
            cbothuonghieu.setSelectedItem(tenMoi);

        } else if (rdovaiao.isSelected()) {
            vaiao obj = new vaiao();
            obj.setMa_vai_ao(ma);
            obj.setVai_ao(tenMoi);
            daovaiao.updateVaiAoByMa(obj);
            fillTablevaiao();
            fillcomboboxCTSP();
            cbovaiao.setSelectedItem(tenMoi);

        } else if (rdovatkieu.isSelected()) {
            vatlieu obj = new vatlieu();
            obj.setMa_vat_lieu(ma);
            obj.setTen_vat_lieu(tenMoi);
            daovatlieu.updateVatLieuByMa(obj);
            fillTablevatlieu();
            fillcomboboxCTSP();
            cbovatlieu.setSelectedItem(tenMoi);
        }

        JOptionPane.showMessageDialog(this, "Cập nhật thuộc tính thành công!");
          txtmathuoctinh.setText("###");
        txttenthuoctinh.setText("");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Lỗi cập nhật: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
    }

    }//GEN-LAST:event_btlsuathuoctinhActionPerformed

    private void btllammoithuoctinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btllammoithuoctinhActionPerformed
        // TODO add your handling code here:
        txtmathuoctinh.setText("###");
        txttenthuoctinh.setText("");
    }//GEN-LAST:event_btllammoithuoctinhActionPerformed

    private void txttimkiemSpchitietActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttimkiemSpchitietActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txttimkiemSpchitietActionPerformed

    private void btlxoathuoctinhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btlxoathuoctinhActionPerformed
        // TODO add your handling code here:
          String ma = txtmathuoctinh.getText().trim();

    // Kiểm tra rỗng + độ dài
    if (ma.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập 'Mã thuộc tính' để xóa!", "Cảnh báo", JOptionPane.WARNING_MESSAGE);
        return;
    }
    if (ma.length() > 20) {
        JOptionPane.showMessageDialog(this, "Mã thuộc tính không được vượt quá 20 ký tự!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Kiểm tra đã chọn loại thuộc tính chưa
    if (!rdocoao.isSelected() && !rdokichthuoc.isSelected() && !rdoloaisanpham.isSelected()
            && !rdomausac.isSelected() && !rdotayao.isSelected() && !rdothuonghieu.isSelected()
            && !rdovaiao.isSelected() && !rdovatkieu.isSelected()) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn một loại thuộc tính trước khi xóa!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        return;
    }

    try {
        String loai = "";
        String tenHienTai = null;

        // 1) Tìm theo MÃ để xác nhận và kiểm tra tồn tại
        if (rdocoao.isSelected()) {
            loai = "cổ áo";
            coao existed = daocoao.fillByMaCoAo(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy cổ áo với mã: " + ma); return; }
            tenHienTai = existed.getCo_ao();

        } else if (rdokichthuoc.isSelected()) {
            loai = "kích thước";
            kichthuoc existed = daokichthuoc.fillByMaKichThuoc(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy kích thước với mã: " + ma); return; }
            tenHienTai = existed.getKich_thuoc();

        } else if (rdoloaisanpham.isSelected()) {
            loai = "loại sản phẩm";
            loaisanpham existed = daoloaisanpham.fillByMaLoaiSP(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy loại sản phẩm với mã: " + ma); return; }
            tenHienTai = existed.getTen_loai_san_pham();

        } else if (rdomausac.isSelected()) {
            loai = "màu sắc";
            mausac existed = daomausac.fillByMaMauSac(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy màu sắc với mã: " + ma); return; }
            tenHienTai = existed.getTen_mau();

        } else if (rdotayao.isSelected()) {
            loai = "tay áo";
            tayao existed = daotayao.fillByMaTayAo(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy tay áo với mã: " + ma); return; }
            tenHienTai = existed.getTay_ao();

        } else if (rdothuonghieu.isSelected()) {
            loai = "thương hiệu";
            thuonghieu existed = daothuonghieu.fillByMaThuongHieu(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy thương hiệu với mã: " + ma); return; }
            tenHienTai = existed.getTen_thuong_hieu();

        } else if (rdovaiao.isSelected()) {
            loai = "vai áo";
            vaiao existed = daovaiao.fillByMaVaiAo(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy vai áo với mã: " + ma); return; }
            tenHienTai = existed.getVai_ao();

        } else if (rdovatkieu.isSelected()) {
            loai = "vật liệu";
            vatlieu existed = daovatlieu.fillByMaVatLieu(ma);
            if (existed == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy vật liệu với mã: " + ma); return; }
            tenHienTai = existed.getTen_vat_lieu();
        }

        // 2) Xác nhận xóa
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc muốn xóa " + loai + "?\nMã: " + ma + (tenHienTai != null ? ("\nTên: " + tenHienTai) : ""),
            "Xác nhận xóa",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );
        if (confirm != JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Xóa đã bị hủy.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // 3) Thực hiện xóa theo loại
        if (rdocoao.isSelected()) {
            daocoao.deleteByMa(ma);
            fillTablecoao(); fillcomboboxCTSP(); cbocoao.setSelectedItem(null);

        } else if (rdokichthuoc.isSelected()) {
            daokichthuoc.deleteByMa(ma);
            fillTablekichthuoc(); fillcomboboxCTSP(); cbokichthuoc.setSelectedItem(null);

        } else if (rdoloaisanpham.isSelected()) {
            daoloaisanpham.deleteByMa(ma);
            fillTableloaisanpham(); fillcomboboxCTSP(); cboloaisanpham.setSelectedItem(null);

        } else if (rdomausac.isSelected()) {
            daomausac.deleteByMa(ma);
            fillTablemausac(); fillcomboboxCTSP(); cbomausac.setSelectedItem(null);

        } else if (rdotayao.isSelected()) {
            daotayao.deleteByMa(ma);
            fillTabletayao(); fillcomboboxCTSP(); cbotayao.setSelectedItem(null);

        } else if (rdothuonghieu.isSelected()) {
            daothuonghieu.deleteByMa(ma);
            fillTablethuonghieu(); fillcomboboxCTSP(); cbothuonghieu.setSelectedItem(null);

        } else if (rdovaiao.isSelected()) {
            daovaiao.deleteByMa(ma);
            fillTablevaiao(); fillcomboboxCTSP(); cbovaiao.setSelectedItem(null);

        } else if (rdovatkieu.isSelected()) {
            daovatlieu.deleteByMa(ma);
            fillTablevatlieu(); fillcomboboxCTSP(); cbovatlieu.setSelectedItem(null);
        }

        // 4) Clear form
        txtmathuoctinh.setText("");
        txttenthuoctinh.setText("");
        JOptionPane.showMessageDialog(this, "Xóa thuộc tính thành công!");

    } catch (Exception ex) {
        // Gợi ý thông báo thân thiện nếu dính khóa ngoại
        String msg = ex.getMessage();
        if (msg != null && msg.toLowerCase().contains("foreign") && msg.toLowerCase().contains("key")) {
            JOptionPane.showMessageDialog(this,
                "Không thể xóa vì thuộc tính đang được sử dụng ở sản phẩm/chi tiết sản phẩm.\n" +
                "Vui lòng xóa/đổi liên kết trước hoặc dùng 'ngưng sử dụng' (soft delete).",
                "Lỗi ràng buộc dữ liệu", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Lỗi xóa: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    }//GEN-LAST:event_btlxoathuoctinhActionPerformed

private String dinhDangTienViet(BigDecimal soTien) {
    if (soTien == null) return "0 VND";

    DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("vi", "VN"));
    symbols.setGroupingSeparator('.'); // Dấu ngăn cách hàng nghìn là dấu chấm

    DecimalFormat formatter = new DecimalFormat("#,###", symbols);
    return formatter.format(soTien) + " VND";
}


public javax.swing.JComboBox<String> getCbovatlieu() {
    return cbovatlieu;
}
public javax.swing.JComboBox<String> getCbomausac() {
    return cbomausac;
}
public javax.swing.JComboBox<String> getCbokichthuoc() {
    return cbokichthuoc;
}
public javax.swing.JComboBox<String> getCbocoao() {
    return cbocoao;
}
public javax.swing.JComboBox<String> getCbotayao() {
    return cbotayao;
}
public javax.swing.JComboBox<String> getCbovaiao() {
    return cbovaiao;
}
public javax.swing.JComboBox<String> getCboloaisanpham() {
    return cboloaisanpham;
}
public javax.swing.JComboBox<String> getCbothuonghieu() {
    return cbothuonghieu;
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btlThemsanpham;
    private javax.swing.JButton btllammoiSPchitiet;
    private javax.swing.JButton btllammoithuoctinh;
    private javax.swing.JButton btlquetmachitiet;
    private javax.swing.JButton btlsuasanphamchitiet;
    private javax.swing.JButton btlsuathuoctinh;
    private javax.swing.JButton btltaimachitiet;
    private javax.swing.JButton btltensanpham;
    private javax.swing.JButton btlthemcoao;
    private javax.swing.JButton btlthemkichthuoc;
    private javax.swing.JButton btlthemloaisanpham;
    private javax.swing.JButton btlthemmausac;
    private javax.swing.JButton btlthemsanphamchitiet;
    private javax.swing.JButton btlthemtayao;
    private javax.swing.JButton btlthemthuoctinh;
    private javax.swing.JButton btlthemthuonghieu;
    private javax.swing.JButton btlthemvaiao;
    private javax.swing.JButton btlthemvatlieu;
    private javax.swing.JButton btlxoaSP;
    private javax.swing.JButton btlxoathuoctinh;
    private javax.swing.JButton btlxuatfileexcel;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.ButtonGroup buttonGroup10;
    private javax.swing.ButtonGroup buttonGroup2;
    private javax.swing.ButtonGroup buttonGroup3;
    private javax.swing.ButtonGroup buttonGroup4;
    private javax.swing.ButtonGroup buttonGroup5;
    private javax.swing.ButtonGroup buttonGroup6;
    private javax.swing.ButtonGroup buttonGroup7;
    private javax.swing.ButtonGroup buttonGroup8;
    private javax.swing.ButtonGroup buttonGroup9;
    private javax.swing.JComboBox<String> cbocoao;
    private javax.swing.JComboBox<String> cbokichthuoc;
    private javax.swing.JComboBox<String> cboloaisanpham;
    private javax.swing.JComboBox<String> cbomausac;
    private javax.swing.JComboBox<String> cbomausacloc;
    private javax.swing.JComboBox<String> cbotayao;
    private javax.swing.JComboBox<String> cbotensanpham;
    private javax.swing.JComboBox<String> cbothuonghieu;
    private javax.swing.JComboBox<String> cbothuonghieuloc;
    private javax.swing.JComboBox<String> cbovaiao;
    private javax.swing.JComboBox<String> cbovatlieu;
    private javax.swing.JComboBox<String> cbovatlieuloc;
    private javax.swing.JCheckBox chktatca;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lbtimkiemchitietsanpham;
    private javax.swing.JLabel lbtimsanphamtimkiem;
    private javax.swing.JRadioButton rdocoao;
    private javax.swing.JRadioButton rdoconhang;
    private javax.swing.JRadioButton rdohethang;
    private javax.swing.JRadioButton rdokichthuoc;
    private javax.swing.JRadioButton rdoloaisanpham;
    private javax.swing.JRadioButton rdomausac;
    private javax.swing.JRadioButton rdotatca;
    private javax.swing.JRadioButton rdotayao;
    private javax.swing.JRadioButton rdothuonghieu;
    private javax.swing.JRadioButton rdovaiao;
    private javax.swing.JRadioButton rdovatkieu;
    private javax.swing.JTabbedPane tab;
    private javax.swing.JTable tbldanhsachsanpham;
    private javax.swing.JTable tbldanhsachsanphamchitiet;
    private javax.swing.JTable tblthuoctinhsanpham;
    private javax.swing.JTextField txtTimkiemSP;
    private javax.swing.JTextField txtdongia;
    private javax.swing.JTextField txtmasanpham;
    private javax.swing.JTextField txtmasanphamchitiet;
    private javax.swing.JTextField txtmathuoctinh;
    private javax.swing.JTextField txtsoluong;
    private javax.swing.JButton txtsuasanpham;
    private javax.swing.JTextField txttensanpham;
    private javax.swing.JTextField txttenthuoctinh;
    private javax.swing.JTextField txttimkiemSpchitiet;
    // End of variables declaration//GEN-END:variables
}
